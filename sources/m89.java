// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class m89 extends vg0 implements kx5 {
    public static final po k0 = new po("crossfadeProgress", (byte) 11);
    public boolean K;
    public float L;
    public float M;
    public int N;
    public int O;
    public int P;
    public boolean Q;
    public final Path R;
    public final RectF S;
    public final Paint T;
    public boolean U;
    public float V;
    public float W;
    public ImageReceiver a0;
    public final ImageReceiver b0;
    public float c0;
    public qz5 d0;
    public boolean e0;
    public float f0;
    public la9 g0;
    public boolean h0;
    public float i0;
    public ca9 j0;

    public m89(Context context) {
        super(context);
        this.N = 0;
        this.O = 0;
        this.P = 0;
        this.R = new Path();
        this.S = new RectF();
        this.U = true;
        this.V = 1.0f;
        this.e0 = true;
        this.i0 = 1.0f;
        this.j0 = null;
        setLayerType(2, null);
        this.b0 = new ImageReceiver(this);
        Paint paint = new Paint(1);
        this.T = paint;
        paint.setColor(-16777216);
    }

    @Override // kx5
    public final void a(ca9 ca9Var) {
        this.j0 = ca9Var;
    }

    public float getForegroundAlpha() {
        return this.c0;
    }

    public j22 getPrevFragment() {
        return null;
    }

    public int getRoundRadiusForExpand() {
        return !this.Q ? getRoundRadius()[0] : this.O;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        la9 la9Var = this.g0;
        if (la9Var != null) {
            la9Var.invalidate();
        }
        ca9 ca9Var = this.j0;
        if (ca9Var != null) {
            ca9Var.run();
        }
    }

    @Override // vg0, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.b0.H();
    }

    @Override // vg0, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b0.J();
        qz5 qz5Var = this.d0;
        if (qz5Var != null) {
            qz5Var.a();
            this.d0 = null;
        }
    }

    @Override // vg0, android.view.View
    public final void onDraw(Canvas canvas) {
        da9 da9Var;
        boolean z;
        float f;
        float f2;
        int i;
        float f3;
        float f4;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        la9 la9Var = this.g0;
        boolean z2 = la9Var != null && la9Var.getVisibility() == 0 && this.Q && this.L > 0.0f;
        if (z2) {
            da9 blurDrawer = this.g0.getBlurDrawer();
            da9Var = blurDrawer;
            z2 = blurDrawer != null;
        } else {
            da9Var = null;
        }
        float h = kl4.h(1.0f, this.c0, this.i0, (1.0f - this.f0) * (this.h0 ? (int) an.O(3.5f) : 0.0f));
        pn pnVar = this.e;
        ImageReceiver imageReceiver = pnVar != null ? pnVar.k : this.a;
        int i2 = this.O;
        if (i2 > 0) {
            this.R.rewind();
            RectF rectF = an.P;
            rectF.set(h, h, measuredWidth - h, measuredHeight - h);
            float f5 = i2;
            this.R.addRoundRect(rectF, f5, f5, Path.Direction.CW);
            canvas.clipPath(this.R);
        }
        canvas.save();
        float f6 = this.V;
        float f7 = measuredWidth;
        float f8 = measuredHeight;
        canvas.scale(f6, f6, f7 / 2.0f, f8 / 2.0f);
        if (z2) {
            measuredHeight = this.K ? Math.min(measuredHeight, measuredWidth) : (int) (f8 - an.V1(0.0f, this.P / this.M, this.L));
        }
        ImageReceiver imageReceiver2 = this.a0;
        if (imageReceiver2 != null) {
            float f9 = this.W;
            float f10 = (1.0f - f9) * 1.0f;
            if (f9 > 0.0f) {
                float f11 = imageReceiver2.O0;
                float f12 = imageReceiver2.P0;
                f2 = 2.0f;
                float f13 = imageReceiver2.Q0;
                f = 0.0f;
                float f14 = imageReceiver2.R0;
                float alpha = imageReceiver2.getAlpha();
                i = 0;
                float f15 = h * 2.0f;
                z = z2;
                f4 = f10;
                this.a0.h0(h, h, f7 - f15, measuredHeight - f15);
                this.a0.setAlpha(f9);
                this.a0.g(canvas);
                this.a0.h0(f11, f12, f13, f14);
                this.a0.setAlpha(alpha);
            } else {
                z = z2;
                f = 0.0f;
                f4 = f10;
                f2 = 2.0f;
                i = 0;
            }
            f3 = f4;
        } else {
            z = z2;
            f = 0.0f;
            f2 = 2.0f;
            i = 0;
            f3 = 1.0f;
        }
        if (imageReceiver != null && f3 > f && (this.c0 < 1.0f || !this.e0)) {
            float f16 = h * f2;
            imageReceiver.h0(h, h, f7 - f16, measuredHeight - f16);
            float alpha2 = imageReceiver.getAlpha();
            imageReceiver.setAlpha(alpha2 * f3);
            if (this.U) {
                int i3 = imageReceiver.a1[i];
                if (z) {
                    imageReceiver.p0(i);
                }
                imageReceiver.g(canvas);
                if (z) {
                    imageReceiver.p0(i3);
                }
            }
            imageReceiver.setAlpha(alpha2);
        }
        if (this.c0 > f && this.e0 && f3 > f) {
            ImageReceiver imageReceiver3 = this.b0;
            if (imageReceiver3.s() != null) {
                float f17 = h * f2;
                imageReceiver3.h0(h, h, f7 - f17, measuredHeight - f17);
                imageReceiver3.setAlpha(this.c0 * f3);
                imageReceiver3.g(canvas);
            } else {
                RectF rectF2 = this.S;
                float f18 = f;
                rectF2.set(f18, f18, f7, measuredHeight);
                int i4 = (int) (this.c0 * f3 * 255.0f);
                Paint paint = this.T;
                paint.setAlpha(i4);
                float f19 = imageReceiver3.a1[0];
                canvas.drawRoundRect(rectF2, f19, f19, paint);
            }
        }
        if (z) {
            float f20 = measuredHeight;
            canvas.translate(h, h + f20);
            float f21 = h * f2;
            da9Var.d(canvas, this, f7 - f21, f20 - f21, true, (this.K || da9Var.a || this.g0.getRealPosition() == 0) ? 1.0f - this.L : 1.0f, f3);
        }
        canvas.restore();
    }

    public void setAnimateFromImageReceiver(ImageReceiver imageReceiver) {
        this.a0 = imageReceiver;
    }

    public void setAvatarsViewPager(la9 la9Var) {
        this.g0 = la9Var;
    }

    public void setCrossfadeProgress(float f) {
        this.W = f;
        invalidate();
    }

    public void setForegroundAlpha(float f) {
        this.c0 = f;
        invalidate();
    }

    public void setForegroundImageDrawable(qz5 qz5Var) {
        if (qz5Var != null) {
            this.b0.f0(qz5Var.d);
        }
        qz5 qz5Var2 = this.d0;
        if (qz5Var2 != null) {
            qz5Var2.a();
            this.d0 = null;
        }
        this.d0 = qz5Var;
    }

    public void setHasStories(boolean z) {
        if (this.h0 == z) {
            return;
        }
        this.h0 = z;
        invalidate();
    }

    public void setProgressToExpand(float f) {
        if (this.f0 == f) {
            return;
        }
        this.f0 = f;
        invalidate();
    }

    public void setProgressToStoriesInsets(float f) {
        if (f == this.i0) {
            return;
        }
        this.i0 = f;
        invalidate();
    }

    @Override // vg0
    public void setRoundRadius(int i) {
        super.setRoundRadius(i);
        this.b0.p0(i);
    }

    public void setRoundRadiusCollapse(int i) {
        int i2 = this.N;
        this.N = i;
        if (i2 != i) {
            super.invalidate();
        }
    }

    public void setRoundRadiusForExpand(int i) {
        if (!this.Q) {
            setRoundRadius(i);
        } else {
            this.O = i;
            setRoundRadius(i);
        }
    }

    public final void v(int i) {
        this.P = i;
        this.Q = true;
    }

    public final void w(oz5 oz5Var, String str, Drawable drawable) {
        this.b0.b0(oz5Var, str, drawable, 0L, null, null, 0);
        qz5 qz5Var = this.d0;
        if (qz5Var != null) {
            qz5Var.a();
            this.d0 = null;
        }
    }

    @Override // android.view.View
    public final void invalidate(Rect rect) {
        super.invalidate(rect);
        ca9 ca9Var = this.j0;
        if (ca9Var != null) {
            ca9Var.run();
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        ca9 ca9Var = this.j0;
        if (ca9Var != null) {
            ca9Var.run();
        }
    }
}
