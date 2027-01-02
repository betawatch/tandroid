// default package

import android.content.SharedPreferences;
import android.util.Base64;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class nja {
    public static final String[] j = {"AUTH_KEY_UNREGISTERED", "SESSION_REVOKED", "USER_DEACTIVATED", "BAD_REQUEST", "UNAUTHORIZED", "INTERNAL"};
    public final int a;
    public boolean b;
    public final ArrayList c;
    public int d;
    public int e;
    public boolean f;
    public boolean g;
    public boolean h;
    public Object i;

    public nja(int i, boolean z) {
        this.c = new ArrayList();
        this.i = new ArrayList();
        this.d = 1;
        this.e = 10;
        this.a = i;
        this.b = z;
    }

    public static String h(bvb bvbVar) {
        String str;
        if (bvbVar == null || (str = bvbVar.text) == null) {
            return null;
        }
        int i = 0;
        boolean z = str.matches("FLOOD_WAIT_[0-9]{1,9}") || str.matches("(SIM_BIND|PHONE_CODE)_[A-Z0-9_]{1,25}");
        while (!z) {
            if (i >= 6) {
                return "other";
            }
            z = j[i].equals(str);
            i++;
        }
        return "error:".concat(str);
    }

    public final void a(q4c q4cVar) {
        if (this.g || !f()) {
            return;
        }
        d(q4cVar);
        l();
    }

    public final void b() {
        this.c.clear();
        this.h = false;
        this.b = true;
        i().edit().remove("queue").remove("flush").apply();
    }

    public final void c() {
        long currentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = this.c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            long j2 = currentTimeMillis - ((mja) arrayList.get(size)).a;
            if (j2 > 2592000000L || j2 < -2592000000L) {
                arrayList.remove(size);
            }
        }
    }

    public final void d(q4c q4cVar) {
        String str;
        e();
        c();
        mja mjaVar = new mja(System.currentTimeMillis(), q4cVar);
        ArrayList arrayList = this.c;
        arrayList.add(mjaVar);
        while (arrayList.size() > 20) {
            arrayList.remove(0);
        }
        String str2 = q4cVar.trigger;
        if (!"foreground".equals(str2) && !"resume".equals(str2) && !"background".equals(str2)) {
            this.h = true;
        }
        j();
        StringBuilder sb = new StringBuilder("queued ");
        sb.append(q4cVar.trigger);
        String str3 = "";
        if (q4cVar.ui_event != null) {
            str = "/" + q4cVar.ui_event;
        } else {
            str = "";
        }
        sb.append(str);
        if (q4cVar.reason != null) {
            str3 = " reason=" + q4cVar.reason;
        }
        sb.append(str3);
        sb.append(", pending ");
        sb.append(arrayList.size());
        g(sb.toString());
    }

    public final void e() {
        q4c q4cVar;
        ArrayList arrayList = this.c;
        if (this.b) {
            return;
        }
        this.b = true;
        this.h = i().getBoolean("flush", false);
        SerializedData serializedData = null;
        String string = i().getString("queue", null);
        if (string == null) {
            return;
        }
        try {
            SerializedData serializedData2 = new SerializedData(Base64.decode(string, 0));
            try {
                int readInt32 = serializedData2.readInt32(true);
                for (int i = 0; i < readInt32; i++) {
                    long readInt64 = serializedData2.readInt64(true);
                    int readInt322 = serializedData2.readInt32(true);
                    if (-900221194 != readInt322) {
                        int i2 = q4c.a;
                        q4cVar = null;
                    } else {
                        q4cVar = new q4c();
                    }
                    q4c q4cVar2 = (q4c) TLObject.TLdeserialize("inputSimBindDiagnosticEvent", q4cVar, (InputSerializedData) serializedData2, readInt322, true);
                    if (q4cVar2 != null) {
                        arrayList.add(new mja(readInt64, q4cVar2));
                    }
                }
                serializedData2.cleanup();
            } catch (Throwable th) {
                th = th;
                serializedData = serializedData2;
                try {
                    xc4.g(th, true);
                    arrayList.clear();
                    c();
                } finally {
                    if (serializedData != null) {
                        serializedData.cleanup();
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
        c();
    }

    public final boolean f() {
        return rd7.w1(this.a).r4.B.f;
    }

    public final void g(String str) {
        if (i21.a) {
            xc4.b("simbind" + this.a + " diag: " + str);
        }
    }

    public final SharedPreferences i() {
        return op1.l(new StringBuilder("simbind_diag"), this.a, a.b, 0);
    }

    public final void j() {
        ArrayList arrayList = this.c;
        int i = 0;
        if (arrayList.isEmpty()) {
            this.h = false;
            i().edit().remove("queue").remove("flush").apply();
            return;
        }
        SerializedData serializedData = new SerializedData();
        serializedData.writeInt32(arrayList.size());
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            mja mjaVar = (mja) obj;
            serializedData.writeInt64(mjaVar.a);
            mjaVar.b.serializeToStream(serializedData);
        }
        i().edit().putString("queue", Base64.encodeToString(serializedData.toByteArray(), 2)).putBoolean("flush", this.h).apply();
        serializedData.cleanup();
    }

    public final boolean k(y9a y9aVar) {
        c();
        ArrayList arrayList = this.c;
        if (arrayList.isEmpty()) {
            return false;
        }
        sxd sxdVar = new sxd();
        sxdVar.events = new ArrayList<>();
        HashSet hashSet = new HashSet();
        for (int i = 0; i < arrayList.size() && i < 20; i++) {
            sxdVar.events.add(((mja) arrayList.get(i)).b);
            hashSet.add(((mja) arrayList.get(i)).b.event_id);
        }
        this.f = true;
        g("upload " + sxdVar.events.size());
        ConnectionsManager.getInstance(this.a).sendRequest(sxdVar, new k58((Object) this, (Object) hashSet, (Object) y9aVar, (byte) 18), 2);
        return true;
    }

    public final void l() {
        int currentTime;
        if (this.f || this.g || !f()) {
            return;
        }
        e();
        ArrayList arrayList = this.c;
        if (arrayList.isEmpty() || (currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime()) < this.e || currentTime < this.d) {
            return;
        }
        if (this.h || arrayList.size() >= 20 || System.currentTimeMillis() - ((mja) arrayList.get(0)).a >= 86400000) {
            k(null);
        }
    }

    public nja(int i) {
        this.c = new ArrayList();
        this.a = i;
    }
}
