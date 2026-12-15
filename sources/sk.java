// default package

import android.os.Build;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class sk {
    public final String a;
    public final String b;
    public final String c;
    public final jx8 d;
    public final ArrayList e;

    public sk(String str, String str2, String str3, jx8 jx8Var, ArrayList arrayList) {
        String str4 = Build.MANUFACTURER;
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = jx8Var;
        this.e = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sk)) {
            return false;
        }
        sk skVar = (sk) obj;
        if (!this.a.equals(skVar.a) || !gy5.a(this.b, skVar.b) || !gy5.a(this.c, skVar.c)) {
            return false;
        }
        String str = Build.MANUFACTURER;
        return gy5.a(str, str) && this.d.equals(skVar.d) && this.e.equals(skVar.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + ((this.d.hashCode() + zu2.h(zu2.h(zu2.h(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, Build.MANUFACTURER)) * 31);
    }

    public final String toString() {
        return "AndroidApplicationInfo(packageName=" + this.a + ", versionName=" + this.b + ", appBuildVersion=" + this.c + ", deviceManufacturer=" + Build.MANUFACTURER + ", currentProcessDetails=" + this.d + ", appProcessDetails=" + this.e + ')';
    }
}
