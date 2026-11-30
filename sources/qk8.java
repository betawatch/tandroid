// default package

import android.content.Context;
import android.graphics.Canvas;
import android.os.SystemClock;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class qk8 extends l99 {
    public final k25 f3;
    public long g3;
    public final /* synthetic */ wk8 h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qk8(wk8 wk8Var, Context context) {
        super(context, null);
        this.h3 = wk8Var;
        this.f3 = new k25(8);
    }

    @Override // l99
    public final boolean H0(float f) {
        return f >= ((float) (this.h3.y1 + gl.m));
    }

    @Override // l99, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        wk8 wk8Var = this.h3;
        if (wk8Var.F1) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long abs = Math.abs(this.g3 - elapsedRealtime);
            if (abs > 17) {
                abs = 16;
            }
            this.g3 = elapsedRealtime;
            wk8Var.D1 = uv6.d(abs, wk8Var.E1, 1800.0f, wk8Var.D1);
            while (true) {
                f = wk8Var.D1;
                float f2 = wk8Var.E1 * 2.0f;
                if (f < f2) {
                    break;
                } else {
                    wk8Var.D1 = f - f2;
                }
            }
            wk8Var.C1.setTranslate(f, 0.0f);
            wk8Var.B1.setLocalMatrix(wk8Var.C1);
            k1();
            invalidate();
        }
        super.dispatchDraw(canvas);
        int measuredHeight = getMeasuredHeight() - gl.n;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight2 = getMeasuredHeight();
        k25 k25Var = this.f3;
        k25Var.setBounds(0, measuredHeight, measuredWidth, measuredHeight2);
        k25Var.b(pqb.v0(pqb.i5, this.o2));
        k25Var.draw(canvas);
    }
}
