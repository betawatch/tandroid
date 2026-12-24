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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class fp8 extends FrameLayout {
    public final h8c H;
    public final cp8 I;
    public final cp8 J;
    public ep8 a;
    public final d93 b;
    public final v83 c;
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

    public fp8(ContextThemeWrapper contextThemeWrapper, h8c h8cVar) {
        super(contextThemeWrapper);
        this.h = true;
        this.r = 1.0f;
        this.x = 0.0f;
        this.y = new Paint(1);
        this.I = new cp8(this, (byte) 0);
        this.J = new cp8(this, (byte) 1);
        this.H = h8cVar;
        this.d = contextThemeWrapper instanceof BubbleActivity;
        d93 d93Var = new d93(contextThemeWrapper);
        this.b = d93Var;
        d93Var.setListener(new oo4((Object) this, (byte) 25));
        d93Var.setBottomPadding(cn.M(64.0f));
        addView(d93Var);
        this.e = new ImageReceiver(this);
        v83 v83Var = new v83(contextThemeWrapper);
        this.c = v83Var;
        v83Var.setListener(new l83(this, (byte) 2));
        addView(v83Var, mgf.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void a() {
        d93 d93Var = this.b;
        d93Var.b.setVisibility(4);
        CropAreaView cropAreaView = d93Var.a;
        cropAreaView.setDimVisibility(false);
        cropAreaView.f(false, false);
        cropAreaView.invalidate();
    }

    public final void b(Bitmap bitmap, int i, boolean z, boolean z2, w83 w83Var, j0d j0dVar, s17 s17Var) {
        s17 s17Var2;
        requestLayout();
        this.f = false;
        this.e.f0(null);
        d93 d93Var = this.b;
        ImageView imageView = d93Var.b;
        d93Var.y = z;
        d93Var.d = j0dVar;
        d93Var.e = w83Var;
        d93Var.O = i;
        d93Var.x = bitmap;
        CropAreaView cropAreaView = d93Var.a;
        cropAreaView.setIsVideo(j0dVar != null);
        if (bitmap == null && j0dVar == null) {
            d93Var.P = null;
            imageView.setImageDrawable(null);
            s17Var2 = s17Var;
        } else {
            int currentWidth = d93Var.getCurrentWidth();
            int currentHeight = d93Var.getCurrentHeight();
            b93 b93Var = d93Var.P;
            if (b93Var == null || !z2) {
                d93Var.P = new b93(d93Var, currentWidth, currentHeight);
                s17Var2 = s17Var;
                cropAreaView.getViewTreeObserver().addOnPreDrawListener(new z83(d93Var, s17Var2, currentHeight, currentWidth, (byte) 1));
            } else {
                float f = currentWidth;
                b93Var.e *= b93Var.a / f;
                b93Var.a = f;
                b93Var.b = currentHeight;
                b93Var.h();
                Matrix matrix = b93Var.k;
                d93 d93Var2 = b93Var.l;
                matrix.getValues(d93Var2.L);
                matrix.reset();
                float f2 = b93Var.e;
                matrix.postScale(f2, f2);
                float[] fArr = d93Var2.L;
                matrix.postTranslate(fArr[2], fArr[5]);
                d93Var2.r(false);
                s17Var2 = s17Var;
            }
            imageView.setImageBitmap(j0dVar == null ? d93Var.x : null);
        }
        v83 v83Var = this.c;
        v83Var.setFreeform(z);
        v83Var.b(0.0f);
        v83Var.setMirrored(false);
        v83Var.setRotated(false);
        if (s17Var2 != null) {
            v83Var.b(s17Var2.d);
            v83Var.setRotated(s17Var2.k != 0);
            v83Var.setMirrored(s17Var2.l);
        } else {
            v83Var.setRotated(false);
            v83Var.setMirrored(false);
        }
        v83Var.setVisibility(z ? 0 : 4);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        d93 d93Var;
        boolean drawChild = super.drawChild(canvas, view, j);
        if (this.f && view == (d93Var = this.b)) {
            RectF actualRect = d93Var.getActualRect();
            int M = cn.M(32.0f);
            rr8 rr8Var = (rr8) this.a;
            rr8Var.getClass();
            int M2 = cn.M(2.0f) + (((int) (((r1.c8.getMeasuredWidth() - cn.M(32.0f)) * rr8Var.a.G8) + cn.M(16.0f))) - (M / 2));
            int measuredHeight = getMeasuredHeight() - cn.M(156.0f);
            float f = actualRect.left;
            float f2 = this.r;
            float f3 = ((M2 - f) * f2) + f;
            float f4 = actualRect.top;
            float z = rl4.z(measuredHeight, f4, f2, f4);
            float width = ((M - actualRect.width()) * this.r) + actualRect.width();
            ImageReceiver imageReceiver = this.e;
            imageReceiver.p0((int) (width / 2.0f));
            imageReceiver.h0(f3, z, width, width);
            imageReceiver.setAlpha(this.n);
            imageReceiver.g(canvas);
            float f5 = this.x;
            Paint paint = this.y;
            if (f5 > 0.0f) {
                paint.setColor(-1);
                paint.setAlpha((int) (this.x * 255.0f));
                canvas.drawCircle(actualRect.centerX(), actualRect.centerY(), actualRect.width() / 2.0f, paint);
            }
            paint.setColor(l8c.u0(l8c.ig, this.H));
            paint.setAlpha(Math.min(j38.d4, (int) (this.r * 255.0f * this.n)));
            canvas.drawCircle(M2 + r1, cn.M(8.0f) + measuredHeight + M, cn.M(3.0f), paint);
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
        return this.b.getCropLeft() - cn.M(14.0f);
    }

    public float getRectY() {
        return (this.b.getCropTop() - cn.M(14.0f)) - (!this.d ? cn.m : 0);
    }

    public Bitmap getVideoThumb() {
        if (this.f && this.h) {
            return this.e.m();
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
            if (this.e.G(motionEvent.getX(), motionEvent.getY())) {
                if (motionEvent.getAction() == 1) {
                    ((rr8) this.a).c();
                }
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        b93 b93Var;
        super.onLayout(z, i, i2, i3, i4);
        d93 d93Var = this.b;
        CropAreaView cropAreaView = d93Var.a;
        float cropWidth = cropAreaView.getCropWidth();
        if (cropWidth == 0.0f || (b93Var = d93Var.P) == null) {
            return;
        }
        cropAreaView.a(d93Var.h, b93Var.a / b93Var.b);
        cropAreaView.setActualRect(cropAreaView.getAspectRatio());
        cropAreaView.d(d93Var.f);
        d93Var.P.f(cropAreaView.getCropWidth() / cropWidth, 0.0f, 0.0f);
        d93Var.r(false);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.h && this.f) {
            if (this.e.G(motionEvent.getX(), motionEvent.getY())) {
                if (motionEvent.getAction() == 1) {
                    ((rr8) this.a).c();
                }
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setAspectRatio(float f) {
        this.b.setAspectRatio(f);
    }

    public void setDelegate(ep8 ep8Var) {
        this.a = ep8Var;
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
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this, this.J, z ? 1.0f : 0.0f));
        this.w.setDuration(180L);
        this.w.addListener(new dp8(this, (byte) 1));
        this.w.start();
    }
}
