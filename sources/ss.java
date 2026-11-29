// default package

import android.os.Build;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ss {
    public final String a;
    public final yk b;

    public ss(String str, yk ykVar) {
        String str2 = Build.MODEL;
        String str3 = Build.VERSION.RELEASE;
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.a = str;
        this.b = ykVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ss)) {
            return false;
        }
        ss ssVar = (ss) obj;
        if (!pt5.a(this.a, ssVar.a)) {
            return false;
        }
        String str = Build.MODEL;
        if (!pt5.a(str, str)) {
            return false;
        }
        String str2 = Build.VERSION.RELEASE;
        return pt5.a(str2, str2) && this.b.equals(ssVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((zf6.b.hashCode() + ht2.j((((Build.MODEL.hashCode() + (this.a.hashCode() * 31)) * 31) + 48517567) * 31, 31, Build.VERSION.RELEASE)) * 31);
    }

    public final String toString() {
        return "ApplicationInfo(appId=" + this.a + ", deviceModel=" + Build.MODEL + ", sessionSdkVersion=3.0.8, osVersion=" + Build.VERSION.RELEASE + ", logEnvironment=" + zf6.b + ", androidAppInfo=" + this.b + ')';
    }
}
