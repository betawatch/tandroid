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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ga9 extends vg0 implements kx5 {
    public final int K;
    public RadialProgress2 L;
    public ValueAnimator M;
    public float N;
    public long O;
    public boolean P;
    public final int Q;
    public final Paint R;
    public ca9 S;
    public final /* synthetic */ la9 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ga9(la9 la9Var, Context context, int i, Paint paint) {
        super(context);
        this.T = la9Var;
        this.K = an.M(64.0f);
        this.O = -1L;
        this.Q = i;
        this.R = paint;
        setLayerNum(la9Var.p1);
    }

    @Override // kx5
    public final void a(ca9 ca9Var) {
        this.S = ca9Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        la9 la9Var = this.T;
        if (la9Var.k1) {
            la9Var.invalidate();
        }
        ca9 ca9Var = this.S;
        if (ca9Var != null) {
            ca9Var.run();
        }
    }

    @Override // vg0, android.view.View
    public final void onDraw(Canvas canvas) {
        la9 la9Var = this.T;
        float[] fArr = la9Var.S0;
        ArrayList arrayList = la9Var.f1;
        RectF rectF = la9Var.R0;
        yu8 yu8Var = la9Var.l1;
        if (yu8Var == null || !yu8Var.n) {
            if (this.L != null) {
                int k = la9Var.H0.k(this.Q);
                if (la9Var.m1) {
                    k--;
                }
                Drawable s = getImageReceiver().s();
                long j = 0;
                if (k >= arrayList.size() || arrayList.get(k) == null ? s == null || (this.P && (!(s instanceof fo) || ((fo) s).d[4] <= 0)) : ((Float) arrayList.get(k)).floatValue() < 1.0f) {
                    if (this.O < 0) {
                        this.O = System.currentTimeMillis();
                    } else {
                        long currentTimeMillis = System.currentTimeMillis() - this.O;
                        long j2 = this.P ? 250L : 750L;
                        if (currentTimeMillis <= 250 + j2 && currentTimeMillis > j2) {
                            this.L.E = d93.f.getInterpolation((currentTimeMillis - j2) / 250.0f);
                        }
                    }
                    if (la9Var.k1) {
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
                    this.M.setInterpolator(d93.f);
                    this.M.addUpdateListener(new d79(this, (byte) 3));
                    this.M.addListener(new dp(this, k, (byte) 7));
                    this.M.start();
                }
                int i = la9Var.q1;
                Paint paint = this.R;
                if (i == 0 && la9Var.r1 == 0) {
                    canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
                } else if (i == la9Var.r1) {
                    rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                    float f = la9Var.q1;
                    canvas.drawRoundRect(rectF, f, f, paint);
                } else {
                    la9Var.Q0.reset();
                    rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                    for (int i2 = 0; i2 < 4; i2++) {
                        fArr[i2] = la9Var.q1;
                        fArr[i2 + 4] = la9Var.r1;
                    }
                    la9Var.Q0.addRoundRect(rectF, fArr, Path.Direction.CW);
                    canvas.drawPath(la9Var.Q0, paint);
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
            int currentActionBarHeight = a.getCurrentActionBarHeight() + (this.T.D0.getOccupyStatusBar() ? an.m : 0);
            int N = an.N(80.0f);
            RadialProgress2 radialProgress2 = this.L;
            int i5 = this.K;
            int i6 = (i2 - currentActionBarHeight) - N;
            radialProgress2.o((i - i5) / 2, g19.h(i6, i5, 2, currentActionBarHeight), (i + i5) / 2, ((i6 + i5) / 2) + currentActionBarHeight);
        }
    }

    @Override // android.view.View
    public final void invalidate(Rect rect) {
        super.invalidate(rect);
        ca9 ca9Var = this.S;
        if (ca9Var != null) {
            ca9Var.run();
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        ca9 ca9Var = this.S;
        if (ca9Var != null) {
            ca9Var.run();
        }
    }
}
