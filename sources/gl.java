// default package

import android.os.Build;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class gl {
    public final String a;
    public final String b;
    public final String c;
    public final mq8 d;
    public final ArrayList e;

    public gl(String str, String str2, String str3, mq8 mq8Var, ArrayList arrayList) {
        String str4 = Build.MANUFACTURER;
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = mq8Var;
        this.e = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gl)) {
            return false;
        }
        gl glVar = (gl) obj;
        if (!this.a.equals(glVar.a) || !mt5.a(this.b, glVar.b) || !mt5.a(this.c, glVar.c)) {
            return false;
        }
        String str = Build.MANUFACTURER;
        return mt5.a(str, str) && this.d.equals(glVar.d) && this.e.equals(glVar.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + ((this.d.hashCode() + sr2.k(sr2.k(sr2.k(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, Build.MANUFACTURER)) * 31);
    }

    public final String toString() {
        return "AndroidApplicationInfo(packageName=" + this.a + ", versionName=" + this.b + ", appBuildVersion=" + this.c + ", deviceManufacturer=" + Build.MANUFACTURER + ", currentProcessDetails=" + this.d + ", appProcessDetails=" + this.e + ')';
    }
}
