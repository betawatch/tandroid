// default package

import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class oq7 implements fd9, by7 {
    public final /* synthetic */ rr7 a;

    public /* synthetic */ oq7(rr7 rr7Var) {
        this.a = rr7Var;
    }

    @Override // fd9
    public final void e() {
        this.a.b2();
    }

    @Override // by7
    public final zad w0(View view, zad zadVar) {
        uu5 I0 = ul.I0(zadVar, false);
        int i = I0.d;
        rr7 rr7Var = this.a;
        rr7Var.H = i;
        rr7Var.Q = zadVar.a.f(8).d;
        view.setPadding(I0.a, view.getPaddingTop(), I0.c, 0);
        rr7Var.W1(false);
        view.post(new rq7(rr7Var, (byte) 2));
        return zad.b;
    }
}
