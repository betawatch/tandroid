// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class k19 extends cg0 implements xr5 {
    public static final bo k0 = new bo("crossfadeProgress", (byte) 11);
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
    public cu5 d0;
    public boolean e0;
    public float f0;
    public j39 g0;
    public boolean h0;
    public float i0;
    public z29 j0;

    public k19(Context context) {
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

    @Override // xr5
    public final void a(z29 z29Var) {
        this.j0 = z29Var;
    }

    public float getForegroundAlpha() {
        return this.c0;
    }

    public p02 getPrevFragment() {
        return null;
    }

    public int getRoundRadiusForExpand() {
        return !this.Q ? getRoundRadius()[0] : this.O;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        j39 j39Var = this.g0;
        if (j39Var != null) {
            j39Var.invalidate();
        }
        z29 z29Var = this.j0;
        if (z29Var != null) {
            z29Var.run();
        }
    }

    @Override // cg0, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.b0.H();
    }

    @Override // cg0, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b0.J();
        cu5 cu5Var = this.d0;
        if (cu5Var != null) {
            cu5Var.a();
            this.d0 = null;
        }
    }

    @Override // cg0, android.view.View
    public final void onDraw(Canvas canvas) {
        a39 a39Var;
        boolean z;
        float f;
        float f2;
        int i;
        float f3;
        float f4;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        j39 j39Var = this.g0;
        boolean z2 = j39Var != null && j39Var.getVisibility() == 0 && this.Q && this.L > 0.0f;
        if (z2) {
            a39 blurDrawer = this.g0.getBlurDrawer();
            a39Var = blurDrawer;
            z2 = blurDrawer != null;
        } else {
            a39Var = null;
        }
        float h = sh4.h(1.0f, this.c0, this.i0, (1.0f - this.f0) * (this.h0 ? (int) nm.O(3.5f) : 0.0f));
        cn cnVar = this.e;
        ImageReceiver imageReceiver = cnVar != null ? cnVar.k : this.a;
        int i2 = this.O;
        if (i2 > 0) {
            this.R.rewind();
            RectF rectF = nm.P;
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
            measuredHeight = this.K ? Math.min(measuredHeight, measuredWidth) : (int) (f8 - nm.V1(0.0f, this.P / this.M, this.L));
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
                this.a0.g0(h, h, f7 - f15, measuredHeight - f15);
                this.a0.setAlpha(f9);
                this.a0.g(canvas);
                this.a0.g0(f11, f12, f13, f14);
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
            imageReceiver.g0(h, h, f7 - f16, measuredHeight - f16);
            float alpha2 = imageReceiver.getAlpha();
            imageReceiver.setAlpha(alpha2 * f3);
            if (this.U) {
                int i3 = imageReceiver.a1[i];
                if (z) {
                    imageReceiver.o0(i);
                }
                imageReceiver.g(canvas);
                if (z) {
                    imageReceiver.o0(i3);
                }
            }
            imageReceiver.setAlpha(alpha2);
        }
        if (this.c0 > f && this.e0 && f3 > f) {
            ImageReceiver imageReceiver3 = this.b0;
            if (imageReceiver3.s() != null) {
                float f17 = h * f2;
                imageReceiver3.g0(h, h, f7 - f17, measuredHeight - f17);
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
            a39Var.d(canvas, this, f7 - f21, f20 - f21, true, (this.K || a39Var.a || this.g0.getRealPosition() == 0) ? 1.0f - this.L : 1.0f, f3);
        }
        canvas.restore();
    }

    public void setAnimateFromImageReceiver(ImageReceiver imageReceiver) {
        this.a0 = imageReceiver;
    }

    public void setAvatarsViewPager(j39 j39Var) {
        this.g0 = j39Var;
    }

    public void setCrossfadeProgress(float f) {
        this.W = f;
        invalidate();
    }

    public void setForegroundAlpha(float f) {
        this.c0 = f;
        invalidate();
    }

    public void setForegroundImageDrawable(cu5 cu5Var) {
        if (cu5Var != null) {
            this.b0.e0(cu5Var.d);
        }
        cu5 cu5Var2 = this.d0;
        if (cu5Var2 != null) {
            cu5Var2.a();
            this.d0 = null;
        }
        this.d0 = cu5Var;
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

    @Override // cg0
    public void setRoundRadius(int i) {
        super.setRoundRadius(i);
        this.b0.o0(i);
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

    public final void w(au5 au5Var, String str, Drawable drawable) {
        this.b0.a0(au5Var, str, drawable, 0L, null, null, 0);
        cu5 cu5Var = this.d0;
        if (cu5Var != null) {
            cu5Var.a();
            this.d0 = null;
        }
    }

    @Override // android.view.View
    public final void invalidate(Rect rect) {
        super.invalidate(rect);
        z29 z29Var = this.j0;
        if (z29Var != null) {
            z29Var.run();
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        z29 z29Var = this.j0;
        if (z29Var != null) {
            z29Var.run();
        }
    }
}
