// default package

import android.content.Context;
import android.graphics.Canvas;
import android.os.SystemClock;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ly8 extends pn9 {
    public final bd5 i3;
    public long j3;
    public final /* synthetic */ sy8 k3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ly8(sy8 sy8Var, Context context) {
        super(context, null);
        this.k3 = sy8Var;
        this.i3 = new bd5(8);
    }

    @Override // pn9
    public final boolean L0(float f) {
        return f >= ((float) (this.k3.x1 + an.m));
    }

    @Override // pn9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        sy8 sy8Var = this.k3;
        if (sy8Var.E1) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long abs = Math.abs(this.j3 - elapsedRealtime);
            if (abs > 17) {
                abs = 16;
            }
            this.j3 = elapsedRealtime;
            sy8Var.C1 = cz6.c(abs, sy8Var.D1, 1800.0f, sy8Var.C1);
            while (true) {
                f = sy8Var.C1;
                float f2 = sy8Var.D1 * 2.0f;
                if (f < f2) {
                    break;
                } else {
                    sy8Var.C1 = f - f2;
                }
            }
            sy8Var.B1.setTranslate(f, 0.0f);
            sy8Var.A1.setLocalMatrix(sy8Var.B1);
            n1();
            invalidate();
        }
        super.dispatchDraw(canvas);
        int measuredHeight = getMeasuredHeight() - an.n;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight2 = getMeasuredHeight();
        bd5 bd5Var = this.i3;
        bd5Var.setBounds(0, measuredHeight, measuredWidth, measuredHeight2);
        bd5Var.b(fqd.u0(fqd.c5, this.r2));
        bd5Var.draw(canvas);
    }
}
