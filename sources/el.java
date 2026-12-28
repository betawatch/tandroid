// default package

import android.os.Build;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class el {
    public final String a;
    public final String b;
    public final String c;
    public final yw8 d;
    public final ArrayList e;

    public el(String str, String str2, String str3, yw8 yw8Var, ArrayList arrayList) {
        String str4 = Build.MANUFACTURER;
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = yw8Var;
        this.e = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof el)) {
            return false;
        }
        el elVar = (el) obj;
        if (!this.a.equals(elVar.a) || !uy5.a(this.b, elVar.b) || !uy5.a(this.c, elVar.c)) {
            return false;
        }
        String str = Build.MANUFACTURER;
        return uy5.a(str, str) && this.d.equals(elVar.d) && this.e.equals(elVar.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + ((this.d.hashCode() + du2.k(du2.k(du2.k(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, Build.MANUFACTURER)) * 31);
    }

    public final String toString() {
        return "AndroidApplicationInfo(packageName=" + this.a + ", versionName=" + this.b + ", appBuildVersion=" + this.c + ", deviceManufacturer=" + Build.MANUFACTURER + ", currentProcessDetails=" + this.d + ", appProcessDetails=" + this.e + ')';
    }
}
