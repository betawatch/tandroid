// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class dl8 implements gk9 {
    public final /* synthetic */ xl8 a;

    public dl8(xl8 xl8Var) {
        this.a = xl8Var;
    }

    @Override // gk9
    public final boolean A() {
        return true;
    }

    @Override // gk9
    public final boolean E() {
        ((bub) this.a.u1).b(false);
        return false;
    }

    @Override // gk9
    public final boolean S() {
        return false;
    }

    @Override // gk9
    public final void z(View view, vk9 vk9Var, boolean z, boolean z2) {
        yf8 yf8Var = new yf8(this, vk9Var, view, (byte) 5);
        if (z) {
            yf8Var.run();
        } else {
            this.a.X(yf8Var);
        }
    }

    @Override // gk9
    public final void O() {
    }

    @Override // gk9
    public final void K(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
