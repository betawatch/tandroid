// default package

import android.graphics.RectF;
import android.text.Layout;
import android.text.style.ClickableSpan;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class q1 extends x01 {
    public ae6 d;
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

    @Override // x01
    public final void c(boolean z) {
        gl.e3(new c1(this, (byte) 1), z ? 0L : 350L);
    }

    @Override // x01
    public final void d() {
        t1 t1Var = this.h;
        q96 q96Var = t1Var.F;
        ae6 ae6Var = t1Var.H;
        if (ae6Var != null) {
            q96Var.m(ae6Var, true);
        }
        ae6 j = q96.j(this.e, this.f, this.g);
        this.d = j;
        t1Var.H = j;
        int v0 = etb.v0(etb.Ce, t1Var.J);
        RectF rectF = ProfileActivity.Z6;
        this.d.g(etb.p1(0.8f, v0), etb.p1(1.3f, v0), etb.p1(1.0f, v0), etb.p1(4.0f, v0));
        this.d.x.setStrokeWidth(gl.O(1.25f));
        q96Var.b(this.d, null);
    }
}
