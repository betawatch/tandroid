// default package

import android.graphics.RectF;
import android.text.Layout;
import android.text.style.ClickableSpan;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class q1 extends j11 {
    public ue6 d;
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
        ja6 ja6Var = t1Var.F;
        ue6 ue6Var = t1Var.H;
        if (ue6Var != null) {
            ja6Var.m(ue6Var, true);
        }
        ue6 j = ja6.j(this.e, this.f, this.g);
        this.d = j;
        t1Var.H = j;
        int v0 = wtb.v0(wtb.Ce, t1Var.J);
        RectF rectF = ProfileActivity.Z6;
        this.d.g(wtb.p1(0.8f, v0), wtb.p1(1.3f, v0), wtb.p1(1.0f, v0), wtb.p1(4.0f, v0));
        this.d.x.setStrokeWidth(ol.O(1.25f));
        ja6Var.b(this.d, null);
    }
}
