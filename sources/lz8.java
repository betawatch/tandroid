// default package

import android.content.Context;
import android.graphics.Canvas;
import android.os.SystemClock;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class lz8 extends oo9 {
    public final cd5 i3;
    public long j3;
    public final /* synthetic */ sz8 k3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lz8(sz8 sz8Var, Context context) {
        super(context, null);
        this.k3 = sz8Var;
        this.i3 = new cd5(8);
    }

    @Override // oo9
    public final boolean L0(float f) {
        return f >= ((float) (this.k3.x1 + an.m));
    }

    @Override // oo9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        sz8 sz8Var = this.k3;
        if (sz8Var.E1) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long abs = Math.abs(this.j3 - elapsedRealtime);
            if (abs > 17) {
                abs = 16;
            }
            this.j3 = elapsedRealtime;
            sz8Var.C1 = qz6.c(abs, sz8Var.D1, 1800.0f, sz8Var.C1);
            while (true) {
                f = sz8Var.C1;
                float f2 = sz8Var.D1 * 2.0f;
                if (f < f2) {
                    break;
                } else {
                    sz8Var.C1 = f - f2;
                }
            }
            sz8Var.B1.setTranslate(f, 0.0f);
            sz8Var.A1.setLocalMatrix(sz8Var.B1);
            n1();
            invalidate();
        }
        super.dispatchDraw(canvas);
        int measuredHeight = getMeasuredHeight() - an.n;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight2 = getMeasuredHeight();
        cd5 cd5Var = this.i3;
        cd5Var.setBounds(0, measuredHeight, measuredWidth, measuredHeight2);
        cd5Var.b(ord.u0(ord.c5, this.r2));
        cd5Var.draw(canvas);
    }
}
