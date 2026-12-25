// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class pl8 implements al9 {
    public final /* synthetic */ jm8 a;

    public pl8(jm8 jm8Var) {
        this.a = jm8Var;
    }

    @Override // al9
    public final boolean A() {
        ((evb) this.a.u1).b(false);
        return false;
    }

    @Override // al9
    public final boolean Q() {
        return false;
    }

    @Override // al9
    public final void y(View view, pl9 pl9Var, boolean z, boolean z2) {
        m98 m98Var = new m98(this, pl9Var, view, (byte) 9);
        if (z) {
            m98Var.run();
        } else {
            this.a.X(m98Var);
        }
    }

    @Override // al9
    public final boolean z() {
        return true;
    }

    @Override // al9
    public final void M() {
    }

    @Override // al9
    public final void H(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
