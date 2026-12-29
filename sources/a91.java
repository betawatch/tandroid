// default package

import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class a91 implements qg9 {
    public final /* synthetic */ ch9 a;
    public final /* synthetic */ b91 b;

    public a91(b91 b91Var, ch9 ch9Var) {
        this.b = b91Var;
        this.a = ch9Var;
    }

    @Override // qg9
    public final void f(int i, View view) {
        q91 q91Var = this.b.f;
        ch9 ch9Var = this.a;
        c91 c91Var = (c91) ch9Var.getAdapter();
        j91 j91Var = (j91) c91Var.e.get(i);
        if (view instanceof qsa) {
            int i2 = q91.K;
            q91Var.c(j91Var, (l91) c91Var, ch9Var);
        } else {
            f91 f91Var = q91Var.J;
            if (f91Var != null) {
                f91Var.a(j91Var.c, j91Var.d, false);
            }
        }
    }
}
