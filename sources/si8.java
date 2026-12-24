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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class si8 extends FrameLayout {
    public final k0c E;
    public final pi8 F;
    public final pi8 G;
    public ri8 a;
    public final r63 b;
    public final j63 c;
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

    public si8(ContextThemeWrapper contextThemeWrapper, k0c k0cVar) {
        super(contextThemeWrapper);
        this.h = true;
        this.r = 1.0f;
        this.x = 0.0f;
        this.y = new Paint(1);
        this.F = new pi8(this, (byte) 0);
        this.G = new pi8(this, (byte) 1);
        this.E = k0cVar;
        this.d = contextThemeWrapper instanceof BubbleActivity;
        r63 r63Var = new r63(contextThemeWrapper);
        this.b = r63Var;
        r63Var.setListener(new pr4((Object) this, (byte) 24));
        r63Var.setBottomPadding(bm.M(64.0f));
        addView(r63Var);
        this.e = new ImageReceiver(this);
        j63 j63Var = new j63(contextThemeWrapper);
        this.c = j63Var;
        j63Var.setListener(new z53(this, (byte) 2));
        addView(j63Var, o6f.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void a() {
        r63 r63Var = this.b;
        r63Var.b.setVisibility(4);
        CropAreaView cropAreaView = r63Var.a;
        cropAreaView.setDimVisibility(false);
        cropAreaView.f(false, false);
        cropAreaView.invalidate();
    }

    public final void b(Bitmap bitmap, int i, boolean z, boolean z2, k63 k63Var, bsc bscVar, ov6 ov6Var) {
        ov6 ov6Var2;
        requestLayout();
        this.f = false;
        this.e.e0(null);
        r63 r63Var = this.b;
        ImageView imageView = r63Var.b;
        r63Var.y = z;
        r63Var.d = bscVar;
        r63Var.e = k63Var;
        r63Var.L = i;
        r63Var.x = bitmap;
        CropAreaView cropAreaView = r63Var.a;
        cropAreaView.setIsVideo(bscVar != null);
        if (bitmap == null && bscVar == null) {
            r63Var.M = null;
            imageView.setImageDrawable(null);
            ov6Var2 = ov6Var;
        } else {
            int currentWidth = r63Var.getCurrentWidth();
            int currentHeight = r63Var.getCurrentHeight();
            p63 p63Var = r63Var.M;
            if (p63Var == null || !z2) {
                r63Var.M = new p63(r63Var, currentWidth, currentHeight);
                ov6Var2 = ov6Var;
                cropAreaView.getViewTreeObserver().addOnPreDrawListener(new n63(r63Var, ov6Var2, currentHeight, currentWidth, (byte) 1));
            } else {
                float f = currentWidth;
                p63Var.e *= p63Var.a / f;
                p63Var.a = f;
                p63Var.b = currentHeight;
                p63Var.h();
                Matrix matrix = p63Var.k;
                r63 r63Var2 = p63Var.l;
                matrix.getValues(r63Var2.I);
                matrix.reset();
                float f2 = p63Var.e;
                matrix.postScale(f2, f2);
                float[] fArr = r63Var2.I;
                matrix.postTranslate(fArr[2], fArr[5]);
                r63Var2.r(false);
                ov6Var2 = ov6Var;
            }
            imageView.setImageBitmap(bscVar == null ? r63Var.x : null);
        }
        j63 j63Var = this.c;
        j63Var.setFreeform(z);
        j63Var.b(0.0f);
        j63Var.setMirrored(false);
        j63Var.setRotated(false);
        if (ov6Var2 != null) {
            j63Var.b(ov6Var2.d);
            j63Var.setRotated(ov6Var2.k != 0);
            j63Var.setMirrored(ov6Var2.l);
        } else {
            j63Var.setRotated(false);
            j63Var.setMirrored(false);
        }
        j63Var.setVisibility(z ? 0 : 4);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        r63 r63Var;
        boolean drawChild = super.drawChild(canvas, view, j);
        if (this.f && view == (r63Var = this.b)) {
            RectF actualRect = r63Var.getActualRect();
            int M = bm.M(32.0f);
            dl8 dl8Var = (dl8) this.a;
            dl8Var.getClass();
            int M2 = bm.M(2.0f) + (((int) (((r1.Z7.getMeasuredWidth() - bm.M(32.0f)) * dl8Var.a.D8) + bm.M(16.0f))) - (M / 2));
            int measuredHeight = getMeasuredHeight() - bm.M(156.0f);
            float f = actualRect.left;
            float f2 = this.r;
            float f3 = ((M2 - f) * f2) + f;
            float f4 = actualRect.top;
            float z = ho4.z(measuredHeight, f4, f2, f4);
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
            paint.setColor(p0c.u0(p0c.ig, this.E));
            paint.setAlpha(Math.min(xw7.d4, (int) (this.r * 255.0f * this.n)));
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
                    ((dl8) this.a).c();
                }
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        p63 p63Var;
        super.onLayout(z, i, i2, i3, i4);
        r63 r63Var = this.b;
        CropAreaView cropAreaView = r63Var.a;
        float cropWidth = cropAreaView.getCropWidth();
        if (cropWidth == 0.0f || (p63Var = r63Var.M) == null) {
            return;
        }
        cropAreaView.a(r63Var.h, p63Var.a / p63Var.b);
        cropAreaView.setActualRect(cropAreaView.getAspectRatio());
        cropAreaView.d(r63Var.f);
        r63Var.M.f(cropAreaView.getCropWidth() / cropWidth, 0.0f, 0.0f);
        r63Var.r(false);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.h && this.f) {
            if (this.e.G(motionEvent.getX(), motionEvent.getY())) {
                if (motionEvent.getAction() == 1) {
                    ((dl8) this.a).c();
                }
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setAspectRatio(float f) {
        this.b.setAspectRatio(f);
    }

    public void setDelegate(ri8 ri8Var) {
        this.a = ri8Var;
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
        this.w.addListener(new qi8(this, (byte) 1));
        this.w.start();
    }
}
