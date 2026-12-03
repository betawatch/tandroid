// default package

import android.content.Context;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class tt8 implements d29 {
    public final /* synthetic */ byte a = 1;
    public final d29 b;
    public final ju5 c;

    public tt8(ju5 ju5Var, d29 d29Var) {
        this.c = ju5Var;
        this.b = d29Var;
    }

    @Override // e29
    public final Object get() {
        byte b = this.a;
        ju5 ju5Var = this.c;
        d29 d29Var = this.b;
        switch (b) {
            case 0:
                return new st8((Context) ju5Var.a, (wic) d29Var.get());
            default:
                return new mf9((es) d29Var.get(), (jz2) ju5Var.a);
        }
    }

    public tt8(d29 d29Var, ju5 ju5Var) {
        this.b = d29Var;
        this.c = ju5Var;
    }
}
