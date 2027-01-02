// default package

import android.graphics.RectF;
import android.text.Layout;
import android.text.style.ClickableSpan;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class p1 extends o11 {
    public ec6 d;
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

    @Override // o11
    public final void c(boolean z) {
        pm.i3(new b1(this, (byte) 1), z ? 0L : 350L);
    }

    @Override // o11
    public final void d() {
        s1 s1Var = this.h;
        u76 u76Var = s1Var.I;
        ec6 ec6Var = s1Var.K;
        if (ec6Var != null) {
            u76Var.n(ec6Var, true);
        }
        ec6 k = u76.k(this.e, this.f, this.g);
        this.d = k;
        s1Var.K = k;
        int u0 = eve.u0(eve.we, s1Var.M);
        RectF rectF = ProfileActivity.o7;
        this.d.g(eve.q1(0.8f, u0), eve.q1(1.3f, u0), eve.q1(1.0f, u0), eve.q1(4.0f, u0));
        this.d.x.setStrokeWidth(pm.O(1.25f));
        u76Var.b(this.d, null);
    }
}
