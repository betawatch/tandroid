// default package

import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class o81 implements fb9 {
    public final /* synthetic */ rb9 a;
    public final /* synthetic */ p81 b;

    public o81(p81 p81Var, rb9 rb9Var) {
        this.b = p81Var;
        this.a = rb9Var;
    }

    @Override // fb9
    public final void f(int i, View view) {
        e91 e91Var = this.b.f;
        rb9 rb9Var = this.a;
        q81 q81Var = (q81) rb9Var.getAdapter();
        x81 x81Var = (x81) q81Var.e.get(i);
        if (view instanceof wla) {
            int i2 = e91.K;
            e91Var.c(x81Var, (z81) q81Var, rb9Var);
        } else {
            t81 t81Var = e91Var.J;
            if (t81Var != null) {
                t81Var.l(x81Var.c, x81Var.d, false);
            }
        }
    }
}
