// default package

import android.content.SharedPreferences;
import android.text.TextUtils;
import j$.time.Instant;
import j$.time.ZoneId;
import j$.time.format.TextStyle;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class bxd {
    public static volatile bxd[] e = new bxd[4];
    public static final Object[] f = new Object[4];
    public final int a;
    public boolean b;
    public boolean c;
    public final ArrayList d = new ArrayList();

    static {
        for (int i = 0; i < 4; i++) {
            f[i] = new Object();
        }
    }

    public bxd(int i) {
        this.a = i;
    }

    public static bxd b(int i) {
        bxd bxdVar;
        bxd bxdVar2 = e[i];
        if (bxdVar2 != null) {
            return bxdVar2;
        }
        synchronized (f[i]) {
            bxdVar = e[i];
            if (bxdVar == null) {
                bxd[] bxdVarArr = e;
                bxd bxdVar3 = new bxd(i);
                bxdVarArr[i] = bxdVar3;
                bxdVar = bxdVar3;
            }
        }
        return bxdVar;
    }

    public static String d(p9c p9cVar, boolean z) {
        if (p9cVar == null) {
            return null;
        }
        String str = p9cVar.name;
        if (!z) {
            return str;
        }
        return str + ", " + f(p9cVar);
    }

    public static String f(p9c p9cVar) {
        int i = p9cVar.utc_offset;
        if (i == 0) {
            return "GMT";
        }
        String concat = "GMT".concat(i < 0 ? "-" : "+");
        int abs = Math.abs(p9cVar.utc_offset) / 60;
        int i2 = abs / 60;
        int i3 = abs % 60;
        StringBuilder sb = new StringBuilder(concat);
        sb.append(i2 < 10 ? "0" : "");
        sb.append(i2);
        StringBuilder sb2 = new StringBuilder(sb.toString().concat(":"));
        sb2.append(i3 < 10 ? "0" : "");
        sb2.append(i3);
        return sb2.toString();
    }

    public final p9c a(String str) {
        if (str == null) {
            return null;
        }
        g();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i >= arrayList.size()) {
                return null;
            }
            p9c p9cVar = (p9c) arrayList.get(i);
            if (TextUtils.equals(p9cVar.id, str)) {
                return p9cVar;
            }
            i++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0069, code lost:
    
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String c() {
        ZoneId systemDefault = ZoneId.systemDefault();
        String id = systemDefault != null ? systemDefault.getId() : null;
        if (this.b || !this.c) {
            g();
            return id;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i >= arrayList.size()) {
                int totalSeconds = systemDefault != null ? systemDefault.getRules().getOffset(Instant.now()).getTotalSeconds() : 0;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    p9c p9cVar = (p9c) arrayList.get(i2);
                    if (totalSeconds == p9cVar.utc_offset) {
                        return p9cVar.id;
                    }
                }
                if (!arrayList.isEmpty()) {
                    return ((p9c) arrayList.get(0)).id;
                }
            } else {
                if (TextUtils.equals(((p9c) arrayList.get(i)).id, id)) {
                    break;
                }
                i++;
            }
        }
    }

    public final String e(String str, boolean z) {
        String str2;
        p9c a = a(str);
        if (a != null) {
            return d(a, z);
        }
        ZoneId of = ZoneId.of(str);
        if (of == null) {
            return "";
        }
        if (z) {
            String displayName = of.getRules().getOffset(Instant.now()).getDisplayName(TextStyle.FULL, qo6.D0().y);
            str2 = "GMT";
            if (displayName.length() != 1 || displayName.charAt(0) != 'Z') {
                str2 = "GMT".concat(displayName);
            }
        } else {
            str2 = null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(of.getId().replace("/", ", ").replace("_", " "));
        sb.append(str2 != null ? ", ".concat(str2) : "");
        return sb.toString();
    }

    public final void g() {
        if (this.b || this.c) {
            return;
        }
        this.b = true;
        int i = this.a;
        SharedPreferences sharedPreferences = kq7.w1(i).d4;
        TLRPC.help_timezonesList help_timezoneslist = null;
        String string = sharedPreferences.getString("timezones", null);
        if (string != null) {
            SerializedData serializedData = new SerializedData(Utilities.v(string));
            help_timezoneslist = TLRPC.help_timezonesList.TLdeserialize(serializedData, serializedData.readInt32(false), false);
        }
        ArrayList arrayList = this.d;
        arrayList.clear();
        if (help_timezoneslist != null) {
            arrayList.addAll(help_timezoneslist.timezones);
        }
        e38.f(i).k(e38.x3, new Object[0]);
        b3d b3dVar = new b3d();
        b3dVar.hash = help_timezoneslist != null ? help_timezoneslist.hash : 0;
        ConnectionsManager.getInstance(i).sendRequest(b3dVar, new x3b(this, sharedPreferences, (byte) 20));
    }
}
