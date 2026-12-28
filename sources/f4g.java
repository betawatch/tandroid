// default package

import java.util.Arrays;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class f4g {
    public final tp a;
    public final sc4 b;

    public /* synthetic */ f4g(tp tpVar, sc4 sc4Var) {
        this.a = tpVar;
        this.b = sc4Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof f4g)) {
            return false;
        }
        f4g f4gVar = (f4g) obj;
        return tth.a(this.a, f4gVar.a) && tth.a(this.b, f4gVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        jf4 jf4Var = new jf4(this);
        jf4Var.r(this.a, "key");
        jf4Var.r(this.b, "feature");
        return jf4Var.toString();
    }
}
