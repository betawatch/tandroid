// default package

import android.graphics.RectF;
import android.text.Layout;
import android.text.style.ClickableSpan;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class p1 extends k21 {
    public um6 d;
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

    @Override // k21
    public final void c(boolean z) {
        cm.g3(new b1(this, (byte) 1), z ? 0L : 350L);
    }

    @Override // k21
    public final void d() {
        s1 s1Var = this.h;
        ji6 ji6Var = s1Var.I;
        um6 um6Var = s1Var.K;
        if (um6Var != null) {
            ji6Var.m(um6Var, true);
        }
        um6 j = ji6.j(this.e, this.f, this.g);
        this.d = j;
        s1Var.K = j;
        int u0 = j6c.u0(j6c.we, s1Var.M);
        RectF rectF = ProfileActivity.v7;
        this.d.h(j6c.p1(0.8f, u0), j6c.p1(1.3f, u0), j6c.p1(1.0f, u0), j6c.p1(4.0f, u0));
        this.d.x.setStrokeWidth(cm.O(1.25f));
        ji6Var.b(this.d, null);
    }
}
