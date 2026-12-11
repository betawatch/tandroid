// default package

import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class q03 implements au4, ty7 {
    public final /* synthetic */ v03 a;

    public /* synthetic */ q03(v03 v03Var) {
        this.a = v03Var;
    }

    @Override // ty7
    public final kbd F0(View view, kbd kbdVar) {
        WindowInsets g = kbdVar.g();
        v03 v03Var = this.a;
        v03Var.m0(g);
        v03Var.P1.a(kbdVar.a.f(8).d > 0, true);
        return kbd.b;
    }

    @Override // au4
    public final void a(int i) {
        int min = Math.min(i, am.M(144.0f));
        if (i > 0) {
            min -= am.M(8.0f);
        }
        v03 v03Var = this.a;
        if (v03Var.c2 != min) {
            v03Var.c2 = min;
            v03Var.O1.a(min);
            v03Var.Y1.postOnAnimation(new je2(v03Var, (byte) 20));
        }
    }
}
