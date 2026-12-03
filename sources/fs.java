// default package

import android.os.Build;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class fs {
    public final String a;
    public final gk b;

    public fs(String str, gk gkVar) {
        String str2 = Build.MODEL;
        String str3 = Build.VERSION.RELEASE;
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.a = str;
        this.b = gkVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fs)) {
            return false;
        }
        fs fsVar = (fs) obj;
        if (!qv5.a(this.a, fsVar.a)) {
            return false;
        }
        String str = Build.MODEL;
        if (!qv5.a(str, str)) {
            return false;
        }
        String str2 = Build.VERSION.RELEASE;
        return qv5.a(str2, str2) && this.b.equals(fsVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((ci6.b.hashCode() + zt2.i((((Build.MODEL.hashCode() + (this.a.hashCode() * 31)) * 31) + 48517567) * 31, 31, Build.VERSION.RELEASE)) * 31);
    }

    public final String toString() {
        return "ApplicationInfo(appId=" + this.a + ", deviceModel=" + Build.MODEL + ", sessionSdkVersion=3.0.8, osVersion=" + Build.VERSION.RELEASE + ", logEnvironment=" + ci6.b + ", androidAppInfo=" + this.b + ')';
    }
}
