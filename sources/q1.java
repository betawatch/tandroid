// default package

import android.graphics.RectF;
import android.text.Layout;
import android.text.style.ClickableSpan;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class q1 extends u11 {
    public qg6 d;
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
        fc6 fc6Var = t1Var.F;
        qg6 qg6Var = t1Var.H;
        if (qg6Var != null) {
            fc6Var.m(qg6Var, true);
        }
        qg6 j = fc6.j(this.e, this.f, this.g);
        this.d = j;
        t1Var.H = j;
        int w0 = nwb.w0(nwb.Ce, t1Var.J);
        RectF rectF = ProfileActivity.s7;
        this.d.g(nwb.r1(0.8f, w0), nwb.r1(1.3f, w0), nwb.r1(1.0f, w0), nwb.r1(4.0f, w0));
        this.d.x.setStrokeWidth(bm.O(1.25f));
        fc6Var.b(this.d, null);
    }
}
