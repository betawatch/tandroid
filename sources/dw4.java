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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class dw4 extends FrameLayout implements hrd {
    public float H;
    public boolean I;
    public ValueAnimator J;
    public lm2 K;
    public int L;
    public boolean M;
    public Paint a;
    public hp b;
    public hp c;
    public float d;
    public go e;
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
            ofFloat.addUpdateListener(new bw4(this, (byte) 2));
            this.s.addListener(new pp4((byte) 1, this, z));
            this.s.setDuration(320L);
            this.s.setInterpolator(d93.h);
            this.s.start();
        }
    }

    public final void b(CharSequence charSequence, boolean z) {
        hp hpVar = this.b;
        if (z) {
            hpVar.a();
        }
        hpVar.t(charSequence, z, true);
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
        hp hpVar = this.c;
        hp hpVar2 = this.b;
        this.f.draw(canvas);
        if (this.n > 0.0f) {
            if (this.K == null) {
                this.K = new lm2(hpVar2.a.getColor());
            }
            int M = (int) ((1.0f - this.n) * an.M(24.0f));
            this.K.setBounds(0, M, getWidth(), getHeight() + M);
            this.K.setAlpha((int) (this.n * 255.0f));
            this.K.draw(canvas);
            invalidate();
        }
        float f = this.n;
        if (f < 1.0f) {
            if (f != 0.0f) {
                canvas.save();
                canvas.translate(0.0f, (int) (this.n * an.M(-24.0f)));
                canvas.scale(1.0f, 1.0f - (this.n * 0.4f));
                z = true;
            } else {
                z = false;
            }
            float c = hpVar2.c();
            float f2 = this.e.f(false, this.d);
            float c2 = ((hpVar.c() + an.M(15.66f)) * f2) + c;
            Rect rect = an.Q;
            rect.set((int) (((getMeasuredWidth() - c2) - getWidth()) / 2.0f), (int) (((getMeasuredHeight() - hpVar2.e) / 2.0f) - an.M(1.0f)), (int) kl4.x(getMeasuredWidth() - c2, getWidth(), 2.0f, c), (int) (((getMeasuredHeight() + hpVar2.e) / 2.0f) - an.M(1.0f)));
            hpVar2.C = (int) (an.V1(0.5f, 1.0f, this.H) * (1.0f - this.n) * 255.0f);
            hpVar2.setBounds(rect);
            hpVar2.draw(canvas);
            rect.set((int) (xr1.x(getMeasuredWidth(), c2, 2.0f, c) + an.M(5.0f)), (int) ((getMeasuredHeight() - an.M(18.0f)) / 2.0f), (int) (Math.max(an.M(9.0f), hpVar.c()) + xr1.x(getMeasuredWidth(), c2, 2.0f, c) + an.M(13.0f)), (int) ((an.M(18.0f) + getMeasuredHeight()) / 2.0f));
            RectF rectF = an.P;
            rectF.set(rect);
            if (this.w != 1.0f) {
                canvas.save();
                float f3 = this.w;
                canvas.scale(f3, f3, rect.centerX(), rect.centerY());
            }
            paint.setAlpha((int) ((1.0f - this.n) * 255.0f * f2 * f2));
            canvas.drawRoundRect(rectF, an.M(10.0f), an.M(10.0f), paint);
            rect.offset(-an.M(0.3f), -an.M(0.4f));
            hpVar.C = (int) kl4.h(1.0f, this.n, 255.0f, f2);
            hpVar.setBounds(rect);
            hpVar.draw(canvas);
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
        sb.append(this.y > 0 ? ", ".concat(qo6.G(this.y, "Chats", new Object[0])) : "");
        accessibilityNodeInfo.setContentDescription(sb.toString());
    }

    @Override // android.view.View
    public final void setEnabled(boolean z) {
        if (this.I != z) {
            ValueAnimator valueAnimator = this.J;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.J = null;
            }
            float f = this.H;
            this.I = z;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
            this.J = ofFloat;
            ofFloat.addUpdateListener(new bw4(this, (byte) 0));
            this.J.addListener(new cw4());
            this.J.start();
        }
    }

    @Override // hrd
    public final void updateColors() {
        ShapeDrawable shapeDrawable = this.h;
        hp hpVar = this.b;
        Paint paint = this.a;
        if (paint == null || hpVar == null) {
            return;
        }
        int i = ord.xi;
        int v0 = ord.v0(null, i, false);
        if (v0 != this.L || this.M != ord.I.o()) {
            this.L = v0;
            this.M = ord.I.o();
            View view = this.f;
            if (view != null) {
                view.setBackground(grd.d(0, grd.b(v0), 8.0f));
            }
            if (shapeDrawable != null) {
                shapeDrawable.getPaint().setColor(v0);
                shapeDrawable.invalidateSelf();
            }
        }
        int i2 = ord.Bi;
        paint.setColor(ord.v0(null, i2, false));
        hpVar.u(ord.v0(null, i2, false));
        try {
            hp hpVar2 = this.c;
            if (hpVar2 != null) {
                hpVar2.u(ord.v0(null, i, false));
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
        invalidate();
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.b == drawable || this.c == drawable || super.verifyDrawable(drawable);
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
    }
}
