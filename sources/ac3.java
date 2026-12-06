// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ac3 {
    public final String a;
    public final or4 b;
    public final or4 c;
    public final byte d;
    public final int e;

    /* JADX WARN: Multi-variable type inference failed */
    public ac3(String str, or4 or4Var, or4 or4Var2, int i, int i2) {
        u4f.f(i == 0 || i2 == 0);
        u4f.f(!TextUtils.isEmpty(str));
        this.a = str;
        or4Var.getClass();
        this.b = or4Var;
        or4Var2.getClass();
        this.c = or4Var2;
        this.d = i;
        this.e = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ac3.class != obj.getClass()) {
            return false;
        }
        ac3 ac3Var = (ac3) obj;
        return this.d == ac3Var.d && this.e == ac3Var.e && this.a.equals(ac3Var.a) && this.b.equals(ac3Var.b) && this.c.equals(ac3Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + gu2.i((((527 + this.d) * 31) + this.e) * 31, 31, this.a)) * 31);
    }
}
