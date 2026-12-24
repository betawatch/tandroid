// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class pm8 implements am9 {
    public final /* synthetic */ jn8 a;

    public pm8(jn8 jn8Var) {
        this.a = jn8Var;
    }

    @Override // am9
    public final boolean A() {
        ((cwb) this.a.u1).b(false);
        return false;
    }

    @Override // am9
    public final boolean Q() {
        return false;
    }

    @Override // am9
    public final void y(View view, pm9 pm9Var, boolean z, boolean z2) {
        r98 r98Var = new r98(this, pm9Var, view, (byte) 10);
        if (z) {
            r98Var.run();
        } else {
            this.a.X(r98Var);
        }
    }

    @Override // am9
    public final boolean z() {
        return true;
    }

    @Override // am9
    public final void M() {
    }

    @Override // am9
    public final void H(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
