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
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class h34 extends ImageView {
    public int a;
    public boolean b;
    public pn c;
    public en d;
    public o24 e;
    public float f;
    public ValueAnimator h;

    public h34(Context context) {
        super(context);
        setScaleType(ImageView.ScaleType.CENTER);
        int i = ave.c6;
        rq9 W = ave.W(ave.v0(null, i, false), pm.M(2.0f), pm.M(2.0f));
        xve M = bwe.M(i);
        setBackground(W);
        bwe.j(this, W, null, M, null);
    }

    public final void a(sx3 sx3Var, boolean z) {
        setImageDrawable(sx3Var);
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
            TLRPC.Document document = pnVar.document;
            int i3 = zhf.w0;
            enVar = document != null ? en.l(i3, i, document) : en.m(i3, pnVar.documentId, null, i);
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
        if (this.d == null || !(getParent() instanceof n24)) {
            return;
        }
        n24 n24Var = (n24) getParent();
        en enVar = this.d;
        w34 w34Var = n24Var.m3;
        int paddingTop = getPaddingTop() + ((int) (getHeight() * 0.03f));
        Rect rect = pm.Q;
        rect.set(getPaddingLeft(), paddingTop, getWidth() - getPaddingRight(), ((getMeasuredHeight() + paddingTop) - getPaddingBottom()) - getPaddingTop());
        float f5 = this.f;
        float f6 = f5 != 0.0f ? (((1.0f - f5) * 0.2f) + 0.8f) * 1.0f : 1.0f;
        if (w34Var.x2 > 0 && SystemClock.elapsedRealtime() - w34Var.x2 < n24Var.I1() && w34Var.v2 >= 0 && w34Var.w2 >= 0) {
            int U = RecyclerView.U(this);
            int i = w34Var.v2;
            int i2 = U - i;
            int i3 = w34Var.w2 - i;
            if (i2 >= 0 && i2 < i3) {
                t43 t43Var = t43.g;
                long elapsedRealtime = SystemClock.elapsedRealtime() - w34Var.x2;
                w34 w34Var2 = n24Var.m3;
                long min2 = Math.min(55, w34Var2.w2 - w34Var2.v2) * 40;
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
                float interpolation = t43Var.getInterpolation(j);
                float f7 = i3;
                float f8 = f7 / 4.0f;
                float s = pm.s(interpolation, i2, f7, f8);
                int i4 = i3 / 4;
                f6 *= (n24Var.k3.getInterpolation(pm.s(interpolation, i2 + i4, i3 + i4, f8)) * 0.5f) + 0.5f;
                f2 = s * 1.0f;
                enVar.setAlpha((int) (f2 * 255.0f));
                enVar.setBounds(rect);
                enVar.setColorFilter(w34Var.h2);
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
        enVar.setColorFilter(w34Var.h2);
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
                ofFloat.addUpdateListener(new ls1(this, (byte) 28));
                this.h.addListener(new qf2((Object) this, (byte) 22));
                c50.p(5.0f, this.h);
                this.h.setDuration(350L);
                this.h.start();
            }
        }
    }
}
