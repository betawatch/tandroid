// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ed8 implements dc9 {
    public final /* synthetic */ zd8 a;

    public ed8(zd8 zd8Var) {
        this.a = zd8Var;
    }

    @Override // dc9
    public final void l(View view, sc9 sc9Var, boolean z, boolean z2) {
        p98 p98Var = new p98(this, sc9Var, view, (byte) 1);
        if (z) {
            p98Var.run();
        } else {
            this.a.X(p98Var);
        }
    }

    @Override // dc9
    public final boolean n() {
        return true;
    }

    @Override // dc9
    public final boolean o() {
        ((lkb) this.a.q1).b(false);
        return false;
    }

    @Override // dc9
    public final boolean y() {
        return false;
    }

    @Override // dc9
    public final void t() {
    }

    @Override // dc9
    public final void r(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
