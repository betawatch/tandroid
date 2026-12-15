// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class je8 implements id9 {
    public final /* synthetic */ ef8 a;

    public je8(ef8 ef8Var) {
        this.a = ef8Var;
    }

    @Override // id9
    public final void m(View view, xd9 xd9Var, boolean z, boolean z2) {
        ua8 ua8Var = new ua8(this, xd9Var, view, (byte) 3);
        if (z) {
            ua8Var.run();
        } else {
            this.a.X(ua8Var);
        }
    }

    @Override // id9
    public final boolean n() {
        return true;
    }

    @Override // id9
    public final boolean o() {
        ((emb) this.a.r1).b(false);
        return false;
    }

    @Override // id9
    public final boolean y() {
        return false;
    }

    @Override // id9
    public final void u() {
    }

    @Override // id9
    public final void t(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
