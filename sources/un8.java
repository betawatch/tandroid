// default package

import android.content.Context;
import android.graphics.Canvas;
import android.os.SystemClock;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class un8 extends lc9 {
    public final w45 f3;
    public long g3;
    public final /* synthetic */ ao8 h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public un8(ao8 ao8Var, Context context) {
        super(context, null);
        this.h3 = ao8Var;
        this.f3 = new w45(8);
    }

    @Override // lc9
    public final boolean I0(float f) {
        return f >= ((float) (this.h3.u1 + ol.m));
    }

    @Override // lc9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        ao8 ao8Var = this.h3;
        if (ao8Var.B1) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long abs = Math.abs(this.g3 - elapsedRealtime);
            if (abs > 17) {
                abs = 16;
            }
            this.g3 = elapsedRealtime;
            ao8Var.z1 = my6.d(abs, ao8Var.A1, 1800.0f, ao8Var.z1);
            while (true) {
                f = ao8Var.z1;
                float f2 = ao8Var.A1 * 2.0f;
                if (f < f2) {
                    break;
                } else {
                    ao8Var.z1 = f - f2;
                }
            }
            ao8Var.y1.setTranslate(f, 0.0f);
            ao8Var.x1.setLocalMatrix(ao8Var.y1);
            m1();
            invalidate();
        }
        super.dispatchDraw(canvas);
        int measuredHeight = getMeasuredHeight() - ol.n;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight2 = getMeasuredHeight();
        w45 w45Var = this.f3;
        w45Var.setBounds(0, measuredHeight, measuredWidth, measuredHeight2);
        w45Var.b(wtb.v0(wtb.i5, this.o2));
        w45Var.draw(canvas);
    }
}
