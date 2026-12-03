// default package

import android.graphics.RectF;
import android.text.Layout;
import android.text.style.ClickableSpan;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class q1 extends j11 {
    public ve6 d;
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

    @Override // j11
    public final void c(boolean z) {
        ol.e3(new c1(this, (byte) 1), z ? 0L : 350L);
    }

    @Override // j11
    public final void d() {
        t1 t1Var = this.h;
        ka6 ka6Var = t1Var.F;
        ve6 ve6Var = t1Var.H;
        if (ve6Var != null) {
            ka6Var.m(ve6Var, true);
        }
        ve6 j = ka6.j(this.e, this.f, this.g);
        this.d = j;
        t1Var.H = j;
        int v0 = xtb.v0(xtb.Ce, t1Var.J);
        RectF rectF = ProfileActivity.Z6;
        this.d.g(xtb.p1(0.8f, v0), xtb.p1(1.3f, v0), xtb.p1(1.0f, v0), xtb.p1(4.0f, v0));
        this.d.x.setStrokeWidth(ol.O(1.25f));
        ka6Var.b(this.d, null);
    }
}
