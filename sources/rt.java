// default package

import android.os.Build;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class rt {
    public final String a;
    public final rl b;

    public rt(String str, rl rlVar) {
        String str2 = Build.MODEL;
        String str3 = Build.VERSION.RELEASE;
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.a = str;
        this.b = rlVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rt)) {
            return false;
        }
        rt rtVar = (rt) obj;
        if (!i46.a(this.a, rtVar.a)) {
            return false;
        }
        String str = Build.MODEL;
        if (!i46.a(str, str)) {
            return false;
        }
        String str2 = Build.VERSION.RELEASE;
        return i46.a(str2, str2) && this.b.equals(rtVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((dr6.b.hashCode() + sw2.k((((Build.MODEL.hashCode() + (this.a.hashCode() * 31)) * 31) + 48517567) * 31, 31, Build.VERSION.RELEASE)) * 31);
    }

    public final String toString() {
        return "ApplicationInfo(appId=" + this.a + ", deviceModel=" + Build.MODEL + ", sessionSdkVersion=3.0.8, osVersion=" + Build.VERSION.RELEASE + ", logEnvironment=" + dr6.b + ", androidAppInfo=" + this.b + ')';
    }
}
