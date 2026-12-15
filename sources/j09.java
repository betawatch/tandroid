// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public class j09 extends mf0 implements sr5 {
    public static final pn h0 = new pn("crossfadeProgress", (byte) 11);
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
    public wt5 a0;
    public boolean b0;
    public float c0;
    public l29 d0;
    public boolean e0;
    public float f0;
    public b29 g0;

    public j09(Context context) {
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

    @Override // sr5
    public final void a(b29 b29Var) {
        this.g0 = b29Var;
    }

    public float getForegroundAlpha() {
        return this.W;
    }

    public r02 getPrevFragment() {
        return null;
    }

    public int getRoundRadiusForExpand() {
        return !this.N ? getRoundRadius()[0] : this.L;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        l29 l29Var = this.d0;
        if (l29Var != null) {
            l29Var.invalidate();
        }
        b29 b29Var = this.g0;
        if (b29Var != null) {
            b29Var.run();
        }
    }

    @Override // mf0, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.V.I();
    }

    @Override // mf0, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.V.K();
        wt5 wt5Var = this.a0;
        if (wt5Var != null) {
            wt5Var.a();
            this.a0 = null;
        }
    }

    @Override // mf0, android.view.View
    public final void onDraw(Canvas canvas) {
        c29 c29Var;
        boolean z;
        float f;
        int i;
        float f2;
        float f3;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        l29 l29Var = this.d0;
        boolean z2 = l29Var != null && l29Var.getVisibility() == 0 && this.N && this.I > 0.0f;
        if (z2) {
            c29 blurDrawer = this.d0.getBlurDrawer();
            c29Var = blurDrawer;
            z2 = blurDrawer != null;
        } else {
            c29Var = null;
        }
        float y = jo4.y(1.0f, this.W, this.f0, (1.0f - this.c0) * (this.e0 ? (int) bm.O(3.5f) : 0.0f));
        qm qmVar = this.e;
        ImageReceiver imageReceiver = qmVar != null ? qmVar.k : this.a;
        int i2 = this.L;
        if (i2 > 0) {
            this.O.rewind();
            RectF rectF = bm.P;
            rectF.set(y, y, measuredWidth - y, measuredHeight - y);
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
            measuredHeight = this.H ? Math.min(measuredHeight, measuredWidth) : (int) (f7 - bm.U1(0.0f, this.M / this.J, this.I));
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
                float f14 = y * 2.0f;
                z = z2;
                f3 = f9;
                this.U.i0(y, y, f6 - f14, measuredHeight - f14);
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
            float f15 = y * 2.0f;
            imageReceiver.i0(y, y, f6 - f15, measuredHeight - f15);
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
                float f16 = y * 2.0f;
                imageReceiver3.i0(y, y, f6 - f16, measuredHeight - f16);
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
            canvas.translate(y, y + f19);
            float f20 = y * 2.0f;
            c29Var.d(canvas, this, f6 - f20, f19 - f20, true, (this.H || c29Var.a || this.d0.getRealPosition() == 0) ? 1.0f - this.I : 1.0f, f2);
        }
        canvas.restore();
    }

    public void setAnimateFromImageReceiver(ImageReceiver imageReceiver) {
        this.U = imageReceiver;
    }

    public void setAvatarsViewPager(l29 l29Var) {
        this.d0 = l29Var;
    }

    public void setCrossfadeProgress(float f) {
        this.T = f;
        invalidate();
    }

    public void setForegroundAlpha(float f) {
        this.W = f;
        invalidate();
    }

    public void setForegroundImageDrawable(wt5 wt5Var) {
        if (wt5Var != null) {
            this.V.g0(wt5Var.d);
        }
        wt5 wt5Var2 = this.a0;
        if (wt5Var2 != null) {
            wt5Var2.a();
            this.a0 = null;
        }
        this.a0 = wt5Var;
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

    @Override // mf0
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

    public final void w(tt5 tt5Var, String str, Drawable drawable) {
        this.V.c0(tt5Var, str, drawable, 0L, null, null, 0);
        wt5 wt5Var = this.a0;
        if (wt5Var != null) {
            wt5Var.a();
            this.a0 = null;
        }
    }

    @Override // android.view.View
    public final void invalidate(Rect rect) {
        super.invalidate(rect);
        b29 b29Var = this.g0;
        if (b29Var != null) {
            b29Var.run();
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        b29 b29Var = this.g0;
        if (b29Var != null) {
            b29Var.run();
        }
    }
}
