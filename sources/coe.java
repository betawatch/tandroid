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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class coe {
    public static volatile coe[] e = new coe[4];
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

    public coe(int i) {
        this.a = i;
    }

    public static coe b(int i) {
        coe coeVar;
        coe coeVar2 = e[i];
        if (coeVar2 != null) {
            return coeVar2;
        }
        synchronized (f[i]) {
            coeVar = e[i];
            if (coeVar == null) {
                coe[] coeVarArr = e;
                coe coeVar3 = new coe(i);
                coeVarArr[i] = coeVar3;
                coeVar = coeVar3;
            }
        }
        return coeVar;
    }

    public static String d(ksc kscVar, boolean z) {
        if (kscVar == null) {
            return null;
        }
        String str = kscVar.name;
        if (!z) {
            return str;
        }
        return str + ", " + f(kscVar);
    }

    public static String f(ksc kscVar) {
        int i = kscVar.utc_offset;
        if (i == 0) {
            return "GMT";
        }
        String concat = "GMT".concat(i < 0 ? "-" : "+");
        int abs = Math.abs(kscVar.utc_offset) / 60;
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

    public final ksc a(String str) {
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
            ksc kscVar = (ksc) arrayList.get(i);
            if (TextUtils.equals(kscVar.id, str)) {
                return kscVar;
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
                    ksc kscVar = (ksc) arrayList.get(i2);
                    if (totalSeconds == kscVar.utc_offset) {
                        return kscVar.id;
                    }
                }
                if (!arrayList.isEmpty()) {
                    return ((ksc) arrayList.get(0)).id;
                }
            } else {
                if (TextUtils.equals(((ksc) arrayList.get(i)).id, id)) {
                    break;
                }
                i++;
            }
        }
    }

    public final String e(String str, boolean z) {
        String str2;
        ksc a = a(str);
        if (a != null) {
            return d(a, z);
        }
        ZoneId of = ZoneId.of(str);
        if (of == null) {
            return "";
        }
        if (z) {
            String displayName = of.getRules().getOffset(Instant.now()).getDisplayName(TextStyle.FULL, ki6.D0().y);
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
        SharedPreferences sharedPreferences = gj7.w1(i).d4;
        s9d s9dVar = null;
        String string = sharedPreferences.getString("timezones", null);
        if (string != null) {
            SerializedData serializedData = new SerializedData(Utilities.w(string));
            s9dVar = s9d.a(serializedData, serializedData.readInt32(false), false);
        }
        ArrayList arrayList = this.d;
        arrayList.clear();
        if (s9dVar != null) {
            arrayList.addAll(s9dVar.timezones);
        }
        yv7.f(i).k(yv7.x3, new Object[0]);
        dvd dvdVar = new dvd();
        dvdVar.hash = s9dVar != null ? s9dVar.hash : 0;
        ConnectionsManager.getInstance(i).sendRequest(dvdVar, new ata(this, sharedPreferences, (byte) 19));
    }
}
