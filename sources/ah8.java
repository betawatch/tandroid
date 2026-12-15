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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ah8 extends FrameLayout {
    public final yxb E;
    public final xg8 F;
    public final xg8 G;
    public zg8 a;
    public final w63 b;
    public final o63 c;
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

    public ah8(ContextThemeWrapper contextThemeWrapper, yxb yxbVar) {
        super(contextThemeWrapper);
        this.h = true;
        this.r = 1.0f;
        this.x = 0.0f;
        this.y = new Paint(1);
        this.F = new xg8(this, (byte) 0);
        this.G = new xg8(this, (byte) 1);
        this.E = yxbVar;
        this.d = contextThemeWrapper instanceof BubbleActivity;
        w63 w63Var = new w63(contextThemeWrapper);
        this.b = w63Var;
        w63Var.setListener(new wl4((Object) this, (byte) 26));
        w63Var.setBottomPadding(bm.M(64.0f));
        addView(w63Var);
        this.e = new ImageReceiver(this);
        o63 o63Var = new o63(contextThemeWrapper);
        this.c = o63Var;
        o63Var.setListener(new e63(this, (byte) 2));
        addView(o63Var, h3f.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void a() {
        w63 w63Var = this.b;
        w63Var.b.setVisibility(4);
        CropAreaView cropAreaView = w63Var.a;
        cropAreaView.setDimVisibility(false);
        cropAreaView.f(false, false);
        cropAreaView.invalidate();
    }

    public final void b(Bitmap bitmap, int i, boolean z, boolean z2, p63 p63Var, toc tocVar, ku6 ku6Var) {
        ku6 ku6Var2;
        requestLayout();
        this.f = false;
        this.e.g0(null);
        w63 w63Var = this.b;
        ImageView imageView = w63Var.b;
        w63Var.y = z;
        w63Var.d = tocVar;
        w63Var.e = p63Var;
        w63Var.L = i;
        w63Var.x = bitmap;
        CropAreaView cropAreaView = w63Var.a;
        cropAreaView.setIsVideo(tocVar != null);
        if (bitmap == null && tocVar == null) {
            w63Var.M = null;
            imageView.setImageDrawable(null);
            ku6Var2 = ku6Var;
        } else {
            int currentWidth = w63Var.getCurrentWidth();
            int currentHeight = w63Var.getCurrentHeight();
            u63 u63Var = w63Var.M;
            if (u63Var == null || !z2) {
                w63Var.M = new u63(w63Var, currentWidth, currentHeight);
                ku6Var2 = ku6Var;
                cropAreaView.getViewTreeObserver().addOnPreDrawListener(new s63(w63Var, ku6Var2, currentHeight, currentWidth, (byte) 1));
            } else {
                float f = currentWidth;
                u63Var.e *= u63Var.a / f;
                u63Var.a = f;
                u63Var.b = currentHeight;
                u63Var.h();
                Matrix matrix = u63Var.k;
                w63 w63Var2 = u63Var.l;
                matrix.getValues(w63Var2.I);
                matrix.reset();
                float f2 = u63Var.e;
                matrix.postScale(f2, f2);
                float[] fArr = w63Var2.I;
                matrix.postTranslate(fArr[2], fArr[5]);
                w63Var2.r(false);
                ku6Var2 = ku6Var;
            }
            imageView.setImageBitmap(tocVar == null ? w63Var.x : null);
        }
        o63 o63Var = this.c;
        o63Var.setFreeform(z);
        o63Var.b(0.0f);
        o63Var.setMirrored(false);
        o63Var.setRotated(false);
        if (ku6Var2 != null) {
            o63Var.b(ku6Var2.d);
            o63Var.setRotated(ku6Var2.k != 0);
            o63Var.setMirrored(ku6Var2.l);
        } else {
            o63Var.setRotated(false);
            o63Var.setMirrored(false);
        }
        o63Var.setVisibility(z ? 0 : 4);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        w63 w63Var;
        boolean drawChild = super.drawChild(canvas, view, j);
        if (this.f && view == (w63Var = this.b)) {
            RectF actualRect = w63Var.getActualRect();
            int M = bm.M(32.0f);
            kj8 kj8Var = (kj8) this.a;
            kj8Var.getClass();
            int M2 = bm.M(2.0f) + (((int) (((r1.Z7.getMeasuredWidth() - bm.M(32.0f)) * kj8Var.a.D8) + bm.M(16.0f))) - (M / 2));
            int measuredHeight = getMeasuredHeight() - bm.M(156.0f);
            float f = actualRect.left;
            float f2 = this.r;
            float f3 = ((M2 - f) * f2) + f;
            float f4 = actualRect.top;
            float z = io4.z(measuredHeight, f4, f2, f4);
            float width = ((M - actualRect.width()) * this.r) + actualRect.width();
            ImageReceiver imageReceiver = this.e;
            imageReceiver.q0((int) (width / 2.0f));
            imageReceiver.i0(f3, z, width, width);
            imageReceiver.setAlpha(this.n);
            imageReceiver.h(canvas, null);
            float f5 = this.x;
            Paint paint = this.y;
            if (f5 > 0.0f) {
                paint.setColor(-1);
                paint.setAlpha((int) (this.x * 255.0f));
                canvas.drawCircle(actualRect.centerX(), actualRect.centerY(), actualRect.width() / 2.0f, paint);
            }
            paint.setColor(cyb.u0(cyb.ig, this.E));
            paint.setAlpha(Math.min(rv7.d4, (int) (this.r * 255.0f * this.n)));
            canvas.drawCircle(M2 + r1, bm.M(8.0f) + measuredHeight + M, bm.M(3.0f), paint);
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
        return this.b.getCropLeft() - bm.M(14.0f);
    }

    public float getRectY() {
        return (this.b.getCropTop() - bm.M(14.0f)) - (!this.d ? bm.m : 0);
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
                    ((kj8) this.a).c();
                }
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        u63 u63Var;
        super.onLayout(z, i, i2, i3, i4);
        w63 w63Var = this.b;
        CropAreaView cropAreaView = w63Var.a;
        float cropWidth = cropAreaView.getCropWidth();
        if (cropWidth == 0.0f || (u63Var = w63Var.M) == null) {
            return;
        }
        cropAreaView.a(w63Var.h, u63Var.a / u63Var.b);
        cropAreaView.setActualRect(cropAreaView.getAspectRatio());
        cropAreaView.d(w63Var.f);
        w63Var.M.f(cropAreaView.getCropWidth() / cropWidth, 0.0f, 0.0f);
        w63Var.r(false);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.h && this.f) {
            if (this.e.H(motionEvent.getX(), motionEvent.getY())) {
                if (motionEvent.getAction() == 1) {
                    ((kj8) this.a).c();
                }
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setAspectRatio(float f) {
        this.b.setAspectRatio(f);
    }

    public void setDelegate(zg8 zg8Var) {
        this.a = zg8Var;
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
        this.w.addListener(new yg8(this, (byte) 1));
        this.w.start();
    }
}
