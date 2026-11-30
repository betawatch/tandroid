// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.BubbleActivity;
import org.telegram.ui.Components.Crop.CropAreaView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class pb8 extends FrameLayout {
    public final trb E;
    public final mb8 F;
    public final mb8 G;
    public ob8 a;
    public final m43 b;
    public final e43 c;
    public final boolean d;
    public final ImageReceiver e;
    public boolean f;
    public boolean h;
    public float n;
    public float r;
    public AnimatorSet s;
    public AnimatorSet w;
    public float x;
    public final Paint y;

    public pb8(ContextThemeWrapper contextThemeWrapper, trb trbVar) {
        super(contextThemeWrapper);
        this.h = true;
        this.r = 1.0f;
        this.x = 0.0f;
        this.y = new Paint(1);
        this.F = new mb8(this, (byte) 0);
        this.G = new mb8(this, (byte) 1);
        this.E = trbVar;
        this.d = contextThemeWrapper instanceof BubbleActivity;
        m43 m43Var = new m43(contextThemeWrapper);
        this.b = m43Var;
        m43Var.setListener(new zh4((Object) this, (byte) 23));
        m43Var.setBottomPadding(hl.M(64.0f));
        addView(m43Var);
        this.e = new ImageReceiver(this);
        e43 e43Var = new e43(contextThemeWrapper);
        this.c = e43Var;
        e43Var.setListener(new u33(this, (byte) 2));
        addView(e43Var, rwe.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void a() {
        m43 m43Var = this.b;
        m43Var.b.setVisibility(4);
        CropAreaView cropAreaView = m43Var.a;
        cropAreaView.setDimVisibility(false);
        cropAreaView.f(false, false);
        cropAreaView.invalidate();
    }

    public final void b(Bitmap bitmap, int i, boolean z, boolean z2, f43 f43Var, jic jicVar, mq6 mq6Var) {
        mq6 mq6Var2;
        requestLayout();
        this.f = false;
        this.e.g0(null);
        m43 m43Var = this.b;
        ImageView imageView = m43Var.b;
        m43Var.y = z;
        m43Var.d = jicVar;
        m43Var.e = f43Var;
        m43Var.L = i;
        m43Var.x = bitmap;
        CropAreaView cropAreaView = m43Var.a;
        cropAreaView.setIsVideo(jicVar != null);
        if (bitmap == null && jicVar == null) {
            m43Var.M = null;
            imageView.setImageDrawable(null);
            mq6Var2 = mq6Var;
        } else {
            int currentWidth = m43Var.getCurrentWidth();
            int currentHeight = m43Var.getCurrentHeight();
            k43 k43Var = m43Var.M;
            if (k43Var == null || !z2) {
                m43Var.M = new k43(m43Var, currentWidth, currentHeight);
                mq6Var2 = mq6Var;
                cropAreaView.getViewTreeObserver().addOnPreDrawListener(new i43(m43Var, mq6Var2, currentHeight, currentWidth, (byte) 1));
            } else {
                float f = currentWidth;
                k43Var.e *= k43Var.a / f;
                k43Var.a = f;
                k43Var.b = currentHeight;
                k43Var.h();
                Matrix matrix = k43Var.k;
                m43 m43Var2 = k43Var.l;
                matrix.getValues(m43Var2.I);
                matrix.reset();
                float f2 = k43Var.e;
                matrix.postScale(f2, f2);
                float[] fArr = m43Var2.I;
                matrix.postTranslate(fArr[2], fArr[5]);
                m43Var2.r(false);
                mq6Var2 = mq6Var;
            }
            imageView.setImageBitmap(jicVar == null ? m43Var.x : null);
        }
        e43 e43Var = this.c;
        e43Var.setFreeform(z);
        e43Var.b(0.0f);
        e43Var.setMirrored(false);
        e43Var.setRotated(false);
        if (mq6Var2 != null) {
            e43Var.b(mq6Var2.d);
            e43Var.setRotated(mq6Var2.k != 0);
            e43Var.setMirrored(mq6Var2.l);
        } else {
            e43Var.setRotated(false);
            e43Var.setMirrored(false);
        }
        e43Var.setVisibility(z ? 0 : 4);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        m43 m43Var;
        boolean drawChild = super.drawChild(canvas, view, j);
        if (this.f && view == (m43Var = this.b)) {
            RectF actualRect = m43Var.getActualRect();
            int M = hl.M(32.0f);
            be8 be8Var = (be8) this.a;
            be8Var.getClass();
            int M2 = hl.M(2.0f) + (((int) (((r1.Y7.getMeasuredWidth() - hl.M(32.0f)) * be8Var.a.C8) + hl.M(16.0f))) - (M / 2));
            int measuredHeight = getMeasuredHeight() - hl.M(156.0f);
            float f = actualRect.left;
            float f2 = this.r;
            float f3 = ((M2 - f) * f2) + f;
            float f4 = actualRect.top;
            float A = se4.A(measuredHeight, f4, f2, f4);
            float width = ((M - actualRect.width()) * this.r) + actualRect.width();
            ImageReceiver imageReceiver = this.e;
            imageReceiver.q0((int) (width / 2.0f));
            imageReceiver.i0(f3, A, width, width);
            imageReceiver.setAlpha(this.n);
            imageReceiver.h(canvas, null);
            float f5 = this.x;
            Paint paint = this.y;
            if (f5 > 0.0f) {
                paint.setColor(-1);
                paint.setAlpha((int) (this.x * 255.0f));
                canvas.drawCircle(actualRect.centerX(), actualRect.centerY(), actualRect.width() / 2.0f, paint);
            }
            paint.setColor(xrb.v0(xrb.qg, this.E));
            paint.setAlpha(Math.min(lq7.d4, (int) (this.r * 255.0f * this.n)));
            canvas.drawCircle(M2 + r1, hl.M(8.0f) + measuredHeight + M, hl.M(3.0f), paint);
        }
        return drawChild;
    }

    public float getRectSizeX() {
        return this.b.getCropWidth();
    }

    public float getRectSizeY() {
        return this.b.getCropHeight();
    }

    public float getRectX() {
        return this.b.getCropLeft() - hl.M(14.0f);
    }

    public float getRectY() {
        return (this.b.getCropTop() - hl.M(14.0f)) - (!this.d ? hl.m : 0);
    }

    public Bitmap getVideoThumb() {
        if (this.f && this.h) {
            return this.e.n();
        }
        return null;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.b.invalidate();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.h && this.f) {
            if (this.e.H(motionEvent.getX(), motionEvent.getY())) {
                if (motionEvent.getAction() == 1) {
                    ((be8) this.a).c();
                }
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        k43 k43Var;
        super.onLayout(z, i, i2, i3, i4);
        m43 m43Var = this.b;
        CropAreaView cropAreaView = m43Var.a;
        float cropWidth = cropAreaView.getCropWidth();
        if (cropWidth == 0.0f || (k43Var = m43Var.M) == null) {
            return;
        }
        cropAreaView.a(m43Var.h, k43Var.a / k43Var.b);
        cropAreaView.setActualRect(cropAreaView.getAspectRatio());
        cropAreaView.d(m43Var.f);
        m43Var.M.f(cropAreaView.getCropWidth() / cropWidth, 0.0f, 0.0f);
        m43Var.r(false);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.h && this.f) {
            if (this.e.H(motionEvent.getX(), motionEvent.getY())) {
                if (motionEvent.getAction() == 1) {
                    ((be8) this.a).c();
                }
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setAspectRatio(float f) {
        this.b.setAspectRatio(f);
    }

    public void setDelegate(ob8 ob8Var) {
        this.a = ob8Var;
    }

    public void setFreeform(boolean z) {
        this.b.setFreeform(z);
    }

    public void setSubtitle(String str) {
        this.b.setSubtitle(str);
    }

    public void setVideoThumbFlashAlpha(float f) {
        this.x = f;
        invalidate();
    }

    public void setVideoThumbVisible(boolean z) {
        if (this.h == z) {
            return;
        }
        this.h = z;
        AnimatorSet animatorSet = this.w;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.w = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this, this.G, z ? 1.0f : 0.0f));
        this.w.setDuration(180L);
        this.w.addListener(new nb8(this, (byte) 1));
        this.w.start();
    }
}
