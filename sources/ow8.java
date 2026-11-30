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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ow8 extends de0 implements oqa {
    public final int H;
    public RadialProgress2 I;
    public ValueAnimator J;
    public float K;
    public long L;
    public boolean M;
    public final int N;
    public final Paint O;
    public Runnable P;
    public final /* synthetic */ tw8 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ow8(tw8 tw8Var, Context context, int i, Paint paint) {
        super(context);
        this.Q = tw8Var;
        this.H = hl.M(64.0f);
        this.L = -1L;
        this.N = i;
        this.O = paint;
        setLayerNum(tw8Var.m1);
    }

    @Override // oqa
    public final void d(Runnable runnable) {
        this.P = runnable;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        tw8 tw8Var = this.Q;
        if (tw8Var.h1) {
            tw8Var.invalidate();
        }
        Runnable runnable = this.P;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // de0, android.view.View
    public final void onDraw(Canvas canvas) {
        tw8 tw8Var = this.Q;
        float[] fArr = tw8Var.P0;
        ArrayList arrayList = tw8Var.c1;
        RectF rectF = tw8Var.O0;
        nh8 nh8Var = tw8Var.i1;
        if (nh8Var == null || !nh8Var.n) {
            if (this.I != null) {
                int k = tw8Var.E0.k(this.N);
                if (tw8Var.j1) {
                    k--;
                }
                Drawable t = getImageReceiver().t();
                long j = 0;
                if (k >= arrayList.size() || arrayList.get(k) == null ? t == null || (this.M && (!(t instanceof lm) || ((lm) t).d[4] <= 0)) : ((Float) arrayList.get(k)).floatValue() < 1.0f) {
                    if (this.L < 0) {
                        this.L = System.currentTimeMillis();
                    } else {
                        long currentTimeMillis = System.currentTimeMillis() - this.L;
                        long j2 = this.M ? 250L : 750L;
                        if (currentTimeMillis <= 250 + j2 && currentTimeMillis > j2) {
                            this.I.E = v43.f.getInterpolation((currentTimeMillis - j2) / 250.0f);
                        }
                    }
                    if (tw8Var.h1) {
                        invalidate();
                    } else {
                        postInvalidateOnAnimation();
                    }
                    invalidate();
                } else if (this.J == null) {
                    RadialProgress2 radialProgress2 = this.I;
                    if ((radialProgress2.c ? radialProgress2.j : radialProgress2.i).w < 1.0f) {
                        radialProgress2.o(true, 1.0f);
                        j = 100;
                    }
                    this.K = this.I.E;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.J = ofFloat;
                    ofFloat.setStartDelay(j);
                    this.J.setDuration((long) (this.K * 250.0f));
                    this.J.setInterpolator(v43.f);
                    this.J.addUpdateListener(new p18(this, (byte) 19));
                    this.J.addListener(new dn(this, k, (byte) 8));
                    this.J.start();
                }
                int i = tw8Var.n1;
                Paint paint = this.O;
                if (i == 0 && tw8Var.o1 == 0) {
                    canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
                } else if (i == tw8Var.o1) {
                    rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                    float f = tw8Var.n1;
                    canvas.drawRoundRect(rectF, f, f, paint);
                } else {
                    tw8Var.N0.reset();
                    rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                    for (int i2 = 0; i2 < 4; i2++) {
                        fArr[i2] = tw8Var.n1;
                        fArr[i2 + 4] = tw8Var.o1;
                    }
                    tw8Var.N0.addRoundRect(rectF, fArr, Path.Direction.CW);
                    canvas.drawPath(tw8Var.N0, paint);
                }
            }
            super.onDraw(canvas);
            RadialProgress2 radialProgress22 = this.I;
            if (radialProgress22 == null || radialProgress22.E <= 0.0f) {
                return;
            }
            radialProgress22.draw(canvas);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (this.I != null) {
            int currentActionBarHeight = a.getCurrentActionBarHeight() + (this.Q.A0.getOccupyStatusBar() ? hl.m : 0);
            int N = hl.N(80.0f);
            RadialProgress2 radialProgress2 = this.I;
            int i5 = this.H;
            int i6 = (i2 - currentActionBarHeight) - N;
            radialProgress2.p((i - i5) / 2, tn8.g(i6, i5, 2, currentActionBarHeight), (i + i5) / 2, ((i6 + i5) / 2) + currentActionBarHeight);
        }
    }

    @Override // android.view.View
    public final void invalidate(Rect rect) {
        super.invalidate(rect);
        Runnable runnable = this.P;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        Runnable runnable = this.P;
        if (runnable != null) {
            runnable.run();
        }
    }
}
