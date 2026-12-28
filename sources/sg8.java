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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class sg8 extends FrameLayout {
    public final wie H;
    public final pg8 I;
    public final pg8 J;
    public rg8 a;
    public final y53 b;
    public final q53 c;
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

    public sg8(ContextThemeWrapper contextThemeWrapper, wie wieVar) {
        super(contextThemeWrapper);
        this.h = true;
        this.r = 1.0f;
        this.x = 0.0f;
        this.y = new Paint(1);
        this.I = new pg8(this, (byte) 0);
        this.J = new pg8(this, (byte) 1);
        this.H = wieVar;
        this.d = contextThemeWrapper instanceof BubbleActivity;
        y53 y53Var = new y53(contextThemeWrapper);
        this.b = y53Var;
        y53Var.setListener(new p77((Object) this, (byte) 8));
        y53Var.setBottomPadding(nm.M(64.0f));
        addView(y53Var);
        this.e = new ImageReceiver(this);
        q53 q53Var = new q53(contextThemeWrapper);
        this.c = q53Var;
        q53Var.setListener(new g53(this, (byte) 2));
        addView(q53Var, nqh.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void a() {
        y53 y53Var = this.b;
        y53Var.b.setVisibility(4);
        CropAreaView cropAreaView = y53Var.a;
        cropAreaView.setDimVisibility(false);
        cropAreaView.f(false, false);
        cropAreaView.invalidate();
    }

    public final void b(Bitmap bitmap, int i, boolean z, boolean z2, r53 r53Var, z9f z9fVar, nu6 nu6Var) {
        nu6 nu6Var2;
        requestLayout();
        this.f = false;
        this.e.e0(null);
        y53 y53Var = this.b;
        ImageView imageView = y53Var.b;
        y53Var.y = z;
        y53Var.d = z9fVar;
        y53Var.e = r53Var;
        y53Var.O = i;
        y53Var.x = bitmap;
        CropAreaView cropAreaView = y53Var.a;
        cropAreaView.setIsVideo(z9fVar != null);
        if (bitmap == null && z9fVar == null) {
            y53Var.P = null;
            imageView.setImageDrawable(null);
            nu6Var2 = nu6Var;
        } else {
            int currentWidth = y53Var.getCurrentWidth();
            int currentHeight = y53Var.getCurrentHeight();
            w53 w53Var = y53Var.P;
            if (w53Var == null || !z2) {
                y53Var.P = new w53(y53Var, currentWidth, currentHeight);
                nu6Var2 = nu6Var;
                cropAreaView.getViewTreeObserver().addOnPreDrawListener(new u53(y53Var, nu6Var2, currentHeight, currentWidth, (byte) 1));
            } else {
                float f = currentWidth;
                w53Var.e *= w53Var.a / f;
                w53Var.a = f;
                w53Var.b = currentHeight;
                w53Var.h();
                Matrix matrix = w53Var.k;
                y53 y53Var2 = w53Var.l;
                matrix.getValues(y53Var2.L);
                matrix.reset();
                float f2 = w53Var.e;
                matrix.postScale(f2, f2);
                float[] fArr = y53Var2.L;
                matrix.postTranslate(fArr[2], fArr[5]);
                y53Var2.r(false);
                nu6Var2 = nu6Var;
            }
            imageView.setImageBitmap(z9fVar == null ? y53Var.x : null);
        }
        q53 q53Var = this.c;
        q53Var.setFreeform(z);
        q53Var.b(0.0f);
        q53Var.setMirrored(false);
        q53Var.setRotated(false);
        if (nu6Var2 != null) {
            q53Var.b(nu6Var2.d);
            q53Var.setRotated(nu6Var2.k != 0);
            q53Var.setMirrored(nu6Var2.l);
        } else {
            q53Var.setRotated(false);
            q53Var.setMirrored(false);
        }
        q53Var.setVisibility(z ? 0 : 4);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        y53 y53Var;
        boolean drawChild = super.drawChild(canvas, view, j);
        if (this.f && view == (y53Var = this.b)) {
            RectF actualRect = y53Var.getActualRect();
            int M = nm.M(32.0f);
            dj8 dj8Var = (dj8) this.a;
            dj8Var.getClass();
            int M2 = nm.M(2.0f) + (((int) (((r1.c8.getMeasuredWidth() - nm.M(32.0f)) * dj8Var.a.G8) + nm.M(16.0f))) - (M / 2));
            int measuredHeight = getMeasuredHeight() - nm.M(156.0f);
            float f = actualRect.left;
            float f2 = this.r;
            float f3 = ((M2 - f) * f2) + f;
            float f4 = actualRect.top;
            float z = rh4.z(measuredHeight, f4, f2, f4);
            float width = ((M - actualRect.width()) * this.r) + actualRect.width();
            ImageReceiver imageReceiver = this.e;
            imageReceiver.o0((int) (width / 2.0f));
            imageReceiver.g0(f3, z, width, width);
            imageReceiver.setAlpha(this.n);
            imageReceiver.g(canvas);
            float f5 = this.x;
            Paint paint = this.y;
            if (f5 > 0.0f) {
                paint.setColor(-1);
                paint.setAlpha((int) (this.x * 255.0f));
                canvas.drawCircle(actualRect.centerX(), actualRect.centerY(), actualRect.width() / 2.0f, paint);
            }
            paint.setColor(aje.u0(aje.ig, this.H));
            paint.setAlpha(Math.min(yv7.d4, (int) (this.r * 255.0f * this.n)));
            canvas.drawCircle(M2 + r1, nm.M(8.0f) + measuredHeight + M, nm.M(3.0f), paint);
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
        return this.b.getCropLeft() - nm.M(14.0f);
    }

    public float getRectY() {
        return (this.b.getCropTop() - nm.M(14.0f)) - (!this.d ? nm.m : 0);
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
                    ((dj8) this.a).c();
                }
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        w53 w53Var;
        super.onLayout(z, i, i2, i3, i4);
        y53 y53Var = this.b;
        CropAreaView cropAreaView = y53Var.a;
        float cropWidth = cropAreaView.getCropWidth();
        if (cropWidth == 0.0f || (w53Var = y53Var.P) == null) {
            return;
        }
        cropAreaView.a(y53Var.h, w53Var.a / w53Var.b);
        cropAreaView.setActualRect(cropAreaView.getAspectRatio());
        cropAreaView.d(y53Var.f);
        y53Var.P.f(cropAreaView.getCropWidth() / cropWidth, 0.0f, 0.0f);
        y53Var.r(false);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.h && this.f) {
            if (this.e.G(motionEvent.getX(), motionEvent.getY())) {
                if (motionEvent.getAction() == 1) {
                    ((dj8) this.a).c();
                }
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setAspectRatio(float f) {
        this.b.setAspectRatio(f);
    }

    public void setDelegate(rg8 rg8Var) {
        this.a = rg8Var;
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
        this.w.addListener(new qg8(this, (byte) 1));
        this.w.start();
    }
}
