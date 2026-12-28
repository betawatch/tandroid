// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class he8 implements uc9 {
    public final /* synthetic */ bf8 a;

    public he8(bf8 bf8Var) {
        this.a = bf8Var;
    }

    @Override // uc9
    public final void B(View view, id9 id9Var, boolean z, boolean z2) {
        o28 o28Var = new o28(this, id9Var, view, (byte) 9);
        if (z) {
            o28Var.run();
        } else {
            this.a.X(o28Var);
        }
    }

    @Override // uc9
    public final boolean J() {
        return true;
    }

    @Override // uc9
    public final boolean L() {
        ((hkb) this.a.u1).b(false);
        return false;
    }

    @Override // uc9
    public final boolean n0() {
        return false;
    }

    @Override // uc9
    public final void b0() {
    }

    @Override // uc9
    public final void Z(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
