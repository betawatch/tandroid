// default package

import android.graphics.RectF;
import android.text.Layout;
import android.text.style.ClickableSpan;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class q1 extends u11 {
    public nh6 d;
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
        cd6 cd6Var = t1Var.F;
        nh6 nh6Var = t1Var.H;
        if (nh6Var != null) {
            cd6Var.m(nh6Var, true);
        }
        nh6 j = cd6.j(this.e, this.f, this.g);
        this.d = j;
        t1Var.H = j;
        int u0 = cyb.u0(cyb.we, t1Var.J);
        RectF rectF = ProfileActivity.s7;
        this.d.h(cyb.p1(0.8f, u0), cyb.p1(1.3f, u0), cyb.p1(1.0f, u0), cyb.p1(4.0f, u0));
        this.d.x.setStrokeWidth(bm.O(1.25f));
        cd6Var.b(this.d, null);
    }
}
