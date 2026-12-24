// default package

import android.os.Build;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class tt {
    public final String a;
    public final tl b;

    public tt(String str, tl tlVar) {
        String str2 = Build.MODEL;
        String str3 = Build.VERSION.RELEASE;
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.a = str;
        this.b = tlVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tt)) {
            return false;
        }
        tt ttVar = (tt) obj;
        if (!q46.a(this.a, ttVar.a)) {
            return false;
        }
        String str = Build.MODEL;
        if (!q46.a(str, str)) {
            return false;
        }
        String str2 = Build.VERSION.RELEASE;
        return q46.a(str2, str2) && this.b.equals(ttVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((kr6.b.hashCode() + ax2.k((((Build.MODEL.hashCode() + (this.a.hashCode() * 31)) * 31) + 48517567) * 31, 31, Build.VERSION.RELEASE)) * 31);
    }

    public final String toString() {
        return "ApplicationInfo(appId=" + this.a + ", deviceModel=" + Build.MODEL + ", sessionSdkVersion=3.0.8, osVersion=" + Build.VERSION.RELEASE + ", logEnvironment=" + kr6.b + ", androidAppInfo=" + this.b + ')';
    }
}
