// default package

import android.os.Build;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class qs {
    public final String a;
    public final sk b;

    public qs(String str, sk skVar) {
        String str2 = Build.MODEL;
        String str3 = Build.VERSION.RELEASE;
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.a = str;
        this.b = skVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qs)) {
            return false;
        }
        qs qsVar = (qs) obj;
        if (!hx5.a(this.a, qsVar.a)) {
            return false;
        }
        String str = Build.MODEL;
        if (!hx5.a(str, str)) {
            return false;
        }
        String str2 = Build.VERSION.RELEASE;
        return hx5.a(str2, str2) && this.b.equals(qsVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((wj6.b.hashCode() + lu2.i((((Build.MODEL.hashCode() + (this.a.hashCode() * 31)) * 31) + 48517567) * 31, 31, Build.VERSION.RELEASE)) * 31);
    }

    public final String toString() {
        return "ApplicationInfo(appId=" + this.a + ", deviceModel=" + Build.MODEL + ", sessionSdkVersion=3.0.8, osVersion=" + Build.VERSION.RELEASE + ", logEnvironment=" + wj6.b + ", androidAppInfo=" + this.b + ')';
    }
}
