// default package

import android.os.Build;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class rr {
    public final String a;
    public final xj b;

    public rr(String str, xj xjVar) {
        String str2 = Build.MODEL;
        String str3 = Build.VERSION.RELEASE;
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.a = str;
        this.b = xjVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rr)) {
            return false;
        }
        rr rrVar = (rr) obj;
        if (!uu5.a(this.a, rrVar.a)) {
            return false;
        }
        String str = Build.MODEL;
        if (!uu5.a(str, str)) {
            return false;
        }
        String str2 = Build.VERSION.RELEASE;
        return uu5.a(str2, str2) && this.b.equals(rrVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((gh6.b.hashCode() + et2.j((((Build.MODEL.hashCode() + (this.a.hashCode() * 31)) * 31) + 48517567) * 31, 31, Build.VERSION.RELEASE)) * 31);
    }

    public final String toString() {
        return "ApplicationInfo(appId=" + this.a + ", deviceModel=" + Build.MODEL + ", sessionSdkVersion=3.0.8, osVersion=" + Build.VERSION.RELEASE + ", logEnvironment=" + gh6.b + ", androidAppInfo=" + this.b + ')';
    }
}
