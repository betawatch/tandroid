// default package

import android.os.Build;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ss {
    public final String a;
    public final tk b;

    public ss(String str, tk tkVar) {
        String str2 = Build.MODEL;
        String str3 = Build.VERSION.RELEASE;
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.a = str;
        this.b = tkVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ss)) {
            return false;
        }
        ss ssVar = (ss) obj;
        if (!j36.a(this.a, ssVar.a)) {
            return false;
        }
        String str = Build.MODEL;
        if (!j36.a(str, str)) {
            return false;
        }
        String str2 = Build.VERSION.RELEASE;
        return j36.a(str2, str2) && this.b.equals(ssVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((bq6.b.hashCode() + xv2.k((((Build.MODEL.hashCode() + (this.a.hashCode() * 31)) * 31) + 48517567) * 31, 31, Build.VERSION.RELEASE)) * 31);
    }

    public final String toString() {
        return "ApplicationInfo(appId=" + this.a + ", deviceModel=" + Build.MODEL + ", sessionSdkVersion=3.0.8, osVersion=" + Build.VERSION.RELEASE + ", logEnvironment=" + bq6.b + ", androidAppInfo=" + this.b + ')';
    }
}
