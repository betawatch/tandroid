// default package

import android.os.Build;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
        if (!yv5.a(this.a, fsVar.a)) {
            return false;
        }
        String str = Build.MODEL;
        if (!yv5.a(str, str)) {
            return false;
        }
        String str2 = Build.VERSION.RELEASE;
        return yv5.a(str2, str2) && this.b.equals(fsVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((mi6.b.hashCode() + zt2.j((((Build.MODEL.hashCode() + (this.a.hashCode() * 31)) * 31) + 48517567) * 31, 31, Build.VERSION.RELEASE)) * 31);
    }

    public final String toString() {
        return "ApplicationInfo(appId=" + this.a + ", deviceModel=" + Build.MODEL + ", sessionSdkVersion=3.0.8, osVersion=" + Build.VERSION.RELEASE + ", logEnvironment=" + mi6.b + ", androidAppInfo=" + this.b + ')';
    }
}
