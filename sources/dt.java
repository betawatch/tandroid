// default package

import android.os.Build;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class dt {
    public final String a;
    public final el b;

    public dt(String str, el elVar) {
        String str2 = Build.MODEL;
        String str3 = Build.VERSION.RELEASE;
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.a = str;
        this.b = elVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dt)) {
            return false;
        }
        dt dtVar = (dt) obj;
        if (!vy5.a(this.a, dtVar.a)) {
            return false;
        }
        String str = Build.MODEL;
        if (!vy5.a(str, str)) {
            return false;
        }
        String str2 = Build.VERSION.RELEASE;
        return vy5.a(str2, str2) && this.b.equals(dtVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((rl6.b.hashCode() + eu2.k((((Build.MODEL.hashCode() + (this.a.hashCode() * 31)) * 31) + 48517567) * 31, 31, Build.VERSION.RELEASE)) * 31);
    }

    public final String toString() {
        return "ApplicationInfo(appId=" + this.a + ", deviceModel=" + Build.MODEL + ", sessionSdkVersion=3.0.8, osVersion=" + Build.VERSION.RELEASE + ", logEnvironment=" + rl6.b + ", androidAppInfo=" + this.b + ')';
    }
}
