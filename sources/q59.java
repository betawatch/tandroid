// default package

import android.content.Context;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class q59 implements le9 {
    public final /* synthetic */ byte a = 1;
    public final le9 b;
    public final up4 c;

    public q59(up4 up4Var, le9 le9Var) {
        this.c = up4Var;
        this.b = le9Var;
    }

    @Override // me9
    public final Object get() {
        byte b = this.a;
        up4 up4Var = this.c;
        le9 le9Var = this.b;
        switch (b) {
            case 0:
                return new p59((Context) up4Var.b, (qyc) le9Var.get());
            default:
                return new sr9((tt) le9Var.get(), (k23) up4Var.b);
        }
    }

    public q59(le9 le9Var, up4 up4Var) {
        this.b = le9Var;
        this.c = up4Var;
    }
}
