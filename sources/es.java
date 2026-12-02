// default package

import android.os.Build;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
        if (!pv5.a(this.a, esVar.a)) {
            return false;
        }
        String str = Build.MODEL;
        if (!pv5.a(str, str)) {
            return false;
        }
        String str2 = Build.VERSION.RELEASE;
        return pv5.a(str2, str2) && this.b.equals(esVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((bi6.b.hashCode() + wt2.j((((Build.MODEL.hashCode() + (this.a.hashCode() * 31)) * 31) + 48517567) * 31, 31, Build.VERSION.RELEASE)) * 31);
    }

    public final String toString() {
        return "ApplicationInfo(appId=" + this.a + ", deviceModel=" + Build.MODEL + ", sessionSdkVersion=3.0.8, osVersion=" + Build.VERSION.RELEASE + ", logEnvironment=" + bi6.b + ", androidAppInfo=" + this.b + ')';
    }
}
