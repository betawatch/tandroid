// default package

import android.os.Build;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class sr {
    public final String a;
    public final yj b;

    public sr(String str, yj yjVar) {
        String str2 = Build.MODEL;
        String str3 = Build.VERSION.RELEASE;
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.a = str;
        this.b = yjVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sr)) {
            return false;
        }
        sr srVar = (sr) obj;
        if (!xt5.a(this.a, srVar.a)) {
            return false;
        }
        String str = Build.MODEL;
        if (!xt5.a(str, str)) {
            return false;
        }
        String str2 = Build.VERSION.RELEASE;
        return xt5.a(str2, str2) && this.b.equals(srVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((jg6.b.hashCode() + ls2.j((((Build.MODEL.hashCode() + (this.a.hashCode() * 31)) * 31) + 48517567) * 31, 31, Build.VERSION.RELEASE)) * 31);
    }

    public final String toString() {
        return "ApplicationInfo(appId=" + this.a + ", deviceModel=" + Build.MODEL + ", sessionSdkVersion=3.0.8, osVersion=" + Build.VERSION.RELEASE + ", logEnvironment=" + jg6.b + ", androidAppInfo=" + this.b + ')';
    }
}
