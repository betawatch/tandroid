// default package

import android.graphics.RectF;
import android.text.Layout;
import android.text.style.ClickableSpan;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class q1 extends u11 {
    public lh6 d;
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
        ad6 ad6Var = t1Var.F;
        lh6 lh6Var = t1Var.H;
        if (lh6Var != null) {
            ad6Var.m(lh6Var, true);
        }
        lh6 j = ad6.j(this.e, this.f, this.g);
        this.d = j;
        t1Var.H = j;
        int u0 = vxb.u0(vxb.we, t1Var.J);
        RectF rectF = ProfileActivity.s7;
        this.d.h(vxb.p1(0.8f, u0), vxb.p1(1.3f, u0), vxb.p1(1.0f, u0), vxb.p1(4.0f, u0));
        this.d.x.setStrokeWidth(bm.O(1.25f));
        ad6Var.b(this.d, null);
    }
}
