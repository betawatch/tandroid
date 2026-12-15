// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class me8 implements ld9 {
    public final /* synthetic */ hf8 a;

    public me8(hf8 hf8Var) {
        this.a = hf8Var;
    }

    @Override // ld9
    public final void m(View view, ae9 ae9Var, boolean z, boolean z2) {
        xa8 xa8Var = new xa8(this, ae9Var, view, (byte) 3);
        if (z) {
            xa8Var.run();
        } else {
            this.a.X(xa8Var);
        }
    }

    @Override // ld9
    public final boolean n() {
        return true;
    }

    @Override // ld9
    public final boolean o() {
        ((jmb) this.a.r1).b(false);
        return false;
    }

    @Override // ld9
    public final boolean y() {
        return false;
    }

    @Override // ld9
    public final void u() {
    }

    @Override // ld9
    public final void t(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
