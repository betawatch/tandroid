// default package

import android.content.Context;
import android.graphics.Canvas;
import android.os.SystemClock;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ct8 extends bi9 {
    public final t75 f3;
    public long g3;
    public final /* synthetic */ it8 h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ct8(it8 it8Var, Context context) {
        super(context, null);
        this.h3 = it8Var;
        this.f3 = new t75(8);
    }

    @Override // bi9
    public final boolean L0(float f) {
        return f >= ((float) (this.h3.u1 + bm.m));
    }

    @Override // bi9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        it8 it8Var = this.h3;
        if (it8Var.B1) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long abs = Math.abs(this.g3 - elapsedRealtime);
            if (abs > 17) {
                abs = 16;
            }
            this.g3 = elapsedRealtime;
            it8Var.z1 = ho4.A(abs, it8Var.A1, 1800.0f, it8Var.z1);
            while (true) {
                f = it8Var.z1;
                float f2 = it8Var.A1 * 2.0f;
                if (f < f2) {
                    break;
                } else {
                    it8Var.z1 = f - f2;
                }
            }
            it8Var.y1.setTranslate(f, 0.0f);
            it8Var.x1.setLocalMatrix(it8Var.y1);
            n1();
            invalidate();
        }
        super.dispatchDraw(canvas);
        int measuredHeight = getMeasuredHeight() - bm.n;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight2 = getMeasuredHeight();
        t75 t75Var = this.f3;
        t75Var.setBounds(0, measuredHeight, measuredWidth, measuredHeight2);
        t75Var.b(p0c.u0(p0c.c5, this.o2));
        t75Var.draw(canvas);
    }
}
