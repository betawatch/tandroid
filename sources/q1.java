// default package

import android.graphics.RectF;
import android.text.Layout;
import android.text.style.ClickableSpan;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class q1 extends u11 {
    public pg6 d;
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
        am.g3(new c1(this, (byte) 1), z ? 0L : 350L);
    }

    @Override // u11
    public final void d() {
        t1 t1Var = this.h;
        ec6 ec6Var = t1Var.F;
        pg6 pg6Var = t1Var.H;
        if (pg6Var != null) {
            ec6Var.m(pg6Var, true);
        }
        pg6 j = ec6.j(this.e, this.f, this.g);
        this.d = j;
        t1Var.H = j;
        int w0 = jwb.w0(jwb.Ce, t1Var.J);
        RectF rectF = ProfileActivity.s7;
        this.d.g(jwb.r1(0.8f, w0), jwb.r1(1.3f, w0), jwb.r1(1.0f, w0), jwb.r1(4.0f, w0));
        this.d.x.setStrokeWidth(am.O(1.25f));
        ec6Var.b(this.d, null);
    }
}
