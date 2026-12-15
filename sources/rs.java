// default package

import android.os.Build;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class rs {
    public final String a;
    public final sk b;

    public rs(String str, sk skVar) {
        String str2 = Build.MODEL;
        String str3 = Build.VERSION.RELEASE;
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.a = str;
        this.b = skVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rs)) {
            return false;
        }
        rs rsVar = (rs) obj;
        if (!ey5.a(this.a, rsVar.a)) {
            return false;
        }
        String str = Build.MODEL;
        if (!ey5.a(str, str)) {
            return false;
        }
        String str2 = Build.VERSION.RELEASE;
        return ey5.a(str2, str2) && this.b.equals(rsVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((uk6.b.hashCode() + zu2.h((((Build.MODEL.hashCode() + (this.a.hashCode() * 31)) * 31) + 48517567) * 31, 31, Build.VERSION.RELEASE)) * 31);
    }

    public final String toString() {
        return "ApplicationInfo(appId=" + this.a + ", deviceModel=" + Build.MODEL + ", sessionSdkVersion=3.0.8, osVersion=" + Build.VERSION.RELEASE + ", logEnvironment=" + uk6.b + ", androidAppInfo=" + this.b + ')';
    }
}
