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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class e54 extends ImageView {
    public int a;
    public boolean b;
    public nn c;
    public cn d;
    public j44 e;
    public float f;
    public ValueAnimator h;

    public e54(Context context) {
        super(context);
        setScaleType(ImageView.ScaleType.CENTER);
        int i = yle.c6;
        qw9 W = yle.W(yle.v0(null, i, false), nm.M(2.0f), nm.M(2.0f));
        wme M = ane.M(i);
        setBackground(W);
        ane.j(this, W, null, M, null);
    }

    public final void a(kz3 kz3Var, boolean z) {
        setImageDrawable(kz3Var);
        this.b = z;
    }

    public final void b(nn nnVar, int i) {
        this.c = nnVar;
        cn cnVar = null;
        if (nnVar != null) {
            if (nnVar.standard) {
                i = 8;
            } else {
                int i2 = nnVar.cacheType;
                if (i2 >= 0) {
                    i = i2;
                }
            }
            TLRPC.Document document = nnVar.document;
            int i3 = t9f.w0;
            cnVar = document != null ? cn.l(i3, i, document) : cn.m(i3, nnVar.documentId, null, i);
        }
        cn cnVar2 = this.d;
        if (cnVar2 == cnVar) {
            return;
        }
        if (cnVar2 != null && isAttachedToWindow()) {
            this.d.o(this);
        }
        this.d = cnVar;
        if (cnVar != null && isAttachedToWindow()) {
            this.d.b(this);
        }
        invalidate();
    }

    public nn getSpan() {
        return this.c;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        cn cnVar = this.d;
        if (cnVar != null) {
            cnVar.b(this);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        cn cnVar = this.d;
        if (cnVar != null) {
            cnVar.o(this);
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
                float min = (Math.min(40.0f, 1000.0f / nm.r) / 100.0f) + f3;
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
        if (this.d == null || !(getParent() instanceof i44)) {
            return;
        }
        i44 i44Var = (i44) getParent();
        cn cnVar = this.d;
        u54 u54Var = i44Var.m3;
        int paddingTop = getPaddingTop() + ((int) (getHeight() * 0.03f));
        Rect rect = nm.Q;
        rect.set(getPaddingLeft(), paddingTop, getWidth() - getPaddingRight(), ((getMeasuredHeight() + paddingTop) - getPaddingBottom()) - getPaddingTop());
        float f5 = this.f;
        float f6 = f5 != 0.0f ? (((1.0f - f5) * 0.2f) + 0.8f) * 1.0f : 1.0f;
        if (u54Var.x2 > 0 && SystemClock.elapsedRealtime() - u54Var.x2 < i44Var.I1() && u54Var.v2 >= 0 && u54Var.w2 >= 0) {
            int U = RecyclerView.U(this);
            int i = u54Var.v2;
            int i2 = U - i;
            int i3 = u54Var.w2 - i;
            if (i2 >= 0 && i2 < i3) {
                i63 i63Var = i63.g;
                long elapsedRealtime = SystemClock.elapsedRealtime() - u54Var.x2;
                u54 u54Var2 = i44Var.m3;
                long min2 = Math.min(55, u54Var2.w2 - u54Var2.v2) * 40;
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
                float interpolation = i63Var.getInterpolation(j);
                float f7 = i3;
                float f8 = f7 / 4.0f;
                float s = nm.s(interpolation, i2, f7, f8);
                int i4 = i3 / 4;
                f6 *= (i44Var.k3.getInterpolation(nm.s(interpolation, i2 + i4, i3 + i4, f8)) * 0.5f) + 0.5f;
                f2 = s * 1.0f;
                cnVar.setAlpha((int) (f2 * 255.0f));
                cnVar.setBounds(rect);
                cnVar.setColorFilter(u54Var.h2);
                if (f6 != f) {
                    cnVar.draw(canvas);
                    return;
                }
                canvas.save();
                canvas.scale(f6, f6, rect.centerX(), rect.centerY());
                cnVar.draw(canvas);
                canvas.restore();
                return;
            }
        }
        f = 1.0f;
        f2 = 1.0f;
        cnVar.setAlpha((int) (f2 * 255.0f));
        cnVar.setBounds(rect);
        cnVar.setColorFilter(u54Var.h2);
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
                ofFloat.addUpdateListener(new jt1(this, (byte) 28));
                this.h.addListener(new dh2((Object) this, (byte) 22));
                h50.p(5.0f, this.h);
                this.h.setDuration(350L);
                this.h.start();
            }
        }
    }
}
