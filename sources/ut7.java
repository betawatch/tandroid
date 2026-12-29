// default package

import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ut7 implements gg9, t18 {
    public final /* synthetic */ xu7 a;

    public /* synthetic */ ut7(xu7 xu7Var) {
        this.a = xu7Var;
    }

    @Override // gg9
    public final void c() {
        this.a.m2();
    }

    @Override // t18
    public final b4g w1(View view, b4g b4gVar) {
        ex5 J0 = nm.J0(b4gVar, false);
        int i = J0.d;
        xu7 xu7Var = this.a;
        xu7Var.K = i;
        xu7Var.T = b4gVar.a.f(8).d;
        view.setPadding(J0.a, view.getPaddingTop(), J0.c, 0);
        xu7Var.h2(false);
        view.post(new xt7(xu7Var, (byte) 2));
        return b4g.b;
    }
}
