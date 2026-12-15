// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ge8 implements fd9 {
    public final /* synthetic */ bf8 a;

    public ge8(bf8 bf8Var) {
        this.a = bf8Var;
    }

    @Override // fd9
    public final void m(View view, ud9 ud9Var, boolean z, boolean z2) {
        ra8 ra8Var = new ra8(this, ud9Var, view, (byte) 3);
        if (z) {
            ra8Var.run();
        } else {
            this.a.X(ra8Var);
        }
    }

    @Override // fd9
    public final boolean n() {
        return true;
    }

    @Override // fd9
    public final boolean o() {
        ((xlb) this.a.r1).b(false);
        return false;
    }

    @Override // fd9
    public final boolean x() {
        return false;
    }

    @Override // fd9
    public final void v() {
    }

    @Override // fd9
    public final void t(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
