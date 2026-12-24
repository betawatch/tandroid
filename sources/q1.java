// default package

import android.graphics.RectF;
import android.text.Layout;
import android.text.style.ClickableSpan;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class q1 extends r11 {
    public ci6 d;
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

    @Override // r11
    public final void c(boolean z) {
        bm.h3(new c1(this, (byte) 1), z ? 0L : 350L);
    }

    @Override // r11
    public final void d() {
        t1 t1Var = this.h;
        rd6 rd6Var = t1Var.F;
        ci6 ci6Var = t1Var.H;
        if (ci6Var != null) {
            rd6Var.m(ci6Var, true);
        }
        ci6 j = rd6.j(this.e, this.f, this.g);
        this.d = j;
        t1Var.H = j;
        int u0 = p0c.u0(p0c.we, t1Var.J);
        RectF rectF = ProfileActivity.g7;
        this.d.h(p0c.p1(0.8f, u0), p0c.p1(1.3f, u0), p0c.p1(1.0f, u0), p0c.p1(4.0f, u0));
        this.d.x.setStrokeWidth(bm.O(1.25f));
        rd6Var.b(this.d, null);
    }
}
