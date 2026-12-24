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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class rz0 extends i6b implements b11 {
    public final Paint a0;
    public boolean b0;
    public final RectF c0;
    private final Path d0;
    public final /* synthetic */ sz0 e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rz0(sz0 sz0Var, Context context) {
        super(context, null);
        this.e0 = sz0Var;
        setClipChildren(false);
        setClipToPadding(false);
        setWillNotDraw(false);
        this.a0 = new Paint(1);
        this.c0 = new RectF();
        this.d0 = new Path();
    }

    @Override // i6b, e8c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.X5));
        hashSet.add(Integer.valueOf(l8c.U6));
        hashSet.add(Integer.valueOf(l8c.A6));
        hashSet.add(Integer.valueOf(l8c.o8));
        hashSet.add(Integer.valueOf(l8c.A8));
        hashSet.add(Integer.valueOf(l8c.y8));
        hashSet.add(Integer.valueOf(l8c.z8));
        hashSet.add(Integer.valueOf(l8c.C5));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        Paint paint;
        sz0 sz0Var = this.e0;
        ag8 ag8Var = sz0Var.x0;
        Rect rect = sz0Var.n;
        Rect rect2 = sz0Var.h;
        if (this.b0) {
            return;
        }
        int visibility = ag8Var.getVisibility();
        Paint paint2 = this.a0;
        if (visibility != 0) {
            float f = sz0Var.k0;
            if (f < 1.0f && f > 0.0f) {
                paint2.setColor(l8c.q1(sz0Var.V0, sz0Var.W));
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
        if (sz0Var.w == null || cn.S1()) {
            z = false;
        } else {
            canvas.save();
            canvas.translate((1.0f - sz0Var.k0) * rect.left, 0.0f);
            r01 r01Var = sz0Var.w;
            int Y1 = cn.Y1(sz0Var.k0, (getWidth() - rect.left) - rect.right, getWidth());
            getHeight();
            r01Var.a(canvas, true, false, Y1, 1.0f - sz0Var.k0);
            canvas.translate((1.0f - sz0Var.k0) * (-rect.left), 0.0f);
            z = true;
        }
        super.dispatchDraw(canvas);
        if (z) {
            canvas.restore();
        }
        if (ag8Var.getVisibility() != 0) {
            paint2.setColor(l8c.q1(sz0Var.V0, sz0Var.W));
            int i2 = rect2.left;
            if (i2 > 0) {
                paint = paint2;
                canvas.drawRect(0.0f, 0.0f, (1.0f - sz0Var.k0) * i2, getHeight(), paint);
            } else {
                paint = paint2;
            }
            if (rect2.top > 0) {
                canvas.drawRect(0.0f, 0.0f, getWidth(), (1.0f - sz0Var.k0) * rect2.top, paint);
            }
            if (rect2.bottom > 0) {
                float height = getHeight();
                float f2 = rect2.bottom;
                oz0 oz0Var = sz0Var.q0;
                canvas.drawRect(0.0f, height - (f2 * ((oz0Var == null || oz0Var.getTotalHeight() <= 0) ? 1.0f - sz0Var.k0 : 1.0f)), getWidth(), getHeight(), paint);
            }
            if (rect2.right > 0) {
                canvas.drawRect(dg9.d(1.0f, sz0Var.k0, rect2.right, getWidth()), 0.0f, getWidth(), getHeight(), paint);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        sz0 sz0Var = this.e0;
        Rect rect = sz0Var.n;
        LaunchActivity launchActivity = LaunchActivity.O1;
        v01 P = launchActivity != null ? launchActivity.P() : null;
        if (P != null && rect != null) {
            int i = (int) ((1.0f - sz0Var.k0) * ((int) P.K));
            if (motionEvent.getY() >= (getHeight() - rect.bottom) - i && motionEvent.getY() <= getHeight() - rect.bottom && !cn.S1()) {
                return P.j(motionEvent.getX(), motionEvent.getY() - ((getHeight() - rect.bottom) - i), motionEvent.getAction());
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        sz0 sz0Var = this.e0;
        Rect rect = sz0Var.n;
        Paint paint = sz0Var.S;
        pz0 pz0Var = sz0Var.b0;
        Drawable drawable = sz0Var.d0;
        if (this.b0) {
            return;
        }
        super.draw(canvas);
        float f = cn.S1() ? 0.0f : sz0Var.c;
        paint.setColor(sz0Var.a);
        paint.setAlpha((int) ((1.0f - sz0Var.k0) * (1.0f - (Math.min(0.5f, f) / 0.5f)) * paint.getAlpha()));
        canvas.save();
        float f2 = 1.0f - f;
        boolean S1 = cn.S1();
        jz0 jz0Var = sz0Var.x;
        float V1 = S1 ? cn.V1(jz0Var.getTranslationY() + cn.M(12.0f), cn.m / 2.0f, sz0Var.c) : cn.V1(jz0Var.getTranslationY(), (a.getCurrentActionBarHeight() / 2.0f) + cn.m, f) + cn.M(12.0f);
        canvas.scale(f2, f2, getWidth() / 2.0f, V1);
        canvas.drawLine((getWidth() / 2.0f) - cn.M(16.0f), V1, (getWidth() / 2.0f) + cn.M(16.0f), V1, paint);
        canvas.restore();
        drawable.setAlpha((int) (pz0Var.getAlpha() * 255.0f));
        float translationY = pz0Var.getTranslationY() + pz0Var.getY() + pz0Var.getHeight();
        drawable.setBounds(rect.left, (int) translationY, getWidth() - rect.right, (int) (translationY + drawable.getIntrinsicHeight()));
        drawable.draw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z;
        sz0 sz0Var = this.e0;
        if (view != sz0Var.x || !sz0Var.m0 || sz0Var.o0 <= 0 || sz0Var.n0 <= 0) {
            z = false;
        } else {
            canvas.save();
            canvas.clipRect(view.getX(), view.getY(), view.getX() + cn.Y1(sz0Var.l0, sz0Var.n0, view.getWidth()), view.getY() + cn.Y1(sz0Var.l0, sz0Var.o0, view.getHeight()));
            z = true;
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        if (z) {
            canvas.restore();
        }
        return drawChild;
    }

    @Override // b11
    public RectF getRect() {
        jz0 jz0Var = this.e0.x;
        float left = jz0Var.getLeft();
        float translationY = jz0Var.getTranslationY() + cn.M(24.0f);
        float right = jz0Var.getRight();
        float height = getHeight();
        RectF rectF = this.c0;
        rectF.set(left, translationY, right, height);
        return rectF;
    }

    @Override // i6b, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setTag(R.id.bulletin_delegate_tag, new f10((byte) 2));
    }

    @Override // i6b, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(R.id.bulletin_delegate_tag, null);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        sz0 sz0Var = this.e0;
        Paint paint = sz0Var.Y;
        Paint paint2 = sz0Var.U;
        jz0 jz0Var = sz0Var.x;
        if (this.b0) {
            return;
        }
        super.onDraw(canvas);
        if (sz0Var.x0.getVisibility() != 0) {
            canvas.save();
            r01 r01Var = sz0Var.w;
            if (r01Var != null) {
                int width = getWidth();
                getHeight();
                canvas2 = canvas;
                r01Var.a(canvas2, false, false, width, 1.0f - sz0Var.k0);
            } else {
                canvas2 = canvas;
            }
            if (!sz0Var.a0) {
                int u0 = l8c.u0(l8c.X5, sz0Var.J);
                paint2.setColor(u0);
                sz0Var.H.setFlickerViewColor(u0);
                cy cyVar = sz0Var.c1;
                if (cyVar != null) {
                    cyVar.b(cn.B(paint2.getColor()) <= 0.721f, false);
                    sz0Var.c1.setBackgroundColor(paint2.getColor());
                }
            }
            RectF rectF = cn.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas2.drawRect(rectF, sz0Var.T);
            v01 v01Var = sz0Var.s;
            int i = v01Var != null ? (int) v01Var.K : 0;
            paint.setColor(sz0Var.V);
            float M = cn.M(16.0f) * (cn.S1() ? 1.0f : 1.0f - sz0Var.c);
            rectF.set(cn.Y1(sz0Var.k0, jz0Var.getLeft(), 0), cn.V1(jz0Var.getTranslationY(), 0.0f, sz0Var.c), jz0Var.getRight(), jz0Var.getTranslationY() + cn.M(24.0f) + M);
            canvas2.drawRoundRect(rectF, M, M, paint);
            rectF.set(cn.Y1(sz0Var.k0, jz0Var.getLeft(), 0), jz0Var.getTranslationY() + cn.M(24.0f), cn.Y1(sz0Var.k0, jz0Var.getRight(), getWidth()), getHeight() - i);
            canvas2.drawRect(rectF, paint2);
            canvas2.restore();
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        sz0 sz0Var = this.e0;
        jz0 jz0Var = sz0Var.x;
        if (motionEvent.getAction() != 0 || (motionEvent.getY() > cn.V1(jz0Var.getTranslationY() + cn.M(24.0f), 0.0f, sz0Var.c) && motionEvent.getX() <= jz0Var.getRight() && motionEvent.getX() >= jz0Var.getLeft())) {
            return super.onTouchEvent(motionEvent);
        }
        sz0Var.m(true);
        return true;
    }

    @Override // b11
    public void setDrawingFromOverlay(boolean z) {
        if (this.b0 != z) {
            this.b0 = z;
            invalidate();
            sz0 sz0Var = this.e0;
            sz0Var.L();
            LaunchActivity launchActivity = LaunchActivity.O1;
            if (launchActivity == null || !sz0Var.i0) {
                return;
            }
            launchActivity.E0(sz0Var.W);
        }
    }

    @Override // i6b, e8c
    public final void updateColors() {
        int u0;
        sz0 sz0Var = this.e0;
        Paint paint = sz0Var.U;
        rz0 rz0Var = sz0Var.f;
        pz0 pz0Var = sz0Var.b0;
        h8c h8cVar = sz0Var.J;
        if (pz0Var == null || rz0Var == null) {
            return;
        }
        try {
            if (sz0Var.H == null || paint == null) {
                return;
            }
            if (!sz0Var.Z) {
                int i = sz0Var.z0;
                if (i < 0) {
                    i = l8c.X5;
                }
                int u02 = l8c.u0(i, h8cVar);
                int i2 = sz0Var.V;
                if (u02 != i2) {
                    sz0Var.V = u02;
                    if ((pz0Var.getBackground() instanceof ColorDrawable) && ((ColorDrawable) pz0Var.getBackground()).getColor() == i2) {
                        pz0Var.setBackgroundColor(sz0Var.V);
                    }
                }
            }
            if (sz0Var.M0 && sz0Var.q0 != null && (u0 = l8c.u0(l8c.U6, h8cVar)) != sz0Var.W) {
                sz0Var.D(u0, false);
                sz0Var.M0 = true;
            }
            if (sz0Var.a == sz0Var.b) {
                int v0 = l8c.v0(null, l8c.rj, false);
                sz0Var.b = v0;
                sz0Var.a = v0;
            }
            int color = paint.getColor();
            if (!sz0Var.Z) {
                color = (((((((((((color * 31) + l8c.u0(l8c.A6, h8cVar)) * 31) + l8c.u0(l8c.o8, h8cVar)) * 31) + l8c.u0(l8c.A8, h8cVar)) * 31) + l8c.u0(l8c.y8, h8cVar)) * 31) + l8c.u0(l8c.z8, h8cVar)) * 31) + l8c.u0(l8c.C5, h8cVar);
            }
            if (!sz0Var.N0 || color != sz0Var.O0) {
                sz0Var.N0 = true;
                sz0Var.O0 = color;
                sz0Var.F();
            }
            sz0Var.J();
            rz0Var.invalidate();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // b11
    public final float y(Canvas canvas, RectF rectF, float f, RectF rectF2, float f2) {
        sz0 sz0Var = this.e0;
        jz0 jz0Var = sz0Var.x;
        float left = jz0Var.getLeft();
        float translationY = jz0Var.getTranslationY() + cn.M(24.0f);
        float right = jz0Var.getRight();
        float height = getHeight();
        RectF rectF3 = this.c0;
        rectF3.set(left, translationY, right, height);
        cn.e2(f, rectF3, rectF, rectF2);
        canvas.save();
        this.d0.rewind();
        float V1 = cn.V1(cn.M(16.0f) * (cn.S1() ? 1.0f : 1.0f - sz0Var.c), cn.M(18.0f), f);
        this.d0.addRoundRect(rectF2, V1, V1, Path.Direction.CW);
        canvas.clipPath(this.d0);
        canvas.drawPaint(sz0Var.U);
        if (jz0Var != null) {
            canvas.save();
            canvas.translate(rectF2.left, (f * cn.M(51.0f)) + Math.max(jz0Var.getY(), rectF2.top));
            jz0Var.draw(canvas);
            canvas.restore();
        }
        canvas.restore();
        return V1;
    }
}
