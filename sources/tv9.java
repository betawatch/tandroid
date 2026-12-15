// default package

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class tv9 {
    public static volatile long g;
    public static volatile long h;
    public static final HashSet i = new HashSet(Arrays.asList("audio/mpeg3", "audio/mpeg", "audio/ogg", "audio/m4a"));
    public final long a;
    public final int c;
    public int d;
    public boolean f;
    public String b = null;
    public final ArrayList e = new ArrayList();

    public tv9(int i2) {
        this.c = i2;
        this.a = dlc.h(i2).n;
        SharedPreferences d = d();
        try {
            g = d.getLong("hash", 0L);
            h = d.getLong("lastReload", 0L);
        } catch (Exception e) {
            bg4.g(e, true);
        }
        bm.f3(new rv9(this, (byte) 0));
    }

    public final void a(TLRPC.Document document) {
        if (document == null || c(document.id) != null) {
            return;
        }
        sv9 sv9Var = new sv9();
        sv9Var.a = document;
        int i2 = this.d;
        this.d = i2 + 1;
        sv9Var.c = i2;
        sv9Var.d = false;
        this.e.add(sv9Var);
        h();
    }

    public final void b() {
        if (!this.f) {
            f(true);
            this.f = true;
        }
        Utilities.e.b(new dk9(this, new ArrayList(this.e), (byte) 22));
    }

    public final TLRPC.Document c(long j) {
        ArrayList arrayList = this.e;
        if (!this.f) {
            f(true);
            this.f = true;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            try {
                if (arrayList.get(i2) != null && ((sv9) arrayList.get(i2)).a != null && ((sv9) arrayList.get(i2)).a.id == j) {
                    return ((sv9) arrayList.get(i2)).a;
                }
            } catch (Exception e) {
                bg4.g(e, true);
                return null;
            }
        }
        return null;
    }

    public final SharedPreferences d() {
        if (this.b == null) {
            this.b = "ringtones_pref_" + this.a;
        }
        return a.b.getSharedPreferences(this.b, 0);
    }

    public final String e(long j) {
        if (!this.f) {
            f(true);
            this.f = true;
        }
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.e;
            if (i2 >= arrayList.size()) {
                return "NoSound";
            }
            if (((sv9) arrayList.get(i2)).a != null && ((sv9) arrayList.get(i2)).a.id == j) {
                if (!TextUtils.isEmpty(((sv9) arrayList.get(i2)).b)) {
                    return ((sv9) arrayList.get(i2)).b;
                }
                wf4.H(this.c);
                return wf4.K(((sv9) arrayList.get(i2)).a).toString();
            }
            i2++;
        }
    }

    public final void f(boolean z) {
        SharedPreferences d = d();
        int i2 = d.getInt("count", 0);
        ArrayList arrayList = this.e;
        arrayList.clear();
        for (int i3 = 0; i3 < i2; i3++) {
            String string = d.getString("tone_document" + i3, "");
            String string2 = d.getString("tone_local_path" + i3, "");
            SerializedData serializedData = new SerializedData(Utilities.v(string));
            try {
                TLRPC.Document TLdeserialize = TLRPC.Document.TLdeserialize(serializedData, serializedData.readInt32(true), true);
                sv9 sv9Var = new sv9();
                sv9Var.a = TLdeserialize;
                sv9Var.b = string2;
                int i4 = this.d;
                this.d = i4 + 1;
                sv9Var.c = i4;
                arrayList.add(sv9Var);
            } catch (Throwable th) {
                boolean z2 = o21.a;
                bg4.g(th, true);
            }
        }
        if (z) {
            bm.f3(new rv9(this, (byte) 1));
        }
    }

    public final void g(boolean z) {
        boolean z2 = z || System.currentTimeMillis() - h > 86400000;
        TL_account.getSavedRingtones getsavedringtones = new TL_account.getSavedRingtones();
        getsavedringtones.hash = g;
        if (z2) {
            ConnectionsManager.getInstance(this.c).sendRequest(getsavedringtones, new r75(this, (byte) 29));
            return;
        }
        if (!this.f) {
            f(true);
            this.f = true;
        }
        b();
    }

    public final void h() {
        SharedPreferences d = d();
        d.edit().clear().apply();
        SharedPreferences.Editor edit = d.edit();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.e;
            if (i2 >= arrayList.size()) {
                edit.putInt("count", i3);
                edit.apply();
                rv7.f(this.c).k(rv7.j5, new Object[0]);
                return;
            }
            if (!((sv9) arrayList.get(i2)).d) {
                i3++;
                TLRPC.Document document = ((sv9) arrayList.get(i2)).a;
                String str = ((sv9) arrayList.get(i2)).b;
                SerializedData serializedData = new SerializedData(document.getObjectSize());
                document.serializeToStream(serializedData);
                edit.putString("tone_document" + i2, Utilities.f(serializedData.toByteArray()));
                if (str != null) {
                    edit.putString("tone_local_path" + i2, str);
                }
            }
            i2++;
        }
    }
}
