// default package

import android.content.Context;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class st8 implements c29 {
    public final /* synthetic */ byte a = 1;
    public final c29 b;
    public final iu5 c;

    public st8(iu5 iu5Var, c29 c29Var) {
        this.c = iu5Var;
        this.b = c29Var;
    }

    @Override // d29
    public final Object get() {
        byte b = this.a;
        iu5 iu5Var = this.c;
        c29 c29Var = this.b;
        switch (b) {
            case 0:
                return new rt8((Context) iu5Var.a, (vic) c29Var.get());
            default:
                return new lf9((es) c29Var.get(), (jz2) iu5Var.a);
        }
    }

    public st8(c29 c29Var, iu5 iu5Var) {
        this.b = c29Var;
        this.c = iu5Var;
    }
}
