// default package

import android.graphics.RectF;
import android.text.Layout;
import android.text.style.ClickableSpan;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class p1 extends t11 {
    public ge6 d;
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

    @Override // t11
    public final void c(boolean z) {
        pm.i3(new b1(this, (byte) 1), z ? 0L : 350L);
    }

    @Override // t11
    public final void d() {
        s1 s1Var = this.h;
        x96 x96Var = s1Var.I;
        ge6 ge6Var = s1Var.K;
        if (ge6Var != null) {
            x96Var.m(ge6Var, true);
        }
        ge6 j = x96.j(this.e, this.f, this.g);
        this.d = j;
        s1Var.K = j;
        int u0 = ave.u0(ave.we, s1Var.M);
        RectF rectF = ProfileActivity.o7;
        this.d.g(ave.q1(0.8f, u0), ave.q1(1.3f, u0), ave.q1(1.0f, u0), ave.q1(4.0f, u0));
        this.d.x.setStrokeWidth(pm.O(1.25f));
        x96Var.b(this.d, null);
    }
}
