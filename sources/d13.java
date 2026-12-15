// default package

import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d13 implements qu4, wz7 {
    public final /* synthetic */ i13 a;

    public /* synthetic */ d13(i13 i13Var) {
        this.a = i13Var;
    }

    @Override // qu4
    public final void a(int i) {
        int min = Math.min(i, bm.M(144.0f));
        if (i > 0) {
            min -= bm.M(8.0f);
        }
        i13 i13Var = this.a;
        if (i13Var.c2 != min) {
            i13Var.c2 = min;
            i13Var.O1.a(min);
            i13Var.Y1.postOnAnimation(new pe2(i13Var, (byte) 20));
        }
    }

    @Override // wz7
    public final pdd r1(View view, pdd pddVar) {
        WindowInsets g = pddVar.g();
        i13 i13Var = this.a;
        i13Var.m0(g);
        i13Var.P1.a(pddVar.a.f(8).d > 0, true);
        return pdd.b;
    }
}
