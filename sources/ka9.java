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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ka9 extends yg0 implements tx5 {
    public final int K;
    public RadialProgress2 L;
    public ValueAnimator M;
    public float N;
    public long O;
    public boolean P;
    public final int Q;
    public final Paint R;
    public ga9 S;
    public final /* synthetic */ pa9 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ka9(pa9 pa9Var, Context context, int i, Paint paint) {
        super(context);
        this.T = pa9Var;
        this.K = cn.M(64.0f);
        this.O = -1L;
        this.Q = i;
        this.R = paint;
        setLayerNum(pa9Var.p1);
    }

    @Override // tx5
    public final void a(ga9 ga9Var) {
        this.S = ga9Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        pa9 pa9Var = this.T;
        if (pa9Var.k1) {
            pa9Var.invalidate();
        }
        ga9 ga9Var = this.S;
        if (ga9Var != null) {
            ga9Var.run();
        }
    }

    @Override // yg0, android.view.View
    public final void onDraw(Canvas canvas) {
        pa9 pa9Var = this.T;
        float[] fArr = pa9Var.S0;
        ArrayList arrayList = pa9Var.f1;
        RectF rectF = pa9Var.R0;
        cv8 cv8Var = pa9Var.l1;
        if (cv8Var == null || !cv8Var.n) {
            if (this.L != null) {
                int k = pa9Var.H0.k(this.Q);
                if (pa9Var.m1) {
                    k--;
                }
                Drawable s = getImageReceiver().s();
                long j = 0;
                if (k >= arrayList.size() || arrayList.get(k) == null ? s == null || (this.P && (!(s instanceof ho) || ((ho) s).d[4] <= 0)) : ((Float) arrayList.get(k)).floatValue() < 1.0f) {
                    if (this.O < 0) {
                        this.O = System.currentTimeMillis();
                    } else {
                        long currentTimeMillis = System.currentTimeMillis() - this.O;
                        long j2 = this.P ? 250L : 750L;
                        if (currentTimeMillis <= 250 + j2 && currentTimeMillis > j2) {
                            this.L.E = m93.f.getInterpolation((currentTimeMillis - j2) / 250.0f);
                        }
                    }
                    if (pa9Var.k1) {
                        invalidate();
                    } else {
                        postInvalidateOnAnimation();
                    }
                    invalidate();
                } else if (this.M == null) {
                    RadialProgress2 radialProgress2 = this.L;
                    if ((radialProgress2.c ? radialProgress2.j : radialProgress2.i).w < 1.0f) {
                        radialProgress2.n(true, 1.0f);
                        j = 100;
                    }
                    this.N = this.L.E;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.M = ofFloat;
                    ofFloat.setStartDelay(j);
                    this.M.setDuration((long) (this.N * 250.0f));
                    this.M.setInterpolator(m93.f);
                    this.M.addUpdateListener(new f99(this, (byte) 2));
                    this.M.addListener(new fp(this, k, (byte) 7));
                    this.M.start();
                }
                int i = pa9Var.q1;
                Paint paint = this.R;
                if (i == 0 && pa9Var.r1 == 0) {
                    canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
                } else if (i == pa9Var.r1) {
                    rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                    float f = pa9Var.q1;
                    canvas.drawRoundRect(rectF, f, f, paint);
                } else {
                    pa9Var.Q0.reset();
                    rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                    for (int i2 = 0; i2 < 4; i2++) {
                        fArr[i2] = pa9Var.q1;
                        fArr[i2 + 4] = pa9Var.r1;
                    }
                    pa9Var.Q0.addRoundRect(rectF, fArr, Path.Direction.CW);
                    canvas.drawPath(pa9Var.Q0, paint);
                }
            }
            super.onDraw(canvas);
            RadialProgress2 radialProgress22 = this.L;
            if (radialProgress22 == null || radialProgress22.E <= 0.0f) {
                return;
            }
            radialProgress22.draw(canvas);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (this.L != null) {
            int currentActionBarHeight = a.getCurrentActionBarHeight() + (this.T.D0.getOccupyStatusBar() ? cn.m : 0);
            int N = cn.N(80.0f);
            RadialProgress2 radialProgress2 = this.L;
            int i5 = this.K;
            int i6 = (i2 - currentActionBarHeight) - N;
            radialProgress2.o((i - i5) / 2, j19.h(i6, i5, 2, currentActionBarHeight), (i + i5) / 2, ((i6 + i5) / 2) + currentActionBarHeight);
        }
    }

    @Override // android.view.View
    public final void invalidate(Rect rect) {
        super.invalidate(rect);
        ga9 ga9Var = this.S;
        if (ga9Var != null) {
            ga9Var.run();
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        ga9 ga9Var = this.S;
        if (ga9Var != null) {
            ga9Var.run();
        }
    }
}
