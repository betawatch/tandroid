// default package

import android.os.Build;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class qs {
    public final String a;
    public final rk b;

    public qs(String str, rk rkVar) {
        String str2 = Build.MODEL;
        String str3 = Build.VERSION.RELEASE;
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.a = str;
        this.b = rkVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qs)) {
            return false;
        }
        qs qsVar = (qs) obj;
        if (!fx5.a(this.a, qsVar.a)) {
            return false;
        }
        String str = Build.MODEL;
        if (!fx5.a(str, str)) {
            return false;
        }
        String str2 = Build.VERSION.RELEASE;
        return fx5.a(str2, str2) && this.b.equals(qsVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((vj6.b.hashCode() + ku2.i((((Build.MODEL.hashCode() + (this.a.hashCode() * 31)) * 31) + 48517567) * 31, 31, Build.VERSION.RELEASE)) * 31);
    }

    public final String toString() {
        return "ApplicationInfo(appId=" + this.a + ", deviceModel=" + Build.MODEL + ", sessionSdkVersion=3.0.8, osVersion=" + Build.VERSION.RELEASE + ", logEnvironment=" + vj6.b + ", androidAppInfo=" + this.b + ')';
    }
}
