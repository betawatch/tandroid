// default package

import android.os.Build;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class es {
    public final String a;
    public final fk b;

    public es(String str, fk fkVar) {
        String str2 = Build.MODEL;
        String str3 = Build.VERSION.RELEASE;
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.a = str;
        this.b = fkVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof es)) {
            return false;
        }
        es esVar = (es) obj;
        if (!ov5.a(this.a, esVar.a)) {
            return false;
        }
        String str = Build.MODEL;
        if (!ov5.a(str, str)) {
            return false;
        }
        String str2 = Build.VERSION.RELEASE;
        return ov5.a(str2, str2) && this.b.equals(esVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((ai6.b.hashCode() + wt2.j((((Build.MODEL.hashCode() + (this.a.hashCode() * 31)) * 31) + 48517567) * 31, 31, Build.VERSION.RELEASE)) * 31);
    }

    public final String toString() {
        return "ApplicationInfo(appId=" + this.a + ", deviceModel=" + Build.MODEL + ", sessionSdkVersion=3.0.8, osVersion=" + Build.VERSION.RELEASE + ", logEnvironment=" + ai6.b + ", androidAppInfo=" + this.b + ')';
    }
}
