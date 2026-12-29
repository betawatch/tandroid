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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class dre {
    public static volatile dre[] e = new dre[4];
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

    public dre(int i) {
        this.a = i;
    }

    public static dre b(int i) {
        dre dreVar;
        dre dreVar2 = e[i];
        if (dreVar2 != null) {
            return dreVar2;
        }
        synchronized (f[i]) {
            dreVar = e[i];
            if (dreVar == null) {
                dre[] dreVarArr = e;
                dre dreVar3 = new dre(i);
                dreVarArr[i] = dreVar3;
                dreVar = dreVar3;
            }
        }
        return dreVar;
    }

    public static String d(dvc dvcVar, boolean z) {
        if (dvcVar == null) {
            return null;
        }
        String str = dvcVar.name;
        if (!z) {
            return str;
        }
        return str + ", " + f(dvcVar);
    }

    public static String f(dvc dvcVar) {
        int i = dvcVar.utc_offset;
        if (i == 0) {
            return "GMT";
        }
        String concat = "GMT".concat(i < 0 ? "-" : "+");
        int abs = Math.abs(dvcVar.utc_offset) / 60;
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

    public final dvc a(String str) {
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
            dvc dvcVar = (dvc) arrayList.get(i);
            if (TextUtils.equals(dvcVar.id, str)) {
                return dvcVar;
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
                    dvc dvcVar = (dvc) arrayList.get(i2);
                    if (totalSeconds == dvcVar.utc_offset) {
                        return dvcVar.id;
                    }
                }
                if (!arrayList.isEmpty()) {
                    return ((dvc) arrayList.get(0)).id;
                }
            } else {
                if (TextUtils.equals(((dvc) arrayList.get(i)).id, id)) {
                    break;
                }
                i++;
            }
        }
    }

    public final String e(String str, boolean z) {
        String str2;
        dvc a = a(str);
        if (a != null) {
            return d(a, z);
        }
        ZoneId of = ZoneId.of(str);
        if (of == null) {
            return "";
        }
        if (z) {
            String displayName = of.getRules().getOffset(Instant.now()).getDisplayName(TextStyle.FULL, fj6.D0().y);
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
        SharedPreferences sharedPreferences = mk7.w1(i).d4;
        mcd mcdVar = null;
        String string = sharedPreferences.getString("timezones", null);
        if (string != null) {
            SerializedData serializedData = new SerializedData(Utilities.w(string));
            mcdVar = mcd.a(serializedData, serializedData.readInt32(false), false);
        }
        ArrayList arrayList = this.d;
        arrayList.clear();
        if (mcdVar != null) {
            arrayList.addAll(mcdVar.timezones);
        }
        ex7.f(i).k(ex7.x3, new Object[0]);
        yxd yxdVar = new yxd();
        yxdVar.hash = mcdVar != null ? mcdVar.hash : 0;
        ConnectionsManager.getInstance(i).sendRequest(yxdVar, new sua(this, sharedPreferences, (byte) 20));
    }
}
