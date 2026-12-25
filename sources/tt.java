// default package

import android.os.Build;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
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
        if (!n46.a(this.a, ttVar.a)) {
            return false;
        }
        String str = Build.MODEL;
        if (!n46.a(str, str)) {
            return false;
        }
        String str2 = Build.VERSION.RELEASE;
        return n46.a(str2, str2) && this.b.equals(ttVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((hr6.b.hashCode() + yw2.k((((Build.MODEL.hashCode() + (this.a.hashCode() * 31)) * 31) + 48517567) * 31, 31, Build.VERSION.RELEASE)) * 31);
    }

    public final String toString() {
        return "ApplicationInfo(appId=" + this.a + ", deviceModel=" + Build.MODEL + ", sessionSdkVersion=3.0.8, osVersion=" + Build.VERSION.RELEASE + ", logEnvironment=" + hr6.b + ", androidAppInfo=" + this.b + ')';
    }
}
