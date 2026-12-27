// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class mz0 extends b6b implements v01 {
    public final Paint a0;
    public boolean b0;
    public final RectF c0;
    private final Path d0;
    public final /* synthetic */ nz0 e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mz0(nz0 nz0Var, Context context) {
        super(context, null);
        this.e0 = nz0Var;
        setClipChildren(false);
        setClipToPadding(false);
        setWillNotDraw(false);
        this.a0 = new Paint(1);
        this.c0 = new RectF();
        this.d0 = new Path();
    }

    @Override // b6b, hrd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.X5));
        hashSet.add(Integer.valueOf(ord.U6));
        hashSet.add(Integer.valueOf(ord.A6));
        hashSet.add(Integer.valueOf(ord.o8));
        hashSet.add(Integer.valueOf(ord.A8));
        hashSet.add(Integer.valueOf(ord.y8));
        hashSet.add(Integer.valueOf(ord.z8));
        hashSet.add(Integer.valueOf(ord.C5));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        Paint paint;
        nz0 nz0Var = this.e0;
        vf8 vf8Var = nz0Var.x0;
        Rect rect = nz0Var.n;
        Rect rect2 = nz0Var.h;
        if (this.b0) {
            return;
        }
        int visibility = vf8Var.getVisibility();
        Paint paint2 = this.a0;
        if (visibility != 0) {
            float f = nz0Var.k0;
            if (f < 1.0f && f > 0.0f) {
                paint2.setColor(ord.q1(nz0Var.V0, nz0Var.W));
                int i = rect2.left;
                if (i > 0) {
                    canvas.drawRect(0.0f, 0.0f, i, getHeight(), paint2);
                }
                if (rect2.top > 0) {
                    canvas.drawRect(0.0f, 0.0f, getWidth(), rect2.top, paint2);
                }
                if (rect2.bottom > 0) {
                    canvas.drawRect(0.0f, getHeight() - rect2.bottom, getWidth(), getHeight(), paint2);
                }
                if (rect2.right > 0) {
                    canvas.drawRect(getWidth() - rect2.right, 0.0f, getWidth(), getHeight(), paint2);
                }
            }
        }
        if (nz0Var.w == null || an.S1()) {
            z = false;
        } else {
            canvas.save();
            canvas.translate((1.0f - nz0Var.k0) * rect.left, 0.0f);
            l01 l01Var = nz0Var.w;
            int Y1 = an.Y1(nz0Var.k0, (getWidth() - rect.left) - rect.right, getWidth());
            getHeight();
            l01Var.a(canvas, true, false, Y1, 1.0f - nz0Var.k0);
            canvas.translate((1.0f - nz0Var.k0) * (-rect.left), 0.0f);
            z = true;
        }
        super.dispatchDraw(canvas);
        if (z) {
            canvas.restore();
        }
        if (vf8Var.getVisibility() != 0) {
            paint2.setColor(ord.q1(nz0Var.V0, nz0Var.W));
            int i2 = rect2.left;
            if (i2 > 0) {
                paint = paint2;
                canvas.drawRect(0.0f, 0.0f, (1.0f - nz0Var.k0) * i2, getHeight(), paint);
            } else {
                paint = paint2;
            }
            if (rect2.top > 0) {
                canvas.drawRect(0.0f, 0.0f, getWidth(), (1.0f - nz0Var.k0) * rect2.top, paint);
            }
            if (rect2.bottom > 0) {
                float height = getHeight();
                float f2 = rect2.bottom;
                jz0 jz0Var = nz0Var.q0;
                canvas.drawRect(0.0f, height - (f2 * ((jz0Var == null || jz0Var.getTotalHeight() <= 0) ? 1.0f - nz0Var.k0 : 1.0f)), getWidth(), getHeight(), paint);
            }
            if (rect2.right > 0) {
                canvas.drawRect(de9.d(1.0f, nz0Var.k0, rect2.right, getWidth()), 0.0f, getWidth(), getHeight(), paint);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        nz0 nz0Var = this.e0;
        Rect rect = nz0Var.n;
        LaunchActivity launchActivity = LaunchActivity.N1;
        p01 P = launchActivity != null ? launchActivity.P() : null;
        if (P != null && rect != null) {
            int i = (int) ((1.0f - nz0Var.k0) * ((int) P.K));
            if (motionEvent.getY() >= (getHeight() - rect.bottom) - i && motionEvent.getY() <= getHeight() - rect.bottom && !an.S1()) {
                return P.j(motionEvent.getX(), motionEvent.getY() - ((getHeight() - rect.bottom) - i), motionEvent.getAction());
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        nz0 nz0Var = this.e0;
        Rect rect = nz0Var.n;
        Paint paint = nz0Var.S;
        kz0 kz0Var = nz0Var.b0;
        Drawable drawable = nz0Var.d0;
        if (this.b0) {
            return;
        }
        super.draw(canvas);
        float f = an.S1() ? 0.0f : nz0Var.c;
        paint.setColor(nz0Var.a);
        paint.setAlpha((int) ((1.0f - nz0Var.k0) * (1.0f - (Math.min(0.5f, f) / 0.5f)) * paint.getAlpha()));
        canvas.save();
        float f2 = 1.0f - f;
        boolean S1 = an.S1();
        ez0 ez0Var = nz0Var.x;
        float V1 = S1 ? an.V1(ez0Var.getTranslationY() + an.M(12.0f), an.m / 2.0f, nz0Var.c) : an.V1(ez0Var.getTranslationY(), (a.getCurrentActionBarHeight() / 2.0f) + an.m, f) + an.M(12.0f);
        canvas.scale(f2, f2, getWidth() / 2.0f, V1);
        canvas.drawLine((getWidth() / 2.0f) - an.M(16.0f), V1, (getWidth() / 2.0f) + an.M(16.0f), V1, paint);
        canvas.restore();
        drawable.setAlpha((int) (kz0Var.getAlpha() * 255.0f));
        float translationY = kz0Var.getTranslationY() + kz0Var.getY() + kz0Var.getHeight();
        drawable.setBounds(rect.left, (int) translationY, getWidth() - rect.right, (int) (translationY + drawable.getIntrinsicHeight()));
        drawable.draw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z;
        nz0 nz0Var = this.e0;
        if (view != nz0Var.x || !nz0Var.m0 || nz0Var.o0 <= 0 || nz0Var.n0 <= 0) {
            z = false;
        } else {
            canvas.save();
            canvas.clipRect(view.getX(), view.getY(), view.getX() + an.Y1(nz0Var.l0, nz0Var.n0, view.getWidth()), view.getY() + an.Y1(nz0Var.l0, nz0Var.o0, view.getHeight()));
            z = true;
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        if (z) {
            canvas.restore();
        }
        return drawChild;
    }

    @Override // v01
    public RectF getRect() {
        ez0 ez0Var = this.e0.x;
        float left = ez0Var.getLeft();
        float translationY = ez0Var.getTranslationY() + an.M(24.0f);
        float right = ez0Var.getRight();
        float height = getHeight();
        RectF rectF = this.c0;
        rectF.set(left, translationY, right, height);
        return rectF;
    }

    @Override // b6b, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setTag(R.id.bulletin_delegate_tag, new d10((byte) 2));
    }

    @Override // b6b, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(R.id.bulletin_delegate_tag, null);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        nz0 nz0Var = this.e0;
        Paint paint = nz0Var.Y;
        Paint paint2 = nz0Var.U;
        ez0 ez0Var = nz0Var.x;
        if (this.b0) {
            return;
        }
        super.onDraw(canvas);
        if (nz0Var.x0.getVisibility() != 0) {
            canvas.save();
            l01 l01Var = nz0Var.w;
            if (l01Var != null) {
                int width = getWidth();
                getHeight();
                canvas2 = canvas;
                l01Var.a(canvas2, false, false, width, 1.0f - nz0Var.k0);
            } else {
                canvas2 = canvas;
            }
            if (!nz0Var.a0) {
                int u0 = ord.u0(ord.X5, nz0Var.J);
                paint2.setColor(u0);
                nz0Var.H.setFlickerViewColor(u0);
                zx zxVar = nz0Var.c1;
                if (zxVar != null) {
                    zxVar.b(an.B(paint2.getColor()) <= 0.721f, false);
                    nz0Var.c1.setBackgroundColor(paint2.getColor());
                }
            }
            RectF rectF = an.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas2.drawRect(rectF, nz0Var.T);
            p01 p01Var = nz0Var.s;
            int i = p01Var != null ? (int) p01Var.K : 0;
            paint.setColor(nz0Var.V);
            float M = an.M(16.0f) * (an.S1() ? 1.0f : 1.0f - nz0Var.c);
            rectF.set(an.Y1(nz0Var.k0, ez0Var.getLeft(), 0), an.V1(ez0Var.getTranslationY(), 0.0f, nz0Var.c), ez0Var.getRight(), ez0Var.getTranslationY() + an.M(24.0f) + M);
            canvas2.drawRoundRect(rectF, M, M, paint);
            rectF.set(an.Y1(nz0Var.k0, ez0Var.getLeft(), 0), ez0Var.getTranslationY() + an.M(24.0f), an.Y1(nz0Var.k0, ez0Var.getRight(), getWidth()), getHeight() - i);
            canvas2.drawRect(rectF, paint2);
            canvas2.restore();
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        nz0 nz0Var = this.e0;
        ez0 ez0Var = nz0Var.x;
        if (motionEvent.getAction() != 0 || (motionEvent.getY() > an.V1(ez0Var.getTranslationY() + an.M(24.0f), 0.0f, nz0Var.c) && motionEvent.getX() <= ez0Var.getRight() && motionEvent.getX() >= ez0Var.getLeft())) {
            return super.onTouchEvent(motionEvent);
        }
        nz0Var.m(true);
        return true;
    }

    @Override // v01
    public void setDrawingFromOverlay(boolean z) {
        if (this.b0 != z) {
            this.b0 = z;
            invalidate();
            nz0 nz0Var = this.e0;
            nz0Var.L();
            LaunchActivity launchActivity = LaunchActivity.N1;
            if (launchActivity == null || !nz0Var.i0) {
                return;
            }
            launchActivity.E0(nz0Var.W);
        }
    }

    @Override // b6b, hrd
    public final void updateColors() {
        int u0;
        nz0 nz0Var = this.e0;
        Paint paint = nz0Var.U;
        mz0 mz0Var = nz0Var.f;
        kz0 kz0Var = nz0Var.b0;
        krd krdVar = nz0Var.J;
        if (kz0Var == null || mz0Var == null) {
            return;
        }
        try {
            if (nz0Var.H == null || paint == null) {
                return;
            }
            if (!nz0Var.Z) {
                int i = nz0Var.z0;
                if (i < 0) {
                    i = ord.X5;
                }
                int u02 = ord.u0(i, krdVar);
                int i2 = nz0Var.V;
                if (u02 != i2) {
                    nz0Var.V = u02;
                    if ((kz0Var.getBackground() instanceof ColorDrawable) && ((ColorDrawable) kz0Var.getBackground()).getColor() == i2) {
                        kz0Var.setBackgroundColor(nz0Var.V);
                    }
                }
            }
            if (nz0Var.M0 && nz0Var.q0 != null && (u0 = ord.u0(ord.U6, krdVar)) != nz0Var.W) {
                nz0Var.D(u0, false);
                nz0Var.M0 = true;
            }
            if (nz0Var.a == nz0Var.b) {
                int v0 = ord.v0(null, ord.rj, false);
                nz0Var.b = v0;
                nz0Var.a = v0;
            }
            int color = paint.getColor();
            if (!nz0Var.Z) {
                color = (((((((((((color * 31) + ord.u0(ord.A6, krdVar)) * 31) + ord.u0(ord.o8, krdVar)) * 31) + ord.u0(ord.A8, krdVar)) * 31) + ord.u0(ord.y8, krdVar)) * 31) + ord.u0(ord.z8, krdVar)) * 31) + ord.u0(ord.C5, krdVar);
            }
            if (!nz0Var.N0 || color != nz0Var.O0) {
                nz0Var.N0 = true;
                nz0Var.O0 = color;
                nz0Var.F();
            }
            nz0Var.J();
            mz0Var.invalidate();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // v01
    public final float y(Canvas canvas, RectF rectF, float f, RectF rectF2, float f2) {
        nz0 nz0Var = this.e0;
        ez0 ez0Var = nz0Var.x;
        float left = ez0Var.getLeft();
        float translationY = ez0Var.getTranslationY() + an.M(24.0f);
        float right = ez0Var.getRight();
        float height = getHeight();
        RectF rectF3 = this.c0;
        rectF3.set(left, translationY, right, height);
        an.e2(f, rectF3, rectF, rectF2);
        canvas.save();
        this.d0.rewind();
        float V1 = an.V1(an.M(16.0f) * (an.S1() ? 1.0f : 1.0f - nz0Var.c), an.M(18.0f), f);
        this.d0.addRoundRect(rectF2, V1, V1, Path.Direction.CW);
        canvas.clipPath(this.d0);
        canvas.drawPaint(nz0Var.U);
        if (ez0Var != null) {
            canvas.save();
            canvas.translate(rectF2.left, (f * an.M(51.0f)) + Math.max(ez0Var.getY(), rectF2.top));
            ez0Var.draw(canvas);
            canvas.restore();
        }
        canvas.restore();
        return V1;
    }
}
