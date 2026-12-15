// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ke8 implements jd9 {
    public final /* synthetic */ ff8 a;

    public ke8(ff8 ff8Var) {
        this.a = ff8Var;
    }

    @Override // jd9
    public final void m(View view, yd9 yd9Var, boolean z, boolean z2) {
        va8 va8Var = new va8(this, yd9Var, view, (byte) 3);
        if (z) {
            va8Var.run();
        } else {
            this.a.X(va8Var);
        }
    }

    @Override // jd9
    public final boolean n() {
        return true;
    }

    @Override // jd9
    public final boolean o() {
        ((hmb) this.a.r1).b(false);
        return false;
    }

    @Override // jd9
    public final boolean y() {
        return false;
    }

    @Override // jd9
    public final void u() {
    }

    @Override // jd9
    public final void t(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
