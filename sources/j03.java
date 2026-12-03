// default package

import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j03 implements jt4, kw7 {
    public final /* synthetic */ o03 a;

    public /* synthetic */ j03(o03 o03Var) {
        this.a = o03Var;
    }

    @Override // jt4
    public final void a(int i) {
        int min = Math.min(i, ol.M(144.0f));
        if (i > 0) {
            min -= ol.M(8.0f);
        }
        o03 o03Var = this.a;
        if (o03Var.c2 != min) {
            o03Var.c2 = min;
            o03Var.O1.a(min);
            o03Var.Y1.postOnAnimation(new be2(o03Var, (byte) 20));
        }
    }

    @Override // kw7
    public final d9d p0(View view, d9d d9dVar) {
        WindowInsets g = d9dVar.g();
        o03 o03Var = this.a;
        o03Var.m0(g);
        o03Var.P1.a(d9dVar.a.f(8).d > 0, true);
        return d9d.b;
    }
}
