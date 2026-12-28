// default package

import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h03 implements jv4, c08 {
    public final /* synthetic */ m03 a;

    public /* synthetic */ h03(m03 m03Var) {
        this.a = m03Var;
    }

    @Override // jv4
    public final void a(int i) {
        int min = Math.min(i, nm.M(144.0f));
        if (i > 0) {
            min -= nm.M(8.0f);
        }
        m03 m03Var = this.a;
        if (m03Var.f2 != min) {
            m03Var.f2 = min;
            m03Var.R1.a(min);
            m03Var.b2.postOnAnimation(new va2(m03Var, (byte) 22));
        }
    }

    @Override // c08
    public final g0g q1(View view, g0g g0gVar) {
        WindowInsets g = g0gVar.g();
        m03 m03Var = this.a;
        m03Var.n0(g);
        m03Var.S1.a(g0gVar.a.f(8).d > 0, true);
        return g0g.b;
    }
}
