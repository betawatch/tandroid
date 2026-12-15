// default package

import android.graphics.RectF;
import android.text.Layout;
import android.text.style.ClickableSpan;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class q1 extends u11 {
    public qh6 d;
    public final /* synthetic */ Layout e;
    public final /* synthetic */ ClickableSpan f;
    public final /* synthetic */ float g;
    public final /* synthetic */ t1 h;

    public q1(t1 t1Var, Layout layout, ClickableSpan clickableSpan, float f) {
        this.h = t1Var;
        this.e = layout;
        this.f = clickableSpan;
        this.g = f;
    }

    @Override // u11
    public final void c(boolean z) {
        bm.g3(new c1(this, (byte) 1), z ? 0L : 350L);
    }

    @Override // u11
    public final void d() {
        t1 t1Var = this.h;
        fd6 fd6Var = t1Var.F;
        qh6 qh6Var = t1Var.H;
        if (qh6Var != null) {
            fd6Var.m(qh6Var, true);
        }
        qh6 j = fd6.j(this.e, this.f, this.g);
        this.d = j;
        t1Var.H = j;
        int u0 = gyb.u0(gyb.we, t1Var.J);
        RectF rectF = ProfileActivity.s7;
        this.d.h(gyb.p1(0.8f, u0), gyb.p1(1.3f, u0), gyb.p1(1.0f, u0), gyb.p1(4.0f, u0));
        this.d.x.setStrokeWidth(bm.O(1.25f));
        fd6Var.b(this.d, null);
    }
}
