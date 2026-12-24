// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class bg8 implements gf9 {
    public final /* synthetic */ vg8 a;

    public bg8(vg8 vg8Var) {
        this.a = vg8Var;
    }

    @Override // gf9
    public final boolean B() {
        return false;
    }

    @Override // gf9
    public final void b(View view, vf9 vf9Var, boolean z, boolean z2) {
        w38 w38Var = new w38(this, vf9Var, view, (byte) 9);
        if (z) {
            w38Var.run();
        } else {
            this.a.X(w38Var);
        }
    }

    @Override // gf9
    public final boolean c() {
        return true;
    }

    @Override // gf9
    public final boolean p() {
        ((hob) this.a.r1).b(false);
        return false;
    }

    @Override // gf9
    public final void y() {
    }

    @Override // gf9
    public final void w(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
