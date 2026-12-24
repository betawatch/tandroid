// default package

import android.graphics.RectF;
import android.text.Layout;
import android.text.style.ClickableSpan;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class p1 extends l31 {
    public do6 d;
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

    @Override // l31
    public final void c(boolean z) {
        cn.h3(new b1(this, (byte) 1), z ? 0L : 350L);
    }

    @Override // l31
    public final void d() {
        s1 s1Var = this.h;
        sj6 sj6Var = s1Var.I;
        do6 do6Var = s1Var.K;
        if (do6Var != null) {
            sj6Var.m(do6Var, true);
        }
        do6 j = sj6.j(this.e, this.f, this.g);
        this.d = j;
        s1Var.K = j;
        int u0 = l8c.u0(l8c.we, s1Var.M);
        RectF rectF = ProfileActivity.o7;
        this.d.h(l8c.q1(0.8f, u0), l8c.q1(1.3f, u0), l8c.q1(1.0f, u0), l8c.q1(4.0f, u0));
        this.d.x.setStrokeWidth(cn.O(1.25f));
        sj6Var.b(this.d, null);
    }
}
