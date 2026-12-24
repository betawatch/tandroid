// default package

import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a13 implements pu4, l18 {
    public final /* synthetic */ f13 a;

    public /* synthetic */ a13(f13 f13Var) {
        this.a = f13Var;
    }

    @Override // l18
    public final bhd N1(View view, bhd bhdVar) {
        WindowInsets g = bhdVar.g();
        f13 f13Var = this.a;
        f13Var.m0(g);
        f13Var.P1.a(bhdVar.a.f(8).d > 0, true);
        return bhd.b;
    }

    @Override // pu4
    public final void a(int i) {
        int min = Math.min(i, bm.M(144.0f));
        if (i > 0) {
            min -= bm.M(8.0f);
        }
        f13 f13Var = this.a;
        if (f13Var.c2 != min) {
            f13Var.c2 = min;
            f13Var.O1.a(min);
            f13Var.Y1.postOnAnimation(new pe2(f13Var, (byte) 20));
        }
    }
}
