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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class oo4 extends FrameLayout implements tqb {
    public float E;
    public boolean F;
    public ValueAnimator G;
    public kj2 H;
    public int I;
    public boolean J;
    public Paint a;
    public io b;
    public io c;
    public float d;
    public mn e;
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
            ofFloat.addUpdateListener(new mo4(this, (byte) 2));
            this.s.addListener(new kg4((byte) 2, this, z));
            this.s.setDuration(320L);
            this.s.setInterpolator(r53.h);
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
                this.H = new kj2(ioVar2.a.getColor());
            }
            int L = (int) ((1.0f - this.n) * hm.L(24.0f));
            this.H.setBounds(0, L, getWidth(), getHeight() + L);
            this.H.setAlpha((int) (this.n * 255.0f));
            this.H.draw(canvas);
            invalidate();
        }
        float f = this.n;
        if (f < 1.0f) {
            if (f != 0.0f) {
                canvas.save();
                canvas.translate(0.0f, (int) (this.n * hm.L(-24.0f)));
                canvas.scale(1.0f, 1.0f - (this.n * 0.4f));
                z = true;
            } else {
                z = false;
            }
            float c = ioVar2.c();
            float e = this.e.e(false, this.d);
            float c2 = ((ioVar.c() + hm.L(15.66f)) * e) + c;
            Rect rect = hm.Q;
            rect.set((int) (((getMeasuredWidth() - c2) - getWidth()) / 2.0f), (int) (((getMeasuredHeight() - ioVar2.e) / 2.0f) - hm.L(1.0f)), (int) te4.e(getMeasuredWidth() - c2, getWidth(), 2.0f, c), (int) (((getMeasuredHeight() + ioVar2.e) / 2.0f) - hm.L(1.0f)));
            ioVar2.C = (int) (hm.R1(0.5f, 1.0f, this.E) * (1.0f - this.n) * 255.0f);
            ioVar2.setBounds(rect);
            ioVar2.draw(canvas);
            rect.set((int) (bq1.z(getMeasuredWidth(), c2, 2.0f, c) + hm.L(5.0f)), (int) ((getMeasuredHeight() - hm.L(18.0f)) / 2.0f), (int) (Math.max(hm.L(9.0f), ioVar.c()) + bq1.z(getMeasuredWidth(), c2, 2.0f, c) + hm.L(13.0f)), (int) ((hm.L(18.0f) + getMeasuredHeight()) / 2.0f));
            RectF rectF = hm.P;
            rectF.set(rect);
            if (this.w != 1.0f) {
                canvas.save();
                float f2 = this.w;
                canvas.scale(f2, f2, rect.centerX(), rect.centerY());
            }
            paint.setAlpha((int) ((1.0f - this.n) * 255.0f * e * e));
            canvas.drawRoundRect(rectF, hm.L(10.0f), hm.L(10.0f), paint);
            rect.offset(-hm.L(0.3f), -hm.L(0.4f));
            ioVar.C = (int) te4.z(1.0f, this.n, 255.0f, e);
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
        sb.append(this.y > 0 ? ", ".concat(nd6.G(this.y, "Chats", new Object[0])) : "");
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
            ofFloat.addUpdateListener(new mo4(this, (byte) 0));
            this.G.addListener(new no4());
            this.G.start();
        }
    }

    @Override // tqb
    public final void updateColors() {
        ShapeDrawable shapeDrawable = this.h;
        io ioVar = this.b;
        Paint paint = this.a;
        if (paint == null || ioVar == null) {
            return;
        }
        int i = brb.Fi;
        int w0 = brb.w0(null, i, false);
        if (w0 != this.I || this.J != brb.I.o()) {
            this.I = w0;
            this.J = brb.I.o();
            View view = this.f;
            if (view != null) {
                view.setBackground(sqb.d(0, sqb.b(w0), 8.0f));
            }
            if (shapeDrawable != null) {
                shapeDrawable.getPaint().setColor(w0);
                shapeDrawable.invalidateSelf();
            }
        }
        int i2 = brb.Ji;
        paint.setColor(brb.w0(null, i2, false));
        ioVar.u(brb.w0(null, i2, false));
        try {
            io ioVar2 = this.c;
            if (ioVar2 != null) {
                ioVar2.u(brb.w0(null, i, false));
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
        invalidate();
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.b == drawable || this.c == drawable || super.verifyDrawable(drawable);
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
