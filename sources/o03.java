// default package

import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class o03 implements xt4, by7 {
    public final /* synthetic */ t03 a;

    public /* synthetic */ o03(t03 t03Var) {
        this.a = t03Var;
    }

    @Override // xt4
    public final void a(int i) {
        int min = Math.min(i, ul.M(144.0f));
        if (i > 0) {
            min -= ul.M(8.0f);
        }
        t03 t03Var = this.a;
        if (t03Var.c2 != min) {
            t03Var.c2 = min;
            t03Var.O1.a(min);
            t03Var.Y1.postOnAnimation(new ge2(t03Var, (byte) 20));
        }
    }

    @Override // by7
    public final zad w0(View view, zad zadVar) {
        WindowInsets g = zadVar.g();
        t03 t03Var = this.a;
        t03Var.m0(g);
        t03Var.P1.a(zadVar.a.f(8).d > 0, true);
        return zad.b;
    }
}
