// default package

import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class j91 implements pm9 {
    public final /* synthetic */ bn9 a;
    public final /* synthetic */ k91 b;

    public j91(k91 k91Var, bn9 bn9Var) {
        this.b = k91Var;
        this.a = bn9Var;
    }

    @Override // pm9
    public final void d(int i, View view) {
        aa1 aa1Var = this.b.f;
        bn9 bn9Var = this.a;
        l91 l91Var = (l91) bn9Var.getAdapter();
        t91 t91Var = (t91) l91Var.e.get(i);
        if (view instanceof p0b) {
            int i2 = aa1.K;
            aa1Var.c(t91Var, (v91) l91Var, bn9Var);
        } else {
            p91 p91Var = aa1Var.J;
            if (p91Var != null) {
                p91Var.e(t91Var.c, t91Var.d, false);
            }
        }
    }
}
