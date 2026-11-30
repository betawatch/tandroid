// default package

import android.graphics.RectF;
import android.text.Layout;
import android.text.style.ClickableSpan;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class q1 extends m01 {
    public dd6 d;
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

    @Override // m01
    public final void c(boolean z) {
        hl.e3(new c1(this, (byte) 1), z ? 0L : 350L);
    }

    @Override // m01
    public final void d() {
        t1 t1Var = this.h;
        s86 s86Var = t1Var.F;
        dd6 dd6Var = t1Var.H;
        if (dd6Var != null) {
            s86Var.m(dd6Var, true);
        }
        dd6 j = s86.j(this.e, this.f, this.g);
        this.d = j;
        t1Var.H = j;
        int v0 = xrb.v0(xrb.Ce, t1Var.J);
        RectF rectF = ProfileActivity.Z6;
        this.d.g(xrb.p1(0.8f, v0), xrb.p1(1.3f, v0), xrb.p1(1.0f, v0), xrb.p1(4.0f, v0));
        this.d.x.setStrokeWidth(hl.O(1.25f));
        s86Var.b(this.d, null);
    }
}
