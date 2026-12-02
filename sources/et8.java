// default package

import android.content.Context;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class et8 implements m19 {
    public final /* synthetic */ byte a = 0;
    public final m19 b;
    public final eo3 c;

    public et8(eo3 eo3Var, m19 m19Var) {
        this.c = eo3Var;
        this.b = m19Var;
    }

    @Override // n19
    public final Object get() {
        byte b = this.a;
        eo3 eo3Var = this.c;
        m19 m19Var = this.b;
        switch (b) {
            case 0:
                return new dt8((Context) eo3Var.b, (bic) m19Var.get());
            default:
                return new we9((rr) m19Var.get(), (qy2) eo3Var.b);
        }
    }

    public et8(m19 m19Var, eo3 eo3Var) {
        this.b = m19Var;
        this.c = eo3Var;
    }
}
