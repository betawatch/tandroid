// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class b88 implements w69 {
    public final /* synthetic */ x88 a;

    public b88(x88 x88Var) {
        this.a = x88Var;
    }

    @Override // w69
    public final void a(View view, l79 l79Var, boolean z, boolean z2) {
        kf7 kf7Var = new kf7(this, l79Var, view, (byte) 24);
        if (z) {
            kf7Var.run();
        } else {
            this.a.d0(kf7Var);
        }
    }

    @Override // w69
    public final boolean b() {
        return true;
    }

    @Override // w69
    public final boolean c() {
        ((cfb) this.a.G1).b(false);
        return false;
    }

    @Override // w69
    public final boolean n() {
        return false;
    }

    @Override // w69
    public final void m() {
    }

    @Override // w69
    public final void j(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
