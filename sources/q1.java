// default package

import android.graphics.RectF;
import android.text.Layout;
import android.text.style.ClickableSpan;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class q1 extends u11 {
    public oh6 d;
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
        dd6 dd6Var = t1Var.F;
        oh6 oh6Var = t1Var.H;
        if (oh6Var != null) {
            dd6Var.m(oh6Var, true);
        }
        oh6 j = dd6.j(this.e, this.f, this.g);
        this.d = j;
        t1Var.H = j;
        int u0 = eyb.u0(eyb.we, t1Var.J);
        RectF rectF = ProfileActivity.s7;
        this.d.h(eyb.p1(0.8f, u0), eyb.p1(1.3f, u0), eyb.p1(1.0f, u0), eyb.p1(4.0f, u0));
        this.d.x.setStrokeWidth(bm.O(1.25f));
        dd6Var.b(this.d, null);
    }
}
