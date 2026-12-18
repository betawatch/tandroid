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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class r74 extends ImageView {
    public int a;
    public boolean b;
    public cn c;
    public rm d;
    public w64 e;
    public float f;
    public ValueAnimator h;

    public r74(Context context) {
        super(context);
        setScaleType(ImageView.ScaleType.CENTER);
        int i = j6c.c6;
        w2a V = j6c.V(j6c.v0(null, i, false), cm.M(2.0f), cm.M(2.0f));
        i7c M = m7c.M(i);
        setBackground(V);
        m7c.j(this, V, null, M, null);
    }

    public final void a(i14 i14Var, boolean z) {
        setImageDrawable(i14Var);
        this.b = z;
    }

    public final void b(cn cnVar, int i) {
        this.c = cnVar;
        rm rmVar = null;
        if (cnVar != null) {
            if (cnVar.standard) {
                i = 8;
            } else {
                int i2 = cnVar.cacheType;
                if (i2 >= 0) {
                    i = i2;
                }
            }
            TLRPC.Document document = cnVar.document;
            int i3 = ztc.w0;
            rmVar = document != null ? rm.l(i3, i, document) : rm.m(i3, cnVar.documentId, null, i);
        }
        rm rmVar2 = this.d;
        if (rmVar2 == rmVar) {
            return;
        }
        if (rmVar2 != null && isAttachedToWindow()) {
            this.d.o(this);
        }
        this.d = rmVar;
        if (rmVar != null && isAttachedToWindow()) {
            this.d.b(this);
        }
        invalidate();
    }

    public cn getSpan() {
        return this.c;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        rm rmVar = this.d;
        if (rmVar != null) {
            rmVar.b(this);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rm rmVar = this.d;
        if (rmVar != null) {
            rmVar.o(this);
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
                float min = (Math.min(40.0f, 1000.0f / cm.r) / 100.0f) + f3;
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
        if (this.d == null || !(getParent() instanceof v64)) {
            return;
        }
        v64 v64Var = (v64) getParent();
        rm rmVar = this.d;
        i84 i84Var = v64Var.n3;
        int paddingTop = getPaddingTop() + ((int) (getHeight() * 0.03f));
        Rect rect = cm.Q;
        rect.set(getPaddingLeft(), paddingTop, getWidth() - getPaddingRight(), ((getMeasuredHeight() + paddingTop) - getPaddingBottom()) - getPaddingTop());
        float f5 = this.f;
        float f6 = f5 != 0.0f ? (((1.0f - f5) * 0.2f) + 0.8f) * 1.0f : 1.0f;
        if (i84Var.x2 > 0 && SystemClock.elapsedRealtime() - i84Var.x2 < v64Var.G1() && i84Var.v2 >= 0 && i84Var.w2 >= 0) {
            int U = RecyclerView.U(this);
            int i = i84Var.v2;
            int i2 = U - i;
            int i3 = i84Var.w2 - i;
            if (i2 >= 0 && i2 < i3) {
                i83 i83Var = i83.g;
                long elapsedRealtime = SystemClock.elapsedRealtime() - i84Var.x2;
                i84 i84Var2 = v64Var.n3;
                long min2 = Math.min(55, i84Var2.w2 - i84Var2.v2) * 40;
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
                float interpolation = i83Var.getInterpolation(j);
                float f7 = i3;
                float f8 = f7 / 4.0f;
                float s = cm.s(interpolation, i2, f7, f8);
                int i4 = i3 / 4;
                f6 *= (v64Var.l3.getInterpolation(cm.s(interpolation, i2 + i4, i3 + i4, f8)) * 0.5f) + 0.5f;
                f2 = s * 1.0f;
                rmVar.setAlpha((int) (f2 * 255.0f));
                rmVar.setBounds(rect);
                rmVar.setColorFilter(i84Var.h2);
                if (f6 != f) {
                    rmVar.draw(canvas);
                    return;
                }
                canvas.save();
                canvas.scale(f6, f6, rect.centerX(), rect.centerY());
                rmVar.draw(canvas);
                canvas.restore();
                return;
            }
        }
        f = 1.0f;
        f2 = 1.0f;
        rmVar.setAlpha((int) (f2 * 255.0f));
        rmVar.setBounds(rect);
        rmVar.setColorFilter(i84Var.h2);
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
                ofFloat.addUpdateListener(new h12(this, (byte) 27));
                this.h.addListener(new bk2(this, (byte) 21));
                y40.p(5.0f, this.h);
                this.h.setDuration(350L);
                this.h.start();
            }
        }
    }
}
