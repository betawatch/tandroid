// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class tfc extends FrameLayout {
    public ValueAnimator a;
    public float b;
    public boolean c;
    public Boolean d;
    public final /* synthetic */ vfc e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tfc(vfc vfcVar, Context context) {
        super(context);
        this.e = vfcVar;
        this.c = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(0, getPaddingTop(), getMeasuredWidth(), getMeasuredHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        canvas.save();
        vfc vfcVar = this.e;
        Drawable drawable = vfcVar.q1;
        RectF rectF = vfcVar.w1;
        int M = hl.M(6.0f) + (vfcVar.x1 - vfcVar.t0);
        int M2 = (vfcVar.x1 - vfcVar.t0) - hl.M(13.0f);
        int M3 = hl.M(50.0f) + getMeasuredHeight();
        int i = vfcVar.t0;
        int i2 = hl.m;
        int i3 = M2 + i2;
        int i4 = M + i2;
        int i5 = (M3 + i) - i2;
        float translationY = getTranslationY() + i + i3;
        int i6 = hl.m;
        if (translationY < (i6 << 1)) {
            int min = (int) Math.min(i6, ((r8 - i3) - vfcVar.t0) - getTranslationY());
            i3 -= min;
            i5 += min;
            f = 1.0f - Math.min(1.0f, (min << 1) / hl.m);
        } else {
            f = 1.0f;
        }
        float translationY2 = getTranslationY() + vfcVar.t0 + i3;
        float f2 = hl.m;
        int min2 = translationY2 < f2 ? (int) Math.min(f2, ((r7 - i3) - vfcVar.t0) - getTranslationY()) : 0;
        drawable.setBounds(0, i3, getMeasuredWidth(), i5);
        drawable.draw(canvas);
        if (!vfcVar.M1) {
            if (f != 1.0f) {
                xrb.s0.setColor(vfcVar.z1);
                rectF.set(vfcVar.u0, vfcVar.t0 + i3, getMeasuredWidth() - vfcVar.u0, hl.M(24.0f) + vfcVar.t0 + i3);
                canvas.drawRoundRect(rectF, hl.M(12.0f) * f, hl.M(12.0f) * f, xrb.s0);
            }
            int M4 = hl.M(36.0f);
            rectF.set((getMeasuredWidth() - M4) / 2, i4, (getMeasuredWidth() + M4) / 2, hl.M(4.0f) + i4);
            xrb.s0.setColor(xrb.w0(null, vfcVar.C1, false));
            canvas.drawRoundRect(rectF, hl.M(2.0f), hl.M(2.0f), xrb.s0);
        }
        if (min2 > 0) {
            xrb.s0.setColor(vfcVar.z1);
        }
        boolean z = min2 > hl.m / 2;
        Boolean bool = this.d;
        if (bool == null || bool.booleanValue() != z) {
            boolean z2 = hl.B(xrb.v0(xrb.h5, vfcVar.J0)) > 0.721f;
            boolean z3 = hl.B(xrb.v(xrb.v0(xrb.s8, vfcVar.J0), 855638016)) > 0.721f;
            this.d = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            hl.o3(vfcVar.getWindow(), z2);
        }
        canvas.restore();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            vfc vfcVar = this.e;
            if (y < vfcVar.x1) {
                vfcVar.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.e.M0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        int size = View.MeasureSpec.getSize(i2);
        this.c = true;
        vfc vfcVar = this.e;
        yz9 yz9Var = vfcVar.n1;
        int i3 = vfcVar.u0;
        setPadding(i3, hl.m, i3, 0);
        this.c = false;
        int paddingTop = size - getPaddingTop();
        if (vfcVar.d) {
            M = hl.M(8.0f);
            vfcVar.s0(false);
            int i4 = vfcVar.x1;
            if (i4 != 0) {
                float f = i4;
                this.b = f;
                setTranslationY(f);
                ValueAnimator valueAnimator = this.a;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    this.a.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.b, 0.0f);
                this.a = ofFloat;
                ofFloat.addUpdateListener(new o3c(this, (byte) 5));
                this.a.setDuration(250L);
                this.a.setInterpolator(hb.w);
                this.a.addListener(new mqb(this, (byte) 13));
                this.a.start();
            } else if (this.a != null) {
                setTranslationY(this.b);
            }
        } else {
            M = (paddingTop - ((paddingTop / 5) * 3)) + hl.M(8.0f);
            vfcVar.r0 = true;
        }
        if (yz9Var.getPaddingTop() != M) {
            this.c = true;
            yz9Var.setPadding(0, M, 0, 0);
            this.c = false;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.e.J && super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.c) {
            return;
        }
        super.requestLayout();
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        invalidate();
    }
}
