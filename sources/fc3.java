// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class fc3 {
    public final String a;
    public final ur4 b;
    public final ur4 c;
    public final byte d;
    public final int e;

    /* JADX WARN: Multi-variable type inference failed */
    public fc3(String str, ur4 ur4Var, ur4 ur4Var2, int i, int i2) {
        p5f.f(i == 0 || i2 == 0);
        p5f.f(!TextUtils.isEmpty(str));
        this.a = str;
        ur4Var.getClass();
        this.b = ur4Var;
        ur4Var2.getClass();
        this.c = ur4Var2;
        this.d = i;
        this.e = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || fc3.class != obj.getClass()) {
            return false;
        }
        fc3 fc3Var = (fc3) obj;
        return this.d == fc3Var.d && this.e == fc3Var.e && this.a.equals(fc3Var.a) && this.b.equals(fc3Var.b) && this.c.equals(fc3Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + lu2.i((((527 + this.d) * 31) + this.e) * 31, 31, this.a)) * 31);
    }
}
