// default package

import android.os.Build;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class sr {
    public final String a;
    public final xj b;

    public sr(String str, xj xjVar) {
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
        if (!(obj instanceof sr)) {
            return false;
        }
        sr srVar = (sr) obj;
        if (!us5.a(this.a, srVar.a)) {
            return false;
        }
        String str = Build.MODEL;
        if (!us5.a(str, str)) {
            return false;
        }
        String str2 = Build.VERSION.RELEASE;
        return us5.a(str2, str2) && this.b.equals(srVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((ef6.b.hashCode() + ks2.j((((Build.MODEL.hashCode() + (this.a.hashCode() * 31)) * 31) + 48517567) * 31, 31, Build.VERSION.RELEASE)) * 31);
    }

    public final String toString() {
        return "ApplicationInfo(appId=" + this.a + ", deviceModel=" + Build.MODEL + ", sessionSdkVersion=3.0.8, osVersion=" + Build.VERSION.RELEASE + ", logEnvironment=" + ef6.b + ", androidAppInfo=" + this.b + ')';
    }
}
