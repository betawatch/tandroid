// default package

import android.content.Context;
import android.graphics.Canvas;
import android.os.SystemClock;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class am8 extends ra9 {
    public final f35 f3;
    public long g3;
    public final /* synthetic */ gm8 h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public am8(gm8 gm8Var, Context context) {
        super(context, null);
        this.h3 = gm8Var;
        this.f3 = new f35(8);
    }

    @Override // ra9
    public final boolean H0(float f) {
        return f >= ((float) (this.h3.y1 + hl.m));
    }

    @Override // ra9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        gm8 gm8Var = this.h3;
        if (gm8Var.F1) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long abs = Math.abs(this.g3 - elapsedRealtime);
            if (abs > 17) {
                abs = 16;
            }
            this.g3 = elapsedRealtime;
            gm8Var.D1 = uv6.d(abs, gm8Var.E1, 1800.0f, gm8Var.D1);
            while (true) {
                f = gm8Var.D1;
                float f2 = gm8Var.E1 * 2.0f;
                if (f < f2) {
                    break;
                } else {
                    gm8Var.D1 = f - f2;
                }
            }
            gm8Var.C1.setTranslate(f, 0.0f);
            gm8Var.B1.setLocalMatrix(gm8Var.C1);
            k1();
            invalidate();
        }
        super.dispatchDraw(canvas);
        int measuredHeight = getMeasuredHeight() - hl.n;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight2 = getMeasuredHeight();
        f35 f35Var = this.f3;
        f35Var.setBounds(0, measuredHeight, measuredWidth, measuredHeight2);
        f35Var.b(xrb.v0(xrb.i5, this.o2));
        f35Var.draw(canvas);
    }
}
