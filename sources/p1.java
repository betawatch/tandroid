// default package

import android.graphics.RectF;
import android.text.Layout;
import android.text.style.ClickableSpan;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class p1 extends j31 {
    public ao6 d;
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

    @Override // j31
    public final void c(boolean z) {
        cn.h3(new b1(this, (byte) 1), z ? 0L : 350L);
    }

    @Override // j31
    public final void d() {
        s1 s1Var = this.h;
        qj6 qj6Var = s1Var.I;
        ao6 ao6Var = s1Var.K;
        if (ao6Var != null) {
            qj6Var.m(ao6Var, true);
        }
        ao6 j = qj6.j(this.e, this.f, this.g);
        this.d = j;
        s1Var.K = j;
        int u0 = d7c.u0(d7c.we, s1Var.M);
        RectF rectF = ProfileActivity.o7;
        this.d.h(d7c.q1(0.8f, u0), d7c.q1(1.3f, u0), d7c.q1(1.0f, u0), d7c.q1(4.0f, u0));
        this.d.x.setStrokeWidth(cn.O(1.25f));
        qj6Var.b(this.d, null);
    }
}
