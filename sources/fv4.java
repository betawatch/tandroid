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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class fv4 extends FrameLayout implements c6c {
    public float H;
    public boolean I;
    public ValueAnimator J;
    public ql2 K;
    public int L;
    public boolean M;
    public Paint a;
    public jo b;
    public jo c;
    public float d;
    public hn e;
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
            ofFloat.addUpdateListener(new dv4(this, (byte) 2));
            this.s.addListener(new ro4((byte) 1, this, z));
            this.s.setDuration(320L);
            this.s.setInterpolator(i83.h);
            this.s.start();
        }
    }

    public final void b(CharSequence charSequence, boolean z) {
        jo joVar = this.b;
        if (z) {
            joVar.a();
        }
        joVar.t(charSequence, z, true);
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
        jo joVar = this.c;
        jo joVar2 = this.b;
        this.f.draw(canvas);
        if (this.n > 0.0f) {
            if (this.K == null) {
                this.K = new ql2(joVar2.a.getColor());
            }
            int M = (int) ((1.0f - this.n) * cm.M(24.0f));
            this.K.setBounds(0, M, getWidth(), getHeight() + M);
            this.K.setAlpha((int) (this.n * 255.0f));
            this.K.draw(canvas);
            invalidate();
        }
        float f = this.n;
        if (f < 1.0f) {
            if (f != 0.0f) {
                canvas.save();
                canvas.translate(0.0f, (int) (this.n * cm.M(-24.0f)));
                canvas.scale(1.0f, 1.0f - (this.n * 0.4f));
                z = true;
            } else {
                z = false;
            }
            float c = joVar2.c();
            float e = this.e.e(false, this.d);
            float c2 = ((joVar.c() + cm.M(15.66f)) * e) + c;
            Rect rect = cm.Q;
            rect.set((int) (((getMeasuredWidth() - c2) - getWidth()) / 2.0f), (int) (((getMeasuredHeight() - joVar2.e) / 2.0f) - cm.M(1.0f)), (int) nk4.x(getMeasuredWidth() - c2, getWidth(), 2.0f, c), (int) (((getMeasuredHeight() + joVar2.e) / 2.0f) - cm.M(1.0f)));
            joVar2.C = (int) (cm.U1(0.5f, 1.0f, this.H) * (1.0f - this.n) * 255.0f);
            joVar2.setBounds(rect);
            joVar2.draw(canvas);
            rect.set((int) (fr1.x(getMeasuredWidth(), c2, 2.0f, c) + cm.M(5.0f)), (int) ((getMeasuredHeight() - cm.M(18.0f)) / 2.0f), (int) (Math.max(cm.M(9.0f), joVar.c()) + fr1.x(getMeasuredWidth(), c2, 2.0f, c) + cm.M(13.0f)), (int) ((cm.M(18.0f) + getMeasuredHeight()) / 2.0f));
            RectF rectF = cm.P;
            rectF.set(rect);
            if (this.w != 1.0f) {
                canvas.save();
                float f2 = this.w;
                canvas.scale(f2, f2, rect.centerX(), rect.centerY());
            }
            paint.setAlpha((int) ((1.0f - this.n) * 255.0f * e * e));
            canvas.drawRoundRect(rectF, cm.M(10.0f), cm.M(10.0f), paint);
            rect.offset(-cm.M(0.3f), -cm.M(0.4f));
            joVar.C = (int) nk4.h(1.0f, this.n, 255.0f, e);
            joVar.setBounds(rect);
            joVar.draw(canvas);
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
        sb.append(this.y > 0 ? ", ".concat(on6.G(this.y, "Chats", new Object[0])) : "");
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
            ofFloat.addUpdateListener(new dv4(this, (byte) 0));
            this.J.addListener(new ev4());
            this.J.start();
        }
    }

    @Override // c6c
    public final void updateColors() {
        ShapeDrawable shapeDrawable = this.h;
        jo joVar = this.b;
        Paint paint = this.a;
        if (paint == null || joVar == null) {
            return;
        }
        int i = j6c.xi;
        int v0 = j6c.v0(null, i, false);
        if (v0 != this.L || this.M != j6c.I.o()) {
            this.L = v0;
            this.M = j6c.I.o();
            View view = this.f;
            if (view != null) {
                view.setBackground(b6c.d(0, b6c.b(v0), 8.0f));
            }
            if (shapeDrawable != null) {
                shapeDrawable.getPaint().setColor(v0);
                shapeDrawable.invalidateSelf();
            }
        }
        int i2 = j6c.Bi;
        paint.setColor(j6c.v0(null, i2, false));
        joVar.u(j6c.v0(null, i2, false));
        try {
            jo joVar2 = this.c;
            if (joVar2 != null) {
                joVar2.u(j6c.v0(null, i, false));
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
        invalidate();
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.b == drawable || this.c == drawable || super.verifyDrawable(drawable);
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
