// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ac3 {
    public final String a;
    public final dt4 b;
    public final dt4 c;
    public final byte d;
    public final int e;

    /* JADX WARN: Multi-variable type inference failed */
    public ac3(String str, dt4 dt4Var, dt4 dt4Var2, int i, int i2) {
        evh.f(i == 0 || i2 == 0);
        evh.f(!TextUtils.isEmpty(str));
        this.a = str;
        dt4Var.getClass();
        this.b = dt4Var;
        dt4Var2.getClass();
        this.c = dt4Var2;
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
        return this.c.hashCode() + ((this.b.hashCode() + du2.k((((527 + this.d) * 31) + this.e) * 31, 31, this.a)) * 31);
    }
}
