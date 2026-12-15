// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class g29 extends mf0 implements sr5 {
    public final int H;
    public RadialProgress2 I;
    public ValueAnimator J;
    public float K;
    public long L;
    public boolean M;
    public final int N;
    public final Paint O;
    public b29 P;
    public final /* synthetic */ l29 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g29(l29 l29Var, Context context, int i, Paint paint) {
        super(context);
        this.Q = l29Var;
        this.H = bm.M(64.0f);
        this.L = -1L;
        this.N = i;
        this.O = paint;
        setLayerNum(l29Var.m1);
    }

    @Override // sr5
    public final void a(b29 b29Var) {
        this.P = b29Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        l29 l29Var = this.Q;
        if (l29Var.h1) {
            l29Var.invalidate();
        }
        b29 b29Var = this.P;
        if (b29Var != null) {
            b29Var.run();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // mf0, android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        l29 l29Var = this.Q;
        float[] fArr = l29Var.P0;
        ArrayList arrayList = l29Var.c1;
        RectF rectF = l29Var.O0;
        ym8 ym8Var = l29Var.i1;
        if (ym8Var == null || !ym8Var.n) {
            if (this.I != null) {
                int k = l29Var.E0.k(this.N);
                if (l29Var.j1) {
                    k--;
                }
                Drawable t = getImageReceiver().t();
                Object[] objArr = 0;
                long j = 0;
                if (k >= arrayList.size() || arrayList.get(k) == null ? t == null || (this.M && (!(t instanceof fn) || ((fn) t).d[4] <= 0)) : ((Float) arrayList.get(k)).floatValue() < 1.0f) {
                    if (this.L < 0) {
                        this.L = System.currentTimeMillis();
                    } else {
                        long currentTimeMillis = System.currentTimeMillis() - this.L;
                        long j2 = this.M ? 250L : 750L;
                        if (currentTimeMillis <= 250 + j2 && currentTimeMillis > j2) {
                            this.I.E = f73.f.getInterpolation((currentTimeMillis - j2) / 250.0f);
                        }
                    }
                    if (l29Var.h1) {
                        invalidate();
                    } else {
                        postInvalidateOnAnimation();
                    }
                    invalidate();
                } else if (this.J == null) {
                    RadialProgress2 radialProgress2 = this.I;
                    if ((radialProgress2.c ? radialProgress2.j : radialProgress2.i).w < 1.0f) {
                        radialProgress2.n(true, 1.0f);
                        j = 100;
                    }
                    this.K = this.I.E;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.J = ofFloat;
                    ofFloat.setStartDelay(j);
                    this.J.setDuration((long) (this.K * 250.0f));
                    this.J.setInterpolator(f73.f);
                    this.J.addUpdateListener(new f29(this, objArr == true ? 1 : 0));
                    this.J.addListener(new eo(this, k, (byte) 7));
                    this.J.start();
                }
                int i = l29Var.n1;
                Paint paint = this.O;
                if (i == 0 && l29Var.o1 == 0) {
                    canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
                    canvas2 = canvas;
                } else {
                    canvas2 = canvas;
                    if (i == l29Var.o1) {
                        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                        float f = l29Var.n1;
                        canvas2.drawRoundRect(rectF, f, f, paint);
                    } else {
                        l29Var.N0.reset();
                        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                        for (int i2 = 0; i2 < 4; i2++) {
                            fArr[i2] = l29Var.n1;
                            fArr[i2 + 4] = l29Var.o1;
                        }
                        l29Var.N0.addRoundRect(rectF, fArr, Path.Direction.CW);
                        canvas2.drawPath(l29Var.N0, paint);
                    }
                }
            } else {
                canvas2 = canvas;
            }
            super.onDraw(canvas);
            RadialProgress2 radialProgress22 = this.I;
            if (radialProgress22 == null || radialProgress22.E <= 0.0f) {
                return;
            }
            radialProgress22.draw(canvas2);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (this.I != null) {
            int currentActionBarHeight = a.getCurrentActionBarHeight() + (this.Q.A0.getOccupyStatusBar() ? bm.m : 0);
            int N = bm.N(80.0f);
            RadialProgress2 radialProgress2 = this.I;
            int i5 = this.H;
            int i6 = (i2 - currentActionBarHeight) - N;
            radialProgress2.o((i - i5) / 2, dt8.g(i6, i5, 2, currentActionBarHeight), (i + i5) / 2, ((i6 + i5) / 2) + currentActionBarHeight);
        }
    }

    @Override // android.view.View
    public final void invalidate(Rect rect) {
        super.invalidate(rect);
        b29 b29Var = this.P;
        if (b29Var != null) {
            b29Var.run();
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        b29 b29Var = this.P;
        if (b29Var != null) {
            b29Var.run();
        }
    }
}
