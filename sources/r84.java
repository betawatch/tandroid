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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class r84 extends ImageView {
    public int a;
    public boolean b;
    public ao c;
    public pn d;
    public w74 e;
    public float f;
    public ValueAnimator h;

    public r84(Context context) {
        super(context);
        setScaleType(ImageView.ScaleType.CENTER);
        int i = fqd.c6;
        f3a W = fqd.W(fqd.v0(null, i, false), an.M(2.0f), an.M(2.0f));
        drd M = hrd.M(i);
        setBackground(W);
        hrd.j(this, W, null, M, null);
    }

    public final void a(k24 k24Var, boolean z) {
        setImageDrawable(k24Var);
        this.b = z;
    }

    public final void b(ao aoVar, int i) {
        this.c = aoVar;
        pn pnVar = null;
        if (aoVar != null) {
            if (aoVar.standard) {
                i = 8;
            } else {
                int i2 = aoVar.cacheType;
                if (i2 >= 0) {
                    i = i2;
                }
            }
            TLRPC.Document document = aoVar.document;
            int i3 = aee.w0;
            pnVar = document != null ? pn.l(i3, i, document) : pn.m(i3, aoVar.documentId, null, i);
        }
        pn pnVar2 = this.d;
        if (pnVar2 == pnVar) {
            return;
        }
        if (pnVar2 != null && isAttachedToWindow()) {
            this.d.o(this);
        }
        this.d = pnVar;
        if (pnVar != null && isAttachedToWindow()) {
            this.d.b(this);
        }
        invalidate();
    }

    public ao getSpan() {
        return this.c;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        pn pnVar = this.d;
        if (pnVar != null) {
            pnVar.b(this);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        pn pnVar = this.d;
        if (pnVar != null) {
            pnVar.o(this);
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
                float min = (Math.min(40.0f, 1000.0f / an.r) / 100.0f) + f3;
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
        if (this.d == null || !(getParent() instanceof v74)) {
            return;
        }
        v74 v74Var = (v74) getParent();
        pn pnVar = this.d;
        i94 i94Var = v74Var.m3;
        int paddingTop = getPaddingTop() + ((int) (getHeight() * 0.03f));
        Rect rect = an.Q;
        rect.set(getPaddingLeft(), paddingTop, getWidth() - getPaddingRight(), ((getMeasuredHeight() + paddingTop) - getPaddingBottom()) - getPaddingTop());
        float f5 = this.f;
        float f6 = f5 != 0.0f ? (((1.0f - f5) * 0.2f) + 0.8f) * 1.0f : 1.0f;
        if (i94Var.x2 > 0 && SystemClock.elapsedRealtime() - i94Var.x2 < v74Var.I1() && i94Var.v2 >= 0 && i94Var.w2 >= 0) {
            int U = RecyclerView.U(this);
            int i = i94Var.v2;
            int i2 = U - i;
            int i3 = i94Var.w2 - i;
            if (i2 >= 0 && i2 < i3) {
                c93 c93Var = c93.g;
                long elapsedRealtime = SystemClock.elapsedRealtime() - i94Var.x2;
                i94 i94Var2 = v74Var.m3;
                long min2 = Math.min(55, i94Var2.w2 - i94Var2.v2) * 40;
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
                float interpolation = c93Var.getInterpolation(j);
                float f7 = i3;
                float f8 = f7 / 4.0f;
                float s = an.s(interpolation, i2, f7, f8);
                int i4 = i3 / 4;
                f6 *= (v74Var.k3.getInterpolation(an.s(interpolation, i2 + i4, i3 + i4, f8)) * 0.5f) + 0.5f;
                f2 = s * 1.0f;
                pnVar.setAlpha((int) (f2 * 255.0f));
                pnVar.setBounds(rect);
                pnVar.setColorFilter(i94Var.h2);
                if (f6 != f) {
                    pnVar.draw(canvas);
                    return;
                }
                canvas.save();
                canvas.scale(f6, f6, rect.centerX(), rect.centerY());
                pnVar.draw(canvas);
                canvas.restore();
                return;
            }
        }
        f = 1.0f;
        f2 = 1.0f;
        pnVar.setAlpha((int) (f2 * 255.0f));
        pnVar.setBounds(rect);
        pnVar.setColorFilter(i94Var.h2);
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
                ofFloat.addUpdateListener(new uu1(this, (byte) 28));
                this.h.addListener(new pi2((Object) this, (byte) 23));
                w50.p(5.0f, this.h);
                this.h.setDuration(350L);
                this.h.start();
            }
        }
    }
}
