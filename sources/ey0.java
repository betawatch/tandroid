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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class ey0 extends pwa implements nz0 {
    public final Paint U;
    public boolean V;
    public final RectF W;
    private final Path a0;
    public final /* synthetic */ fy0 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ey0(fy0 fy0Var, Context context) {
        super(context, null);
        this.b0 = fy0Var;
        setClipChildren(false);
        setClipToPadding(false);
        setWillNotDraw(false);
        this.U = new Paint(1);
        this.W = new RectF();
        this.a0 = new Path();
    }

    @Override // pwa, zxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(gyb.X5));
        hashSet.add(Integer.valueOf(gyb.U6));
        hashSet.add(Integer.valueOf(gyb.A6));
        hashSet.add(Integer.valueOf(gyb.o8));
        hashSet.add(Integer.valueOf(gyb.A8));
        hashSet.add(Integer.valueOf(gyb.y8));
        hashSet.add(Integer.valueOf(gyb.z8));
        hashSet.add(Integer.valueOf(gyb.C5));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        Paint paint;
        fy0 fy0Var = this.b0;
        w78 w78Var = fy0Var.u0;
        Rect rect = fy0Var.n;
        Rect rect2 = fy0Var.h;
        if (this.V) {
            return;
        }
        int visibility = w78Var.getVisibility();
        Paint paint2 = this.U;
        if (visibility != 0) {
            float f = fy0Var.h0;
            if (f < 1.0f && f > 0.0f) {
                paint2.setColor(gyb.p1(fy0Var.S0, fy0Var.T));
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
        if (fy0Var.w == null || bm.R1()) {
            z = false;
        } else {
            canvas.save();
            canvas.translate((1.0f - fy0Var.h0) * rect.left, 0.0f);
            dz0 dz0Var = fy0Var.w;
            int X1 = bm.X1(fy0Var.h0, (getWidth() - rect.left) - rect.right, getWidth());
            getHeight();
            dz0Var.a(canvas, true, false, X1, 1.0f - fy0Var.h0);
            canvas.translate((1.0f - fy0Var.h0) * (-rect.left), 0.0f);
            z = true;
        }
        super.dispatchDraw(canvas);
        if (z) {
            canvas.restore();
        }
        if (w78Var.getVisibility() != 0) {
            paint2.setColor(gyb.p1(fy0Var.S0, fy0Var.T));
            int i2 = rect2.left;
            if (i2 > 0) {
                paint = paint2;
                canvas.drawRect(0.0f, 0.0f, (1.0f - fy0Var.h0) * i2, getHeight(), paint);
            } else {
                paint = paint2;
            }
            if (rect2.top > 0) {
                canvas.drawRect(0.0f, 0.0f, getWidth(), (1.0f - fy0Var.h0) * rect2.top, paint);
            }
            if (rect2.bottom > 0) {
                float height = getHeight();
                float f2 = rect2.bottom;
                by0 by0Var = fy0Var.n0;
                canvas.drawRect(0.0f, height - (f2 * ((by0Var == null || by0Var.getTotalHeight() <= 0) ? 1.0f - fy0Var.h0 : 1.0f)), getWidth(), getHeight(), paint);
            }
            if (rect2.right > 0) {
                canvas.drawRect(g37.z(1.0f, fy0Var.h0, rect2.right, getWidth()), 0.0f, getWidth(), getHeight(), paint);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        fy0 fy0Var = this.b0;
        Rect rect = fy0Var.n;
        LaunchActivity launchActivity = LaunchActivity.I1;
        hz0 O = launchActivity != null ? launchActivity.O() : null;
        if (O != null && rect != null) {
            int i = (int) ((1.0f - fy0Var.h0) * ((int) O.H));
            if (motionEvent.getY() >= (getHeight() - rect.bottom) - i && motionEvent.getY() <= getHeight() - rect.bottom && !bm.R1()) {
                return O.j(motionEvent.getX(), motionEvent.getY() - ((getHeight() - rect.bottom) - i), motionEvent.getAction());
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        fy0 fy0Var = this.b0;
        Rect rect = fy0Var.n;
        Paint paint = fy0Var.P;
        cy0 cy0Var = fy0Var.Y;
        Drawable drawable = fy0Var.a0;
        if (this.V) {
            return;
        }
        super.draw(canvas);
        float f = bm.R1() ? 0.0f : fy0Var.c;
        paint.setColor(fy0Var.a);
        paint.setAlpha((int) ((1.0f - fy0Var.h0) * (1.0f - (Math.min(0.5f, f) / 0.5f)) * paint.getAlpha()));
        canvas.save();
        float f2 = 1.0f - f;
        boolean R1 = bm.R1();
        wx0 wx0Var = fy0Var.x;
        float U1 = R1 ? bm.U1(wx0Var.getTranslationY() + bm.M(12.0f), bm.m / 2.0f, fy0Var.c) : bm.U1(wx0Var.getTranslationY(), (a.getCurrentActionBarHeight() / 2.0f) + bm.m, f) + bm.M(12.0f);
        canvas.scale(f2, f2, getWidth() / 2.0f, U1);
        canvas.drawLine((getWidth() / 2.0f) - bm.M(16.0f), U1, (getWidth() / 2.0f) + bm.M(16.0f), U1, paint);
        canvas.restore();
        drawable.setAlpha((int) (cy0Var.getAlpha() * 255.0f));
        float translationY = cy0Var.getTranslationY() + cy0Var.getY() + cy0Var.getHeight();
        drawable.setBounds(rect.left, (int) translationY, getWidth() - rect.right, (int) (translationY + drawable.getIntrinsicHeight()));
        drawable.draw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z;
        fy0 fy0Var = this.b0;
        if (view != fy0Var.x || !fy0Var.j0 || fy0Var.l0 <= 0 || fy0Var.k0 <= 0) {
            z = false;
        } else {
            canvas.save();
            canvas.clipRect(view.getX(), view.getY(), view.getX() + bm.X1(fy0Var.i0, fy0Var.k0, view.getWidth()), view.getY() + bm.X1(fy0Var.i0, fy0Var.l0, view.getHeight()));
            z = true;
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        if (z) {
            canvas.restore();
        }
        return drawChild;
    }

    @Override // nz0
    public RectF getRect() {
        wx0 wx0Var = this.b0.x;
        float left = wx0Var.getLeft();
        float translationY = wx0Var.getTranslationY() + bm.M(24.0f);
        float right = wx0Var.getRight();
        float height = getHeight();
        RectF rectF = this.W;
        rectF.set(left, translationY, right, height);
        return rectF;
    }

    @Override // pwa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setTag(R.id.bulletin_delegate_tag, new zz((byte) 2));
    }

    @Override // pwa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(R.id.bulletin_delegate_tag, null);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        fy0 fy0Var = this.b0;
        Paint paint = fy0Var.V;
        Paint paint2 = fy0Var.R;
        wx0 wx0Var = fy0Var.x;
        if (this.V) {
            return;
        }
        super.onDraw(canvas);
        if (fy0Var.u0.getVisibility() != 0) {
            canvas.save();
            dz0 dz0Var = fy0Var.w;
            if (dz0Var != null) {
                int width = getWidth();
                getHeight();
                canvas2 = canvas;
                dz0Var.a(canvas2, false, false, width, 1.0f - fy0Var.h0);
            } else {
                canvas2 = canvas;
            }
            if (!fy0Var.X) {
                int u0 = gyb.u0(gyb.X5, fy0Var.G);
                paint2.setColor(u0);
                fy0Var.E.setFlickerViewColor(u0);
                zw zwVar = fy0Var.Z0;
                if (zwVar != null) {
                    zwVar.b(bm.B(paint2.getColor()) <= 0.721f, false);
                    fy0Var.Z0.setBackgroundColor(paint2.getColor());
                }
            }
            RectF rectF = bm.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas2.drawRect(rectF, fy0Var.Q);
            hz0 hz0Var = fy0Var.s;
            int i = hz0Var != null ? (int) hz0Var.H : 0;
            paint.setColor(fy0Var.S);
            float M = bm.M(16.0f) * (bm.R1() ? 1.0f : 1.0f - fy0Var.c);
            rectF.set(bm.X1(fy0Var.h0, wx0Var.getLeft(), 0), bm.U1(wx0Var.getTranslationY(), 0.0f, fy0Var.c), wx0Var.getRight(), wx0Var.getTranslationY() + bm.M(24.0f) + M);
            canvas2.drawRoundRect(rectF, M, M, paint);
            rectF.set(bm.X1(fy0Var.h0, wx0Var.getLeft(), 0), wx0Var.getTranslationY() + bm.M(24.0f), bm.X1(fy0Var.h0, wx0Var.getRight(), getWidth()), getHeight() - i);
            canvas2.drawRect(rectF, paint2);
            canvas2.restore();
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        fy0 fy0Var = this.b0;
        wx0 wx0Var = fy0Var.x;
        if (motionEvent.getAction() != 0 || (motionEvent.getY() > bm.U1(wx0Var.getTranslationY() + bm.M(24.0f), 0.0f, fy0Var.c) && motionEvent.getX() <= wx0Var.getRight() && motionEvent.getX() >= wx0Var.getLeft())) {
            return super.onTouchEvent(motionEvent);
        }
        fy0Var.m(true);
        return true;
    }

    @Override // nz0
    public void setDrawingFromOverlay(boolean z) {
        if (this.V != z) {
            this.V = z;
            invalidate();
            fy0 fy0Var = this.b0;
            fy0Var.L();
            LaunchActivity launchActivity = LaunchActivity.I1;
            if (launchActivity == null || !fy0Var.f0) {
                return;
            }
            launchActivity.D0(fy0Var.T);
        }
    }

    @Override // pwa, zxb
    public final void updateColors() {
        int u0;
        fy0 fy0Var = this.b0;
        Paint paint = fy0Var.R;
        ey0 ey0Var = fy0Var.f;
        cy0 cy0Var = fy0Var.Y;
        cyb cybVar = fy0Var.G;
        if (cy0Var == null || ey0Var == null) {
            return;
        }
        try {
            if (fy0Var.E == null || paint == null) {
                return;
            }
            if (!fy0Var.W) {
                int i = fy0Var.w0;
                if (i < 0) {
                    i = gyb.X5;
                }
                int u02 = gyb.u0(i, cybVar);
                int i2 = fy0Var.S;
                if (u02 != i2) {
                    fy0Var.S = u02;
                    if ((cy0Var.getBackground() instanceof ColorDrawable) && ((ColorDrawable) cy0Var.getBackground()).getColor() == i2) {
                        cy0Var.setBackgroundColor(fy0Var.S);
                    }
                }
            }
            if (fy0Var.J0 && fy0Var.n0 != null && (u0 = gyb.u0(gyb.U6, cybVar)) != fy0Var.T) {
                fy0Var.D(u0, false);
                fy0Var.J0 = true;
            }
            if (fy0Var.a == fy0Var.b) {
                int v0 = gyb.v0(null, gyb.rj, false);
                fy0Var.b = v0;
                fy0Var.a = v0;
            }
            int color = paint.getColor();
            if (!fy0Var.W) {
                color = (((((((((((color * 31) + gyb.u0(gyb.A6, cybVar)) * 31) + gyb.u0(gyb.o8, cybVar)) * 31) + gyb.u0(gyb.A8, cybVar)) * 31) + gyb.u0(gyb.y8, cybVar)) * 31) + gyb.u0(gyb.z8, cybVar)) * 31) + gyb.u0(gyb.C5, cybVar);
            }
            if (!fy0Var.K0 || color != fy0Var.L0) {
                fy0Var.K0 = true;
                fy0Var.L0 = color;
                fy0Var.F();
            }
            fy0Var.J();
            ey0Var.invalidate();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // nz0
    public final float y(Canvas canvas, RectF rectF, float f, RectF rectF2, float f2) {
        fy0 fy0Var = this.b0;
        wx0 wx0Var = fy0Var.x;
        float left = wx0Var.getLeft();
        float translationY = wx0Var.getTranslationY() + bm.M(24.0f);
        float right = wx0Var.getRight();
        float height = getHeight();
        RectF rectF3 = this.W;
        rectF3.set(left, translationY, right, height);
        bm.d2(f, rectF3, rectF, rectF2);
        canvas.save();
        this.a0.rewind();
        float U1 = bm.U1(bm.M(16.0f) * (bm.R1() ? 1.0f : 1.0f - fy0Var.c), bm.M(18.0f), f);
        this.a0.addRoundRect(rectF2, U1, U1, Path.Direction.CW);
        canvas.clipPath(this.a0);
        canvas.drawPaint(fy0Var.R);
        if (wx0Var != null) {
            canvas.save();
            canvas.translate(rectF2.left, (f * bm.M(51.0f)) + Math.max(wx0Var.getY(), rectF2.top));
            wx0Var.draw(canvas);
            canvas.restore();
        }
        canvas.restore();
        return U1;
    }
}
