// default package

import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class jr7 implements be9, ty7 {
    public final /* synthetic */ ms7 a;

    public /* synthetic */ jr7(ms7 ms7Var) {
        this.a = ms7Var;
    }

    @Override // ty7
    public final kbd F0(View view, kbd kbdVar) {
        xv5 I0 = am.I0(kbdVar, false);
        int i = I0.d;
        ms7 ms7Var = this.a;
        ms7Var.H = i;
        ms7Var.Q = kbdVar.a.f(8).d;
        view.setPadding(I0.a, view.getPaddingTop(), I0.c, 0);
        ms7Var.b2(false);
        view.post(new mr7(ms7Var, (byte) 2));
        return kbd.b;
    }

    @Override // be9
    public final void e() {
        this.a.g2();
    }
}
