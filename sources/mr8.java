// default package

import android.content.Context;
import android.graphics.Canvas;
import android.os.SystemClock;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class mr8 extends gg9 {
    public final l75 g3;
    public long h3;
    public final /* synthetic */ sr8 i3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mr8(sr8 sr8Var, Context context) {
        super(context, null);
        this.i3 = sr8Var;
        this.g3 = new l75(8);
    }

    @Override // gg9
    public final boolean K0(float f) {
        return f >= ((float) (this.i3.u1 + bm.m));
    }

    @Override // gg9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        sr8 sr8Var = this.i3;
        if (sr8Var.B1) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long abs = Math.abs(this.h3 - elapsedRealtime);
            if (abs > 17) {
                abs = 16;
            }
            this.h3 = elapsedRealtime;
            sr8Var.z1 = jo4.A(abs, sr8Var.A1, 1800.0f, sr8Var.z1);
            while (true) {
                f = sr8Var.z1;
                float f2 = sr8Var.A1 * 2.0f;
                if (f < f2) {
                    break;
                } else {
                    sr8Var.z1 = f - f2;
                }
            }
            sr8Var.y1.setTranslate(f, 0.0f);
            sr8Var.x1.setLocalMatrix(sr8Var.y1);
            m1();
            invalidate();
        }
        super.dispatchDraw(canvas);
        int measuredHeight = getMeasuredHeight() - bm.n;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight2 = getMeasuredHeight();
        l75 l75Var = this.g3;
        l75Var.setBounds(0, measuredHeight, measuredWidth, measuredHeight2);
        l75Var.b(gyb.u0(gyb.c5, this.o2));
        l75Var.draw(canvas);
    }
}
