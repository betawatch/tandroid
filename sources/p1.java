// default package

import android.graphics.RectF;
import android.text.Layout;
import android.text.style.ClickableSpan;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class p1 extends d21 {
    public qh6 d;
    public final /* synthetic */ Layout e;
    public final /* synthetic */ ClickableSpan f;
    public final /* synthetic */ float g;
    public final /* synthetic */ s1 h;

    public p1(s1 s1Var, Layout layout, ClickableSpan clickableSpan, float f) {
        this.h = s1Var;
        this.e = layout;
        this.f = clickableSpan;
        this.g = f;
    }

    @Override // d21
    public final void c(boolean z) {
        nm.i3(new b1(this, (byte) 1), z ? 0L : 350L);
    }

    @Override // d21
    public final void d() {
        s1 s1Var = this.h;
        hd6 hd6Var = s1Var.I;
        qh6 qh6Var = s1Var.K;
        if (qh6Var != null) {
            hd6Var.m(qh6Var, true);
        }
        qh6 j = hd6.j(this.e, this.f, this.g);
        this.d = j;
        s1Var.K = j;
        int u0 = aje.u0(aje.we, s1Var.M);
        RectF rectF = ProfileActivity.o7;
        this.d.h(aje.q1(0.8f, u0), aje.q1(1.3f, u0), aje.q1(1.0f, u0), aje.q1(4.0f, u0));
        this.d.x.setStrokeWidth(nm.O(1.25f));
        hd6Var.b(this.d, null);
    }
}
