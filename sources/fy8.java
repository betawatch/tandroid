// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class fy8 extends gf0 implements rp5 {
    public static final in h0 = new in("crossfadeProgress", (byte) 11);
    public boolean H;
    public float I;
    public float J;
    public int K;
    public int L;
    public int M;
    public boolean N;
    public final Path O;
    public final RectF P;
    public final Paint Q;
    public boolean R;
    public float S;
    public float T;
    public ImageReceiver U;
    public final ImageReceiver V;
    public float W;
    public vr5 a0;
    public boolean b0;
    public float c0;
    public g09 d0;
    public boolean e0;
    public float f0;
    public xz8 g0;

    public fy8(Context context) {
        super(context);
        this.K = 0;
        this.L = 0;
        this.M = 0;
        this.O = new Path();
        this.P = new RectF();
        this.R = true;
        this.S = 1.0f;
        this.b0 = true;
        this.f0 = 1.0f;
        this.g0 = null;
        setLayerType(2, null);
        this.V = new ImageReceiver(this);
        Paint paint = new Paint(1);
        this.Q = paint;
        paint.setColor(-16777216);
    }

    @Override // rp5
    public final void a(xz8 xz8Var) {
        this.g0 = xz8Var;
    }

    public float getForegroundAlpha() {
        return this.W;
    }

    public q02 getPrevFragment() {
        return null;
    }

    public int getRoundRadiusForExpand() {
        return !this.N ? getRoundRadius()[0] : this.L;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        g09 g09Var = this.d0;
        if (g09Var != null) {
            g09Var.invalidate();
        }
        xz8 xz8Var = this.g0;
        if (xz8Var != null) {
            xz8Var.run();
        }
    }

    @Override // gf0, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.V.I();
    }

    @Override // gf0, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.V.K();
        vr5 vr5Var = this.a0;
        if (vr5Var != null) {
            vr5Var.a();
            this.a0 = null;
        }
    }

    @Override // gf0, android.view.View
    public final void onDraw(Canvas canvas) {
        yz8 yz8Var;
        boolean z;
        float f;
        int i;
        float f2;
        float f3;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        g09 g09Var = this.d0;
        boolean z2 = g09Var != null && g09Var.getVisibility() == 0 && this.N && this.I > 0.0f;
        if (z2) {
            yz8 blurDrawer = this.d0.getBlurDrawer();
            yz8Var = blurDrawer;
            z2 = blurDrawer != null;
        } else {
            yz8Var = null;
        }
        float z3 = xg4.z(1.0f, this.W, this.f0, (1.0f - this.c0) * (this.e0 ? (int) ul.O(3.5f) : 0.0f));
        jm jmVar = this.e;
        ImageReceiver imageReceiver = jmVar != null ? jmVar.k : this.a;
        int i2 = this.L;
        if (i2 > 0) {
            this.O.rewind();
            RectF rectF = ul.P;
            rectF.set(z3, z3, measuredWidth - z3, measuredHeight - z3);
            float f4 = i2;
            this.O.addRoundRect(rectF, f4, f4, Path.Direction.CW);
            canvas.clipPath(this.O);
        }
        canvas.save();
        float f5 = this.S;
        float f6 = measuredWidth;
        float f7 = measuredHeight;
        canvas.scale(f5, f5, f6 / 2.0f, f7 / 2.0f);
        if (z2) {
            measuredHeight = this.H ? Math.min(measuredHeight, measuredWidth) : (int) (f7 - ul.T1(0.0f, this.M / this.J, this.I));
        }
        ImageReceiver imageReceiver2 = this.U;
        if (imageReceiver2 != null) {
            float f8 = this.T;
            float f9 = (1.0f - f8) * 1.0f;
            if (f8 > 0.0f) {
                float f10 = imageReceiver2.L0;
                float f11 = imageReceiver2.M0;
                f = 0.0f;
                float f12 = imageReceiver2.N0;
                i = 0;
                float f13 = imageReceiver2.O0;
                float alpha = imageReceiver2.getAlpha();
                float f14 = z3 * 2.0f;
                z = z2;
                f3 = f9;
                this.U.i0(z3, z3, f6 - f14, measuredHeight - f14);
                this.U.setAlpha(f8);
                this.U.h(canvas, null);
                this.U.i0(f10, f11, f12, f13);
                this.U.setAlpha(alpha);
            } else {
                z = z2;
                f = 0.0f;
                f3 = f9;
                i = 0;
            }
            f2 = f3;
        } else {
            z = z2;
            f = 0.0f;
            i = 0;
            f2 = 1.0f;
        }
        if (imageReceiver != null && f2 > f && (this.W < 1.0f || !this.b0)) {
            float f15 = z3 * 2.0f;
            imageReceiver.i0(z3, z3, f6 - f15, measuredHeight - f15);
            float alpha2 = imageReceiver.getAlpha();
            imageReceiver.setAlpha(alpha2 * f2);
            if (this.R) {
                int i3 = imageReceiver.X0[i];
                if (z) {
                    imageReceiver.q0(i);
                }
                imageReceiver.h(canvas, null);
                if (z) {
                    imageReceiver.q0(i3);
                }
            }
            imageReceiver.setAlpha(alpha2);
        }
        if (this.W > f && this.b0 && f2 > f) {
            ImageReceiver imageReceiver3 = this.V;
            if (imageReceiver3.t() != null) {
                float f16 = z3 * 2.0f;
                imageReceiver3.i0(z3, z3, f6 - f16, measuredHeight - f16);
                imageReceiver3.setAlpha(this.W * f2);
                imageReceiver3.h(canvas, null);
            } else {
                RectF rectF2 = this.P;
                float f17 = f;
                rectF2.set(f17, f17, f6, measuredHeight);
                int i4 = (int) (this.W * f2 * 255.0f);
                Paint paint = this.Q;
                paint.setAlpha(i4);
                float f18 = imageReceiver3.X0[0];
                canvas.drawRoundRect(rectF2, f18, f18, paint);
            }
        }
        if (z) {
            float f19 = measuredHeight;
            canvas.translate(z3, z3 + f19);
            float f20 = z3 * 2.0f;
            yz8Var.d(canvas, this, f6 - f20, f19 - f20, true, (this.H || yz8Var.a || this.d0.getRealPosition() == 0) ? 1.0f - this.I : 1.0f, f2);
        }
        canvas.restore();
    }

    public void setAnimateFromImageReceiver(ImageReceiver imageReceiver) {
        this.U = imageReceiver;
    }

    public void setAvatarsViewPager(g09 g09Var) {
        this.d0 = g09Var;
    }

    public void setCrossfadeProgress(float f) {
        this.T = f;
        invalidate();
    }

    public void setForegroundAlpha(float f) {
        this.W = f;
        invalidate();
    }

    public void setForegroundImageDrawable(vr5 vr5Var) {
        if (vr5Var != null) {
            this.V.g0(vr5Var.d);
        }
        vr5 vr5Var2 = this.a0;
        if (vr5Var2 != null) {
            vr5Var2.a();
            this.a0 = null;
        }
        this.a0 = vr5Var;
    }

    public void setHasStories(boolean z) {
        if (this.e0 == z) {
            return;
        }
        this.e0 = z;
        invalidate();
    }

    public void setProgressToExpand(float f) {
        if (this.c0 == f) {
            return;
        }
        this.c0 = f;
        invalidate();
    }

    public void setProgressToStoriesInsets(float f) {
        if (f == this.f0) {
            return;
        }
        this.f0 = f;
        invalidate();
    }

    @Override // gf0
    public void setRoundRadius(int i) {
        super.setRoundRadius(i);
        this.V.q0(i);
    }

    public void setRoundRadiusCollapse(int i) {
        int i2 = this.K;
        this.K = i;
        if (i2 != i) {
            super.invalidate();
        }
    }

    public void setRoundRadiusForExpand(int i) {
        if (!this.N) {
            setRoundRadius(i);
        } else {
            this.L = i;
            setRoundRadius(i);
        }
    }

    public final void v(int i) {
        this.M = i;
        this.N = true;
    }

    public final void w(sr5 sr5Var, String str, Drawable drawable) {
        this.V.c0(sr5Var, str, drawable, 0L, null, null, 0);
        vr5 vr5Var = this.a0;
        if (vr5Var != null) {
            vr5Var.a();
            this.a0 = null;
        }
    }

    @Override // android.view.View
    public final void invalidate(Rect rect) {
        super.invalidate(rect);
        xz8 xz8Var = this.g0;
        if (xz8Var != null) {
            xz8Var.run();
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        xz8 xz8Var = this.g0;
        if (xz8Var != null) {
            xz8Var.run();
        }
    }
}
