// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class r78 implements p69 {
    public final /* synthetic */ m88 a;

    public r78(m88 m88Var) {
        this.a = m88Var;
    }

    @Override // p69
    public final void a(View view, e79 e79Var, boolean z, boolean z2) {
        oe7 oe7Var = new oe7(this, e79Var, view, (byte) 29);
        if (z) {
            oe7Var.run();
        } else {
            this.a.d0(oe7Var);
        }
    }

    @Override // p69
    public final boolean b() {
        return true;
    }

    @Override // p69
    public final boolean c() {
        ((teb) this.a.A1).b(false);
        return false;
    }

    @Override // p69
    public final boolean n() {
        return false;
    }

    @Override // p69
    public final void k() {
    }

    @Override // p69
    public final void j(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
