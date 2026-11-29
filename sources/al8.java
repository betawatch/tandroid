// default package

import android.content.Context;
import android.graphics.Canvas;
import android.os.SystemClock;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class al8 extends u99 {
    public final f35 f3;
    public long g3;
    public final /* synthetic */ gl8 h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public al8(gl8 gl8Var, Context context) {
        super(context, null);
        this.h3 = gl8Var;
        this.f3 = new f35(8);
    }

    @Override // u99
    public final boolean G0(float f) {
        return f >= ((float) (this.h3.y1 + hm.m));
    }

    @Override // u99, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        gl8 gl8Var = this.h3;
        if (gl8Var.F1) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long abs = Math.abs(this.g3 - elapsedRealtime);
            if (abs > 17) {
                abs = 16;
            }
            this.g3 = elapsedRealtime;
            gl8Var.D1 = ow6.d(abs, gl8Var.E1, 1800.0f, gl8Var.D1);
            while (true) {
                f = gl8Var.D1;
                float f2 = gl8Var.E1 * 2.0f;
                if (f < f2) {
                    break;
                } else {
                    gl8Var.D1 = f - f2;
                }
            }
            gl8Var.C1.setTranslate(f, 0.0f);
            gl8Var.B1.setLocalMatrix(gl8Var.C1);
            j1();
            invalidate();
        }
        super.dispatchDraw(canvas);
        int measuredHeight = getMeasuredHeight() - hm.n;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight2 = getMeasuredHeight();
        f35 f35Var = this.f3;
        f35Var.setBounds(0, measuredHeight, measuredWidth, measuredHeight2);
        f35Var.b(brb.v0(brb.i5, this.o2));
        f35Var.draw(canvas);
    }
}
