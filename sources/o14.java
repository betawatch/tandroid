// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.SystemClock;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class o14 extends ImageView {
    public int a;
    public boolean b;
    public pn c;
    public en d;
    public x04 e;
    public float f;
    public ValueAnimator h;

    public o14(Context context) {
        super(context);
        setScaleType(ImageView.ScaleType.CENTER);
        int i = eve.c6;
        km9 W = eve.W(eve.v0(null, i, false), pm.M(2.0f), pm.M(2.0f));
        bwe M = fwe.M(i);
        setBackground(W);
        fwe.j(this, W, null, M, null);
    }

    public final void a(hw3 hw3Var, boolean z) {
        setImageDrawable(hw3Var);
        this.b = z;
    }

    public final void b(pn pnVar, int i) {
        this.c = pnVar;
        en enVar = null;
        if (pnVar != null) {
            if (pnVar.standard) {
                i = 8;
            } else {
                int i2 = pnVar.cacheType;
                if (i2 >= 0) {
                    i = i2;
                }
            }
            dsb dsbVar = pnVar.document;
            int i3 = yhf.w0;
            enVar = dsbVar != null ? en.l(i3, i, dsbVar) : en.m(i3, pnVar.documentId, null, i);
        }
        en enVar2 = this.d;
        if (enVar2 == enVar) {
            return;
        }
        if (enVar2 != null && isAttachedToWindow()) {
            this.d.o(this);
        }
        this.d = enVar;
        if (enVar != null && isAttachedToWindow()) {
            this.d.b(this);
        }
        invalidate();
    }

    public pn getSpan() {
        return this.c;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        en enVar = this.d;
        if (enVar != null) {
            enVar.b(this);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        en enVar = this.d;
        if (enVar != null) {
            enVar.o(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x015a  */
    @Override // android.widget.ImageView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        long j;
        if (isPressed()) {
            float f3 = this.f;
            if (f3 != 1.0f) {
                float min = (Math.min(40.0f, 1000.0f / pm.r) / 100.0f) + f3;
                this.f = min;
                this.f = Utilities.i(min, 1.0f, 0.0f);
                invalidate();
            }
        }
        float f4 = ((1.0f - this.f) * 0.2f) + 0.8f;
        canvas.save();
        canvas.scale(f4, f4, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        super.onDraw(canvas);
        canvas.restore();
        if (this.d == null || !(getParent() instanceof w04)) {
            return;
        }
        w04 w04Var = (w04) getParent();
        en enVar = this.d;
        d24 d24Var = w04Var.m3;
        int paddingTop = getPaddingTop() + ((int) (getHeight() * 0.03f));
        Rect rect = pm.Q;
        rect.set(getPaddingLeft(), paddingTop, getWidth() - getPaddingRight(), ((getMeasuredHeight() + paddingTop) - getPaddingBottom()) - getPaddingTop());
        float f5 = this.f;
        float f6 = f5 != 0.0f ? (((1.0f - f5) * 0.2f) + 0.8f) * 1.0f : 1.0f;
        if (d24Var.x2 > 0 && SystemClock.elapsedRealtime() - d24Var.x2 < w04Var.I1() && d24Var.v2 >= 0 && d24Var.w2 >= 0) {
            int U = RecyclerView.U(this);
            int i = d24Var.v2;
            int i2 = U - i;
            int i3 = d24Var.w2 - i;
            if (i2 >= 0 && i2 < i3) {
                q33 q33Var = q33.g;
                long elapsedRealtime = SystemClock.elapsedRealtime() - d24Var.x2;
                d24 d24Var2 = w04Var.m3;
                long min2 = Math.min(55, d24Var2.w2 - d24Var2.v2) * 40;
                f = 1.0f;
                long max = elapsedRealtime / Math.max(600L, min2);
                if (max < 0) {
                    j = 0;
                } else {
                    j = 1;
                    if (max <= 1) {
                        j = max;
                    }
                }
                float interpolation = q33Var.getInterpolation(j);
                float f7 = i3;
                float f8 = f7 / 4.0f;
                float s = pm.s(interpolation, i2, f7, f8);
                int i4 = i3 / 4;
                f6 *= (w04Var.k3.getInterpolation(pm.s(interpolation, i2 + i4, i3 + i4, f8)) * 0.5f) + 0.5f;
                f2 = s * 1.0f;
                enVar.setAlpha((int) (f2 * 255.0f));
                enVar.setBounds(rect);
                enVar.setColorFilter(d24Var.h2);
                if (f6 != f) {
                    enVar.draw(canvas);
                    return;
                }
                canvas.save();
                canvas.scale(f6, f6, rect.centerX(), rect.centerY());
                enVar.draw(canvas);
                canvas.restore();
                return;
            }
        }
        f = 1.0f;
        f2 = 1.0f;
        enVar.setAlpha((int) (f2 * 255.0f));
        enVar.setBounds(rect);
        enVar.setColorFilter(d24Var.h2);
        if (f6 != f) {
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.view.View");
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i));
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        ValueAnimator valueAnimator;
        if (isPressed() != z) {
            super.setPressed(z);
            invalidate();
            if (z && (valueAnimator = this.h) != null) {
                valueAnimator.removeAllListeners();
                this.h.cancel();
            }
            if (z) {
                return;
            }
            float f = this.f;
            if (f != 0.0f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                this.h = ofFloat;
                ofFloat.addUpdateListener(new ds1(this, (byte) 28));
                this.h.addListener(new ve2((Object) this, (byte) 22));
                b50.p(5.0f, this.h);
                this.h.setDuration(350L);
                this.h.start();
            }
        }
    }
}
