// default package

import android.os.Build;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
        if (!ry5.a(this.a, rsVar.a)) {
            return false;
        }
        String str = Build.MODEL;
        if (!ry5.a(str, str)) {
            return false;
        }
        String str2 = Build.VERSION.RELEASE;
        return ry5.a(str2, str2) && this.b.equals(rsVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((il6.b.hashCode() + xu2.h((((Build.MODEL.hashCode() + (this.a.hashCode() * 31)) * 31) + 48517567) * 31, 31, Build.VERSION.RELEASE)) * 31);
    }

    public final String toString() {
        return "ApplicationInfo(appId=" + this.a + ", deviceModel=" + Build.MODEL + ", sessionSdkVersion=3.0.8, osVersion=" + Build.VERSION.RELEASE + ", logEnvironment=" + il6.b + ", androidAppInfo=" + this.b + ')';
    }
}
