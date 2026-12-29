// default package

import android.graphics.RectF;
import android.text.Layout;
import android.text.style.ClickableSpan;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class p1 extends e21 {
    public uh6 d;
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

    @Override // e21
    public final void c(boolean z) {
        nm.i3(new b1(this, (byte) 1), z ? 0L : 350L);
    }

    @Override // e21
    public final void d() {
        s1 s1Var = this.h;
        ld6 ld6Var = s1Var.I;
        uh6 uh6Var = s1Var.K;
        if (uh6Var != null) {
            ld6Var.m(uh6Var, true);
        }
        uh6 j = ld6.j(this.e, this.f, this.g);
        this.d = j;
        s1Var.K = j;
        int u0 = yle.u0(yle.we, s1Var.M);
        RectF rectF = ProfileActivity.o7;
        this.d.g(yle.q1(0.8f, u0), yle.q1(1.3f, u0), yle.q1(1.0f, u0), yle.q1(4.0f, u0));
        this.d.x.setStrokeWidth(nm.O(1.25f));
        ld6Var.b(this.d, null);
    }
}
