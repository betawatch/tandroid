// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class cc8 implements ya9 {
    public final /* synthetic */ wc8 a;

    public cc8(wc8 wc8Var) {
        this.a = wc8Var;
    }

    @Override // ya9
    public final void j(View view, nb9 nb9Var, boolean z, boolean z2) {
        bc8 bc8Var = new bc8(this, nb9Var, view, (byte) 0);
        if (z) {
            bc8Var.run();
        } else {
            this.a.f0(bc8Var);
        }
    }

    @Override // ya9
    public final boolean k() {
        return true;
    }

    @Override // ya9
    public final boolean m() {
        ((ljb) this.a.K1).b(false);
        return false;
    }

    @Override // ya9
    public final boolean u() {
        return false;
    }

    @Override // ya9
    public final void s() {
    }

    @Override // ya9
    public final void q(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
