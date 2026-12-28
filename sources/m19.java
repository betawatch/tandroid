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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class m19 extends cg0 implements vr5 {
    public final int K;
    public RadialProgress2 L;
    public ValueAnimator M;
    public float N;
    public long O;
    public boolean P;
    public final int Q;
    public final Paint R;
    public i19 S;
    public final /* synthetic */ s19 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m19(s19 s19Var, Context context, int i, Paint paint) {
        super(context);
        this.T = s19Var;
        this.K = nm.M(64.0f);
        this.O = -1L;
        this.Q = i;
        this.R = paint;
        setLayerNum(s19Var.p1);
    }

    @Override // vr5
    public final void a(i19 i19Var) {
        this.S = i19Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        s19 s19Var = this.T;
        if (s19Var.k1) {
            s19Var.invalidate();
        }
        i19 i19Var = this.S;
        if (i19Var != null) {
            i19Var.run();
        }
    }

    @Override // cg0, android.view.View
    public final void onDraw(Canvas canvas) {
        s19 s19Var = this.T;
        float[] fArr = s19Var.S0;
        ArrayList arrayList = s19Var.f1;
        RectF rectF = s19Var.R0;
        om8 om8Var = s19Var.l1;
        if (om8Var == null || !om8Var.n) {
            if (this.L != null) {
                int k = s19Var.H0.k(this.Q);
                if (s19Var.m1) {
                    k--;
                }
                Drawable s = getImageReceiver().s();
                long j = 0;
                if (k >= arrayList.size() || arrayList.get(k) == null ? s == null || (this.P && (!(s instanceof rn) || ((rn) s).d[4] <= 0)) : ((Float) arrayList.get(k)).floatValue() < 1.0f) {
                    if (this.O < 0) {
                        this.O = System.currentTimeMillis();
                    } else {
                        long currentTimeMillis = System.currentTimeMillis() - this.O;
                        long j2 = this.P ? 250L : 750L;
                        if (currentTimeMillis <= 250 + j2 && currentTimeMillis > j2) {
                            this.L.E = h63.f.getInterpolation((currentTimeMillis - j2) / 250.0f);
                        }
                    }
                    if (s19Var.k1) {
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
                    this.M.setInterpolator(h63.f);
                    this.M.addUpdateListener(new py8(this, (byte) 3));
                    this.M.addListener(new qo(this, k, (byte) 7));
                    this.M.start();
                }
                int i = s19Var.q1;
                Paint paint = this.R;
                if (i == 0 && s19Var.r1 == 0) {
                    canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
                } else if (i == s19Var.r1) {
                    rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                    float f = s19Var.q1;
                    canvas.drawRoundRect(rectF, f, f, paint);
                } else {
                    s19Var.Q0.reset();
                    rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                    for (int i2 = 0; i2 < 4; i2++) {
                        fArr[i2] = s19Var.q1;
                        fArr[i2 + 4] = s19Var.r1;
                    }
                    s19Var.Q0.addRoundRect(rectF, fArr, Path.Direction.CW);
                    canvas.drawPath(s19Var.Q0, paint);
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
            int currentActionBarHeight = a.getCurrentActionBarHeight() + (this.T.D0.getOccupyStatusBar() ? nm.m : 0);
            int N = nm.N(80.0f);
            RadialProgress2 radialProgress2 = this.L;
            int i5 = this.K;
            int i6 = (i2 - currentActionBarHeight) - N;
            radialProgress2.o((i - i5) / 2, vs8.h(i6, i5, 2, currentActionBarHeight), (i + i5) / 2, ((i6 + i5) / 2) + currentActionBarHeight);
        }
    }

    @Override // android.view.View
    public final void invalidate(Rect rect) {
        super.invalidate(rect);
        i19 i19Var = this.S;
        if (i19Var != null) {
            i19Var.run();
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        i19 i19Var = this.S;
        if (i19Var != null) {
            i19Var.run();
        }
    }
}
