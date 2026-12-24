// default package

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.HashSet;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ir4 extends FrameLayout implements h0c {
    public float E;
    public boolean F;
    public ValueAnimator G;
    public nk2 H;
    public int I;
    public boolean J;
    public Paint a;
    public io b;
    public io c;
    public float d;
    public gn e;
    public View f;
    public ShapeDrawable h;
    public float n;
    public boolean r;
    public ValueAnimator s;
    public float w;
    public ValueAnimator x;
    public int y;

    public final void a(boolean z) {
        if (this.r != z) {
            ValueAnimator valueAnimator = this.s;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.s = null;
            }
            float f = this.n;
            this.r = z;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
            this.s = ofFloat;
            ofFloat.addUpdateListener(new gr4(this, (byte) 2));
            this.s.addListener(new xk4((byte) 1, this, z));
            this.s.setDuration(320L);
            this.s.setInterpolator(a73.h);
            this.s.start();
        }
    }

    public final void b(CharSequence charSequence, boolean z) {
        io ioVar = this.b;
        if (z) {
            ioVar.a();
        }
        ioVar.t(charSequence, z, true);
        invalidate();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        boolean z;
        Paint paint = this.a;
        io ioVar = this.c;
        io ioVar2 = this.b;
        this.f.draw(canvas);
        if (this.n > 0.0f) {
            if (this.H == null) {
                this.H = new nk2(ioVar2.a.getColor());
            }
            int M = (int) ((1.0f - this.n) * bm.M(24.0f));
            this.H.setBounds(0, M, getWidth(), getHeight() + M);
            this.H.setAlpha((int) (this.n * 255.0f));
            this.H.draw(canvas);
            invalidate();
        }
        float f = this.n;
        if (f < 1.0f) {
            if (f != 0.0f) {
                canvas.save();
                canvas.translate(0.0f, (int) (this.n * bm.M(-24.0f)));
                canvas.scale(1.0f, 1.0f - (this.n * 0.4f));
                z = true;
            } else {
                z = false;
            }
            float c = ioVar2.c();
            float f2 = this.e.f(false, this.d);
            float c2 = ((ioVar.c() + bm.M(15.66f)) * f2) + c;
            Rect rect = bm.Q;
            rect.set((int) (((getMeasuredWidth() - c2) - getWidth()) / 2.0f), (int) (((getMeasuredHeight() - ioVar2.e) / 2.0f) - bm.M(1.0f)), (int) ho4.w(getMeasuredWidth() - c2, getWidth(), 2.0f, c), (int) (((getMeasuredHeight() + ioVar2.e) / 2.0f) - bm.M(1.0f)));
            ioVar2.C = (int) (bm.V1(0.5f, 1.0f, this.E) * (1.0f - this.n) * 255.0f);
            ioVar2.setBounds(rect);
            ioVar2.draw(canvas);
            rect.set((int) (xr1.y(getMeasuredWidth(), c2, 2.0f, c) + bm.M(5.0f)), (int) ((getMeasuredHeight() - bm.M(18.0f)) / 2.0f), (int) (Math.max(bm.M(9.0f), ioVar.c()) + xr1.y(getMeasuredWidth(), c2, 2.0f, c) + bm.M(13.0f)), (int) ((bm.M(18.0f) + getMeasuredHeight()) / 2.0f));
            RectF rectF = bm.P;
            rectF.set(rect);
            if (this.w != 1.0f) {
                canvas.save();
                float f3 = this.w;
                canvas.scale(f3, f3, rect.centerX(), rect.centerY());
            }
            paint.setAlpha((int) ((1.0f - this.n) * 255.0f * f2 * f2));
            canvas.drawRoundRect(rectF, bm.M(10.0f), bm.M(10.0f), paint);
            rect.offset(-bm.M(0.3f), -bm.M(0.4f));
            ioVar.C = (int) ho4.f(1.0f, this.n, 255.0f, f2);
            ioVar.setBounds(rect);
            ioVar.draw(canvas);
            if (this.w != 1.0f) {
                canvas.restore();
            }
            if (z) {
                canvas.restore();
            }
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Button");
        StringBuilder sb = new StringBuilder();
        sb.append((Object) this.b.i);
        sb.append(this.y > 0 ? ", ".concat(wi6.G(this.y, "Chats", new Object[0])) : "");
        accessibilityNodeInfo.setContentDescription(sb.toString());
    }

    @Override // android.view.View
    public final void setEnabled(boolean z) {
        if (this.F != z) {
            ValueAnimator valueAnimator = this.G;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.G = null;
            }
            float f = this.E;
            this.F = z;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
            this.G = ofFloat;
            ofFloat.addUpdateListener(new gr4(this, (byte) 0));
            this.G.addListener(new hr4());
            this.G.start();
        }
    }

    @Override // h0c
    public final void updateColors() {
        ShapeDrawable shapeDrawable = this.h;
        io ioVar = this.b;
        Paint paint = this.a;
        if (paint == null || ioVar == null) {
            return;
        }
        int i = p0c.xi;
        int v0 = p0c.v0(null, i, false);
        if (v0 != this.I || this.J != p0c.I.o()) {
            this.I = v0;
            this.J = p0c.I.o();
            View view = this.f;
            if (view != null) {
                view.setBackground(g0c.d(0, g0c.b(v0), 8.0f));
            }
            if (shapeDrawable != null) {
                shapeDrawable.getPaint().setColor(v0);
                shapeDrawable.invalidateSelf();
            }
        }
        int i2 = p0c.Bi;
        paint.setColor(p0c.v0(null, i2, false));
        ioVar.u(p0c.v0(null, i2, false));
        try {
            io ioVar2 = this.c;
            if (ioVar2 != null) {
                ioVar2.u(p0c.v0(null, i, false));
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
        invalidate();
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.b == drawable || this.c == drawable || super.verifyDrawable(drawable);
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
    }
}
