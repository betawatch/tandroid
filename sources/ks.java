// default package

import android.os.Build;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ks {
    public final String a;
    public final mk b;

    public ks(String str, mk mkVar) {
        String str2 = Build.MODEL;
        String str3 = Build.VERSION.RELEASE;
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.a = str;
        this.b = mkVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ks)) {
            return false;
        }
        ks ksVar = (ks) obj;
        if (!dw5.a(this.a, ksVar.a)) {
            return false;
        }
        String str = Build.MODEL;
        if (!dw5.a(str, str)) {
            return false;
        }
        String str2 = Build.VERSION.RELEASE;
        return dw5.a(str2, str2) && this.b.equals(ksVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((ri6.b.hashCode() + gu2.i((((Build.MODEL.hashCode() + (this.a.hashCode() * 31)) * 31) + 48517567) * 31, 31, Build.VERSION.RELEASE)) * 31);
    }

    public final String toString() {
        return "ApplicationInfo(appId=" + this.a + ", deviceModel=" + Build.MODEL + ", sessionSdkVersion=3.0.8, osVersion=" + Build.VERSION.RELEASE + ", logEnvironment=" + ri6.b + ", androidAppInfo=" + this.b + ')';
    }
}
