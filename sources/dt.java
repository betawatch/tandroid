// default package

import android.os.Build;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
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
        if (!uy5.a(this.a, dtVar.a)) {
            return false;
        }
        String str = Build.MODEL;
        if (!uy5.a(str, str)) {
            return false;
        }
        String str2 = Build.VERSION.RELEASE;
        return uy5.a(str2, str2) && this.b.equals(dtVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((wk6.b.hashCode() + du2.k((((Build.MODEL.hashCode() + (this.a.hashCode() * 31)) * 31) + 48517567) * 31, 31, Build.VERSION.RELEASE)) * 31);
    }

    public final String toString() {
        return "ApplicationInfo(appId=" + this.a + ", deviceModel=" + Build.MODEL + ", sessionSdkVersion=3.0.8, osVersion=" + Build.VERSION.RELEASE + ", logEnvironment=" + wk6.b + ", androidAppInfo=" + this.b + ')';
    }
}
