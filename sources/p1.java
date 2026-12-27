// default package

import android.graphics.RectF;
import android.text.Layout;
import android.text.style.ClickableSpan;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class p1 extends f31 {
    public wn6 d;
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

    @Override // f31
    public final void c(boolean z) {
        an.i3(new b1(this, (byte) 1), z ? 0L : 350L);
    }

    @Override // f31
    public final void d() {
        s1 s1Var = this.h;
        mj6 mj6Var = s1Var.I;
        wn6 wn6Var = s1Var.K;
        if (wn6Var != null) {
            mj6Var.m(wn6Var, true);
        }
        wn6 j = mj6.j(this.e, this.f, this.g);
        this.d = j;
        s1Var.K = j;
        int u0 = ord.u0(ord.we, s1Var.M);
        RectF rectF = ProfileActivity.o7;
        this.d.h(ord.q1(0.8f, u0), ord.q1(1.3f, u0), ord.q1(1.0f, u0), ord.q1(4.0f, u0));
        this.d.x.setStrokeWidth(an.O(1.25f));
        mj6Var.b(this.d, null);
    }
}
