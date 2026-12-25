// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class r79 extends yg0 implements px5 {
    public static final ro k0 = new ro("crossfadeProgress", (byte) 11);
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
    public vz5 d0;
    public boolean e0;
    public float f0;
    public q99 g0;
    public boolean h0;
    public float i0;
    public h99 j0;

    public r79(Context context) {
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

    @Override // px5
    public final void a(h99 h99Var) {
        this.j0 = h99Var;
    }

    public float getForegroundAlpha() {
        return this.c0;
    }

    public o22 getPrevFragment() {
        return null;
    }

    public int getRoundRadiusForExpand() {
        return !this.Q ? getRoundRadius()[0] : this.O;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        q99 q99Var = this.g0;
        if (q99Var != null) {
            q99Var.invalidate();
        }
        h99 h99Var = this.j0;
        if (h99Var != null) {
            h99Var.run();
        }
    }

    @Override // yg0, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.b0.H();
    }

    @Override // yg0, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b0.J();
        vz5 vz5Var = this.d0;
        if (vz5Var != null) {
            vz5Var.a();
            this.d0 = null;
        }
    }

    @Override // yg0, android.view.View
    public final void onDraw(Canvas canvas) {
        i99 i99Var;
        boolean z;
        float f;
        float f2;
        int i;
        float f3;
        float f4;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        q99 q99Var = this.g0;
        boolean z2 = q99Var != null && q99Var.getVisibility() == 0 && this.Q && this.L > 0.0f;
        if (z2) {
            i99 blurDrawer = this.g0.getBlurDrawer();
            i99Var = blurDrawer;
            z2 = blurDrawer != null;
        } else {
            i99Var = null;
        }
        float h = pl4.h(1.0f, this.c0, this.i0, (1.0f - this.f0) * (this.h0 ? (int) cn.O(3.5f) : 0.0f));
        rn rnVar = this.e;
        ImageReceiver imageReceiver = rnVar != null ? rnVar.k : this.a;
        int i2 = this.O;
        if (i2 > 0) {
            this.R.rewind();
            RectF rectF = cn.P;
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
            measuredHeight = this.K ? Math.min(measuredHeight, measuredWidth) : (int) (f8 - cn.V1(0.0f, this.P / this.M, this.L));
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
            i99Var.d(canvas, this, f7 - f21, f20 - f21, true, (this.K || i99Var.a || this.g0.getRealPosition() == 0) ? 1.0f - this.L : 1.0f, f3);
        }
        canvas.restore();
    }

    public void setAnimateFromImageReceiver(ImageReceiver imageReceiver) {
        this.a0 = imageReceiver;
    }

    public void setAvatarsViewPager(q99 q99Var) {
        this.g0 = q99Var;
    }

    public void setCrossfadeProgress(float f) {
        this.W = f;
        invalidate();
    }

    public void setForegroundAlpha(float f) {
        this.c0 = f;
        invalidate();
    }

    public void setForegroundImageDrawable(vz5 vz5Var) {
        if (vz5Var != null) {
            this.b0.f0(vz5Var.d);
        }
        vz5 vz5Var2 = this.d0;
        if (vz5Var2 != null) {
            vz5Var2.a();
            this.d0 = null;
        }
        this.d0 = vz5Var;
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

    @Override // yg0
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

    public final void w(tz5 tz5Var, String str, Drawable drawable) {
        this.b0.b0(tz5Var, str, drawable, 0L, null, null, 0);
        vz5 vz5Var = this.d0;
        if (vz5Var != null) {
            vz5Var.a();
            this.d0 = null;
        }
    }

    @Override // android.view.View
    public final void invalidate(Rect rect) {
        super.invalidate(rect);
        h99 h99Var = this.j0;
        if (h99Var != null) {
            h99Var.run();
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        h99 h99Var = this.j0;
        if (h99Var != null) {
            h99Var.run();
        }
    }
}
