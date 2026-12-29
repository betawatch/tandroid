// default package

import android.content.Context;
import android.graphics.Canvas;
import android.os.SystemClock;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ts8 extends ch9 {
    public final a95 i3;
    public long j3;
    public final /* synthetic */ at8 k3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ts8(at8 at8Var, Context context) {
        super(context, null);
        this.k3 = at8Var;
        this.i3 = new a95(8);
    }

    @Override // ch9
    public final boolean L0(float f) {
        return f >= ((float) (this.k3.x1 + nm.m));
    }

    @Override // ch9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        at8 at8Var = this.k3;
        if (at8Var.E1) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long abs = Math.abs(this.j3 - elapsedRealtime);
            if (abs > 17) {
                abs = 16;
            }
            this.j3 = elapsedRealtime;
            at8Var.C1 = zt6.d(abs, at8Var.D1, 1800.0f, at8Var.C1);
            while (true) {
                f = at8Var.C1;
                float f2 = at8Var.D1 * 2.0f;
                if (f < f2) {
                    break;
                } else {
                    at8Var.C1 = f - f2;
                }
            }
            at8Var.B1.setTranslate(f, 0.0f);
            at8Var.A1.setLocalMatrix(at8Var.B1);
            n1();
            invalidate();
        }
        super.dispatchDraw(canvas);
        int measuredHeight = getMeasuredHeight() - nm.n;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight2 = getMeasuredHeight();
        a95 a95Var = this.i3;
        a95Var.setBounds(0, measuredHeight, measuredWidth, measuredHeight2);
        a95Var.b(yle.u0(yle.c5, this.r2));
        a95Var.draw(canvas);
    }
}
