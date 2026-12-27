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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class bo8 extends FrameLayout {
    public final bqd H;
    public final yn8 I;
    public final yn8 J;
    public ao8 a;
    public final t83 b;
    public final l83 c;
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

    public bo8(ContextThemeWrapper contextThemeWrapper, bqd bqdVar) {
        super(contextThemeWrapper);
        this.h = true;
        this.r = 1.0f;
        this.x = 0.0f;
        this.y = new Paint(1);
        this.I = new yn8(this, (byte) 0);
        this.J = new yn8(this, (byte) 1);
        this.H = bqdVar;
        this.d = contextThemeWrapper instanceof BubbleActivity;
        t83 t83Var = new t83(contextThemeWrapper);
        this.b = t83Var;
        t83Var.setListener(new zk8(this, (byte) 1));
        t83Var.setBottomPadding(an.M(64.0f));
        addView(t83Var);
        this.e = new ImageReceiver(this);
        l83 l83Var = new l83(contextThemeWrapper);
        this.c = l83Var;
        l83Var.setListener(new b83(this, (byte) 2));
        addView(l83Var, hyg.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void a() {
        t83 t83Var = this.b;
        t83Var.b.setVisibility(4);
        CropAreaView cropAreaView = t83Var.a;
        cropAreaView.setDimVisibility(false);
        cropAreaView.f(false, false);
        cropAreaView.invalidate();
    }

    public final void b(Bitmap bitmap, int i, boolean z, boolean z2, m83 m83Var, zhe zheVar, x07 x07Var) {
        x07 x07Var2;
        requestLayout();
        this.f = false;
        this.e.f0(null);
        t83 t83Var = this.b;
        ImageView imageView = t83Var.b;
        t83Var.y = z;
        t83Var.d = zheVar;
        t83Var.e = m83Var;
        t83Var.O = i;
        t83Var.x = bitmap;
        CropAreaView cropAreaView = t83Var.a;
        cropAreaView.setIsVideo(zheVar != null);
        if (bitmap == null && zheVar == null) {
            t83Var.P = null;
            imageView.setImageDrawable(null);
            x07Var2 = x07Var;
        } else {
            int currentWidth = t83Var.getCurrentWidth();
            int currentHeight = t83Var.getCurrentHeight();
            r83 r83Var = t83Var.P;
            if (r83Var == null || !z2) {
                t83Var.P = new r83(t83Var, currentWidth, currentHeight);
                x07Var2 = x07Var;
                cropAreaView.getViewTreeObserver().addOnPreDrawListener(new p83(t83Var, x07Var2, currentHeight, currentWidth, (byte) 1));
            } else {
                float f = currentWidth;
                r83Var.e *= r83Var.a / f;
                r83Var.a = f;
                r83Var.b = currentHeight;
                r83Var.h();
                Matrix matrix = r83Var.k;
                t83 t83Var2 = r83Var.l;
                matrix.getValues(t83Var2.L);
                matrix.reset();
                float f2 = r83Var.e;
                matrix.postScale(f2, f2);
                float[] fArr = t83Var2.L;
                matrix.postTranslate(fArr[2], fArr[5]);
                t83Var2.r(false);
                x07Var2 = x07Var;
            }
            imageView.setImageBitmap(zheVar == null ? t83Var.x : null);
        }
        l83 l83Var = this.c;
        l83Var.setFreeform(z);
        l83Var.b(0.0f);
        l83Var.setMirrored(false);
        l83Var.setRotated(false);
        if (x07Var2 != null) {
            l83Var.b(x07Var2.d);
            l83Var.setRotated(x07Var2.k != 0);
            l83Var.setMirrored(x07Var2.l);
        } else {
            l83Var.setRotated(false);
            l83Var.setMirrored(false);
        }
        l83Var.setVisibility(z ? 0 : 4);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        t83 t83Var;
        boolean drawChild = super.drawChild(canvas, view, j);
        if (this.f && view == (t83Var = this.b)) {
            RectF actualRect = t83Var.getActualRect();
            int M = an.M(32.0f);
            mq8 mq8Var = (mq8) this.a;
            mq8Var.getClass();
            int M2 = an.M(2.0f) + (((int) (((r1.c8.getMeasuredWidth() - an.M(32.0f)) * mq8Var.a.G8) + an.M(16.0f))) - (M / 2));
            int measuredHeight = getMeasuredHeight() - an.M(156.0f);
            float f = actualRect.left;
            float f2 = this.r;
            float f3 = ((M2 - f) * f2) + f;
            float f4 = actualRect.top;
            float z = jl4.z(measuredHeight, f4, f2, f4);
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
            paint.setColor(fqd.u0(fqd.ig, this.H));
            paint.setAlpha(Math.min(q28.d4, (int) (this.r * 255.0f * this.n)));
            canvas.drawCircle(M2 + r1, an.M(8.0f) + measuredHeight + M, an.M(3.0f), paint);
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
        return this.b.getCropLeft() - an.M(14.0f);
    }

    public float getRectY() {
        return (this.b.getCropTop() - an.M(14.0f)) - (!this.d ? an.m : 0);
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
                    ((mq8) this.a).c();
                }
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        r83 r83Var;
        super.onLayout(z, i, i2, i3, i4);
        t83 t83Var = this.b;
        CropAreaView cropAreaView = t83Var.a;
        float cropWidth = cropAreaView.getCropWidth();
        if (cropWidth == 0.0f || (r83Var = t83Var.P) == null) {
            return;
        }
        cropAreaView.a(t83Var.h, r83Var.a / r83Var.b);
        cropAreaView.setActualRect(cropAreaView.getAspectRatio());
        cropAreaView.d(t83Var.f);
        t83Var.P.f(cropAreaView.getCropWidth() / cropWidth, 0.0f, 0.0f);
        t83Var.r(false);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.h && this.f) {
            if (this.e.G(motionEvent.getX(), motionEvent.getY())) {
                if (motionEvent.getAction() == 1) {
                    ((mq8) this.a).c();
                }
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setAspectRatio(float f) {
        this.b.setAspectRatio(f);
    }

    public void setDelegate(ao8 ao8Var) {
        this.a = ao8Var;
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
        this.w.addListener(new zn8(this, (byte) 1));
        this.w.start();
    }
}
