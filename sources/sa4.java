// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import java.util.HashSet;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class sa4 extends TextView implements tqb {
    public um a;
    public final Paint b;
    private final Path c;
    public final RectF d;
    public ValueAnimator e;
    public float f;
    public float h;
    public float n;
    public boolean r;
    public int s;
    public final /* synthetic */ ta4 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sa4(ta4 ta4Var, Context context) {
        super(context);
        this.w = ta4Var;
        this.b = new Paint(1);
        this.c = new Path();
        this.d = new RectF();
        this.h = -1.0f;
        int L = hm.L(14.0f);
        int p1 = brb.p1(0.25f, brb.v0(brb.n6, ta4Var.a));
        setForeground(brb.i0(L, L, L, L, 0, p1, p1));
    }

    public final void a(boolean z, boolean z2) {
        if (z2 && isSelected() == z) {
            return;
        }
        setSelected(z);
        ValueAnimator valueAnimator = this.e;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (!z2) {
            this.f = z ? 1.0f : 0.0f;
            b();
            invalidate();
        } else {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.f, z ? 1.0f : 0.0f);
            this.e = ofFloat;
            ofFloat.setDuration(280L);
            this.e.setInterpolator(r53.h);
            this.e.addUpdateListener(new ft1(this, (byte) 27));
            this.e.start();
        }
    }

    public final void b() {
        this.r = true;
        int i = brb.n6;
        wqb wqbVar = this.w.a;
        int f = co2.f(this.f, brb.v0(i, wqbVar), brb.v0(brb.Ji, wqbVar));
        if (getCurrentTextColor() != f) {
            setTextColor(f);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        um umVar = this.a;
        if (umVar != null) {
            umVar.a();
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        ValueAnimator valueAnimator = this.e;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.f = isSelected() ? 1.0f : 0.0f;
        b();
        um umVar = this.a;
        if (umVar != null) {
            umVar.b();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int i = brb.n6;
        wqb wqbVar = this.w.a;
        int v0 = brb.v0(i, wqbVar);
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.d;
        rectF.set(0.0f, 0.0f, width, height);
        this.c.rewind();
        Path path = this.c;
        float L = hm.L(14.0f);
        float L2 = hm.L(14.0f);
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF, L, L2, direction);
        canvas.save();
        canvas.clipPath(this.c);
        int p1 = brb.p1(0.1f, v0);
        Paint paint = this.b;
        paint.setColor(p1);
        canvas.drawRect(rectF, paint);
        if (this.f > 0.0f) {
            float f = this.h;
            if (f < 0.0f) {
                f = getWidth() / 2.0f;
            }
            float height2 = this.h < 0.0f ? getHeight() / 2.0f : this.n;
            float hypot = (float) Math.hypot(Math.max(f, getWidth() - f), Math.max(height2, getHeight() - height2));
            this.c.rewind();
            this.c.addCircle(f, height2, hypot * this.f, direction);
            canvas.clipPath(this.c);
            paint.setColor(brb.v0(brb.Fi, wqbVar));
            canvas.drawRect(rectF, paint);
        }
        canvas.restore();
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.CheckBox");
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setChecked(isSelected());
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0) {
            this.h = motionEvent.getX();
            this.n = motionEvent.getY();
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // tqb
    public final void updateColors() {
        try {
            if (this.r) {
                b();
            }
            int p1 = brb.p1(0.25f, brb.v0(brb.n6, this.w.a));
            if (p1 != this.s) {
                this.s = p1;
                brb.F1(getForeground(), p1, true);
            }
            invalidate();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.a || super.verifyDrawable(drawable);
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
