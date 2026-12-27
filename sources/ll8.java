// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ll8 implements vk9 {
    public final /* synthetic */ fm8 a;

    public ll8(fm8 fm8Var) {
        this.a = fm8Var;
    }

    @Override // vk9
    public final boolean E0() {
        return false;
    }

    @Override // vk9
    public final boolean S() {
        ((xub) this.a.u1).b(false);
        return false;
    }

    @Override // vk9
    public final void o(View view, kl9 kl9Var, boolean z, boolean z2) {
        h98 h98Var = new h98(this, kl9Var, view, (byte) 9);
        if (z) {
            h98Var.run();
        } else {
            this.a.X(h98Var);
        }
    }

    @Override // vk9
    public final boolean v() {
        return true;
    }

    @Override // vk9
    public final void w0() {
    }

    @Override // vk9
    public final void r0(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
