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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class kd8 extends FrameLayout {
    public final stb E;
    public final hd8 F;
    public final hd8 G;
    public jd8 a;
    public final a63 b;
    public final s53 c;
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

    public kd8(ContextThemeWrapper contextThemeWrapper, stb stbVar) {
        super(contextThemeWrapper);
        this.h = true;
        this.r = 1.0f;
        this.x = 0.0f;
        this.y = new Paint(1);
        this.F = new hd8(this, (byte) 0);
        this.G = new hd8(this, (byte) 1);
        this.E = stbVar;
        this.d = contextThemeWrapper instanceof BubbleActivity;
        a63 a63Var = new a63(contextThemeWrapper);
        this.b = a63Var;
        a63Var.setListener(new nz3((Object) this, (byte) 26));
        a63Var.setBottomPadding(ol.M(64.0f));
        addView(a63Var);
        this.e = new ImageReceiver(this);
        s53 s53Var = new s53(contextThemeWrapper);
        this.c = s53Var;
        s53Var.setListener(new i53(this, (byte) 2));
        addView(s53Var, tye.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void a() {
        a63 a63Var = this.b;
        a63Var.b.setVisibility(4);
        CropAreaView cropAreaView = a63Var.a;
        cropAreaView.setDimVisibility(false);
        cropAreaView.f(false, false);
        cropAreaView.invalidate();
    }

    public final void b(Bitmap bitmap, int i, boolean z, boolean z2, t53 t53Var, lkc lkcVar, ds6 ds6Var) {
        ds6 ds6Var2;
        requestLayout();
        this.f = false;
        this.e.g0(null);
        a63 a63Var = this.b;
        ImageView imageView = a63Var.b;
        a63Var.y = z;
        a63Var.d = lkcVar;
        a63Var.e = t53Var;
        a63Var.L = i;
        a63Var.x = bitmap;
        CropAreaView cropAreaView = a63Var.a;
        cropAreaView.setIsVideo(lkcVar != null);
        if (bitmap == null && lkcVar == null) {
            a63Var.M = null;
            imageView.setImageDrawable(null);
            ds6Var2 = ds6Var;
        } else {
            int currentWidth = a63Var.getCurrentWidth();
            int currentHeight = a63Var.getCurrentHeight();
            y53 y53Var = a63Var.M;
            if (y53Var == null || !z2) {
                a63Var.M = new y53(a63Var, currentWidth, currentHeight);
                ds6Var2 = ds6Var;
                cropAreaView.getViewTreeObserver().addOnPreDrawListener(new w53(a63Var, ds6Var2, currentHeight, currentWidth, (byte) 1));
            } else {
                float f = currentWidth;
                y53Var.e *= y53Var.a / f;
                y53Var.a = f;
                y53Var.b = currentHeight;
                y53Var.h();
                Matrix matrix = y53Var.k;
                a63 a63Var2 = y53Var.l;
                matrix.getValues(a63Var2.I);
                matrix.reset();
                float f2 = y53Var.e;
                matrix.postScale(f2, f2);
                float[] fArr = a63Var2.I;
                matrix.postTranslate(fArr[2], fArr[5]);
                a63Var2.r(false);
                ds6Var2 = ds6Var;
            }
            imageView.setImageBitmap(lkcVar == null ? a63Var.x : null);
        }
        s53 s53Var = this.c;
        s53Var.setFreeform(z);
        s53Var.b(0.0f);
        s53Var.setMirrored(false);
        s53Var.setRotated(false);
        if (ds6Var2 != null) {
            s53Var.b(ds6Var2.d);
            s53Var.setRotated(ds6Var2.k != 0);
            s53Var.setMirrored(ds6Var2.l);
        } else {
            s53Var.setRotated(false);
            s53Var.setMirrored(false);
        }
        s53Var.setVisibility(z ? 0 : 4);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a63 a63Var;
        boolean drawChild = super.drawChild(canvas, view, j);
        if (this.f && view == (a63Var = this.b)) {
            RectF actualRect = a63Var.getActualRect();
            int M = ol.M(32.0f);
            vf8 vf8Var = (vf8) this.a;
            vf8Var.getClass();
            int M2 = ol.M(2.0f) + (((int) (((r1.Y7.getMeasuredWidth() - ol.M(32.0f)) * vf8Var.a.C8) + ol.M(16.0f))) - (M / 2));
            int measuredHeight = getMeasuredHeight() - ol.M(156.0f);
            float f = actualRect.left;
            float f2 = this.r;
            float f3 = ((M2 - f) * f2) + f;
            float f4 = actualRect.top;
            float A = jg4.A(measuredHeight, f4, f2, f4);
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
            paint.setColor(xtb.v0(xtb.qg, this.E));
            paint.setAlpha(Math.min(es7.d4, (int) (this.r * 255.0f * this.n)));
            canvas.drawCircle(M2 + r1, ol.M(8.0f) + measuredHeight + M, ol.M(3.0f), paint);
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
        return this.b.getCropLeft() - ol.M(14.0f);
    }

    public float getRectY() {
        return (this.b.getCropTop() - ol.M(14.0f)) - (!this.d ? ol.m : 0);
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
                    ((vf8) this.a).c();
                }
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        y53 y53Var;
        super.onLayout(z, i, i2, i3, i4);
        a63 a63Var = this.b;
        CropAreaView cropAreaView = a63Var.a;
        float cropWidth = cropAreaView.getCropWidth();
        if (cropWidth == 0.0f || (y53Var = a63Var.M) == null) {
            return;
        }
        cropAreaView.a(a63Var.h, y53Var.a / y53Var.b);
        cropAreaView.setActualRect(cropAreaView.getAspectRatio());
        cropAreaView.d(a63Var.f);
        a63Var.M.f(cropAreaView.getCropWidth() / cropWidth, 0.0f, 0.0f);
        a63Var.r(false);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.h && this.f) {
            if (this.e.H(motionEvent.getX(), motionEvent.getY())) {
                if (motionEvent.getAction() == 1) {
                    ((vf8) this.a).c();
                }
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setAspectRatio(float f) {
        this.b.setAspectRatio(f);
    }

    public void setDelegate(jd8 jd8Var) {
        this.a = jd8Var;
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
        this.w.addListener(new id8(this, (byte) 1));
        this.w.start();
    }
}
