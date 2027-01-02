// default package

import android.os.Build;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ft {
    public final String a;
    public final gl b;

    public ft(String str, gl glVar) {
        String str2 = Build.MODEL;
        String str3 = Build.VERSION.RELEASE;
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.a = str;
        this.b = glVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ft)) {
            return false;
        }
        ft ftVar = (ft) obj;
        if (!mt5.a(this.a, ftVar.a)) {
            return false;
        }
        String str = Build.MODEL;
        if (!mt5.a(str, str)) {
            return false;
        }
        String str2 = Build.VERSION.RELEASE;
        return mt5.a(str2, str2) && this.b.equals(ftVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((vf6.b.hashCode() + sr2.k((((Build.MODEL.hashCode() + (this.a.hashCode() * 31)) * 31) + 48517567) * 31, 31, Build.VERSION.RELEASE)) * 31);
    }

    public final String toString() {
        return "ApplicationInfo(appId=" + this.a + ", deviceModel=" + Build.MODEL + ", sessionSdkVersion=3.0.8, osVersion=" + Build.VERSION.RELEASE + ", logEnvironment=" + vf6.b + ", androidAppInfo=" + this.b + ')';
    }
}
