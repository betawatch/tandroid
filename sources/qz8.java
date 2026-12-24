// default package

import android.content.Context;
import android.graphics.Canvas;
import android.os.SystemClock;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class qz8 extends uo9 {
    public final id5 i3;
    public long j3;
    public final /* synthetic */ wz8 k3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qz8(wz8 wz8Var, Context context) {
        super(context, null);
        this.k3 = wz8Var;
        this.i3 = new id5(8);
    }

    @Override // uo9
    public final boolean L0(float f) {
        return f >= ((float) (this.k3.x1 + cn.m));
    }

    @Override // uo9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        wz8 wz8Var = this.k3;
        if (wz8Var.E1) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long abs = Math.abs(this.j3 - elapsedRealtime);
            if (abs > 17) {
                abs = 16;
            }
            this.j3 = elapsedRealtime;
            wz8Var.C1 = yz6.b(abs, wz8Var.D1, 1800.0f, wz8Var.C1);
            while (true) {
                f = wz8Var.C1;
                float f2 = wz8Var.D1 * 2.0f;
                if (f < f2) {
                    break;
                } else {
                    wz8Var.C1 = f - f2;
                }
            }
            wz8Var.B1.setTranslate(f, 0.0f);
            wz8Var.A1.setLocalMatrix(wz8Var.B1);
            n1();
            invalidate();
        }
        super.dispatchDraw(canvas);
        int measuredHeight = getMeasuredHeight() - cn.n;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight2 = getMeasuredHeight();
        id5 id5Var = this.i3;
        id5Var.setBounds(0, measuredHeight, measuredWidth, measuredHeight2);
        id5Var.b(l8c.u0(l8c.c5, this.r2));
        id5Var.draw(canvas);
    }
}
