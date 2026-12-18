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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class dh4 extends TextView implements c6c {
    public pm a;
    public final Paint b;
    private final Path c;
    public final RectF d;
    public ValueAnimator e;
    public float f;
    public float h;
    public float n;
    public boolean r;
    public int s;
    public final /* synthetic */ ih4 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dh4(ih4 ih4Var, Context context) {
        super(context);
        this.w = ih4Var;
        this.b = new Paint(1);
        this.c = new Path();
        this.d = new RectF();
        this.h = -1.0f;
        int M = cm.M(14.0f);
        int p1 = j6c.p1(0.25f, j6c.u0(j6c.h6, ih4Var.a));
        setForeground(j6c.g0(M, M, M, M, 0, p1, p1));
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
            this.e.setInterpolator(i83.h);
            this.e.addUpdateListener(new kg4((Object) this, (byte) 3));
            this.e.start();
        }
    }

    public final void b() {
        this.r = true;
        int i = j6c.h6;
        f6c f6cVar = this.w.a;
        int f = lq2.f(this.f, j6c.u0(i, f6cVar), j6c.u0(j6c.Bi, f6cVar));
        if (getCurrentTextColor() != f) {
            setTextColor(f);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        pm pmVar = this.a;
        if (pmVar != null) {
            pmVar.a();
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
        pm pmVar = this.a;
        if (pmVar != null) {
            pmVar.b();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int i = j6c.h6;
        f6c f6cVar = this.w.a;
        int u0 = j6c.u0(i, f6cVar);
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.d;
        rectF.set(0.0f, 0.0f, width, height);
        this.c.rewind();
        Path path = this.c;
        float M = cm.M(14.0f);
        float M2 = cm.M(14.0f);
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF, M, M2, direction);
        canvas.save();
        canvas.clipPath(this.c);
        int p1 = j6c.p1(0.1f, u0);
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
            paint.setColor(j6c.u0(j6c.xi, f6cVar));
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

    @Override // c6c
    public final void updateColors() {
        try {
            if (this.r) {
                b();
            }
            int p1 = j6c.p1(0.25f, j6c.u0(j6c.h6, this.w.a));
            if (p1 != this.s) {
                this.s = p1;
                j6c.F1(getForeground(), p1, true);
            }
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.a || super.verifyDrawable(drawable);
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
