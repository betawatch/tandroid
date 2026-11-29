// default package

import android.graphics.RectF;
import android.text.Layout;
import android.text.style.ClickableSpan;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class q1 extends l11 {
    public uc6 d;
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

    @Override // l11
    public final void c(boolean z) {
        hm.d3(new c1(this, (byte) 1), z ? 0L : 350L);
    }

    @Override // l11
    public final void d() {
        t1 t1Var = this.h;
        k86 k86Var = t1Var.F;
        uc6 uc6Var = t1Var.H;
        if (uc6Var != null) {
            k86Var.m(uc6Var, true);
        }
        uc6 j = k86.j(this.e, this.f, this.g);
        this.d = j;
        t1Var.H = j;
        int v0 = brb.v0(brb.Ce, t1Var.J);
        RectF rectF = ProfileActivity.e7;
        this.d.g(brb.p1(0.8f, v0), brb.p1(1.3f, v0), brb.p1(1.0f, v0), brb.p1(4.0f, v0));
        this.d.x.setStrokeWidth(hm.N(1.25f));
        k86Var.b(this.d, null);
    }
}
