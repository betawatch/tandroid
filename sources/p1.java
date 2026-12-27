// default package

import android.graphics.RectF;
import android.text.Layout;
import android.text.style.ClickableSpan;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class p1 extends e31 {
    public un6 d;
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

    @Override // e31
    public final void c(boolean z) {
        an.i3(new b1(this, (byte) 1), z ? 0L : 350L);
    }

    @Override // e31
    public final void d() {
        s1 s1Var = this.h;
        kj6 kj6Var = s1Var.I;
        un6 un6Var = s1Var.K;
        if (un6Var != null) {
            kj6Var.m(un6Var, true);
        }
        un6 j = kj6.j(this.e, this.f, this.g);
        this.d = j;
        s1Var.K = j;
        int u0 = fqd.u0(fqd.we, s1Var.M);
        RectF rectF = ProfileActivity.o7;
        this.d.h(fqd.q1(0.8f, u0), fqd.q1(1.3f, u0), fqd.q1(1.0f, u0), fqd.q1(4.0f, u0));
        this.d.x.setStrokeWidth(an.O(1.25f));
        kj6Var.b(this.d, null);
    }
}
