// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class dc3 {
    public final String a;
    public final sr4 b;
    public final sr4 c;
    public final byte d;
    public final int e;

    /* JADX WARN: Multi-variable type inference failed */
    public dc3(String str, sr4 sr4Var, sr4 sr4Var2, int i, int i2) {
        g5f.f(i == 0 || i2 == 0);
        g5f.f(!TextUtils.isEmpty(str));
        this.a = str;
        sr4Var.getClass();
        this.b = sr4Var;
        sr4Var2.getClass();
        this.c = sr4Var2;
        this.d = i;
        this.e = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || dc3.class != obj.getClass()) {
            return false;
        }
        dc3 dc3Var = (dc3) obj;
        return this.d == dc3Var.d && this.e == dc3Var.e && this.a.equals(dc3Var.a) && this.b.equals(dc3Var.b) && this.c.equals(dc3Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + ku2.i((((527 + this.d) * 31) + this.e) * 31, 31, this.a)) * 31);
    }
}
