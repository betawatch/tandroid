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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public class dmc extends FrameLayout {
    public ValueAnimator a;
    public float b;
    public boolean c;
    public Boolean d;
    public final /* synthetic */ gmc e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dmc(gmc gmcVar, Context context) {
        super(context);
        this.e = gmcVar;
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
        gmc gmcVar = this.e;
        Drawable drawable = gmcVar.m1;
        RectF rectF = gmcVar.s1;
        int M = bm.M(6.0f) + (gmcVar.t1 - gmcVar.r0);
        int M2 = (gmcVar.t1 - gmcVar.r0) - bm.M(13.0f);
        int M3 = bm.M(50.0f) + getMeasuredHeight();
        int i = gmcVar.r0;
        int i2 = bm.m;
        int i3 = M2 + i2;
        int i4 = M + i2;
        int i5 = (M3 + i) - i2;
        float translationY = getTranslationY() + i + i3;
        int i6 = bm.m;
        if (translationY < (i6 << 1)) {
            int min = (int) Math.min(i6, ((r8 - i3) - gmcVar.r0) - getTranslationY());
            i3 -= min;
            i5 += min;
            f = 1.0f - Math.min(1.0f, (min << 1) / bm.m);
        } else {
            f = 1.0f;
        }
        float translationY2 = getTranslationY() + gmcVar.r0 + i3;
        float f2 = bm.m;
        int min2 = translationY2 < f2 ? (int) Math.min(f2, ((r7 - i3) - gmcVar.r0) - getTranslationY()) : 0;
        drawable.setBounds(0, i3, getMeasuredWidth(), i5);
        drawable.draw(canvas);
        if (!gmcVar.I1) {
            if (f != 1.0f) {
                eyb.q0.setColor(gmcVar.v1);
                rectF.set(gmcVar.s0, gmcVar.r0 + i3, getMeasuredWidth() - gmcVar.s0, bm.M(24.0f) + gmcVar.r0 + i3);
                canvas.drawRoundRect(rectF, bm.M(12.0f) * f, bm.M(12.0f) * f, eyb.q0);
            }
            int M4 = bm.M(36.0f);
            rectF.set((getMeasuredWidth() - M4) / 2, i4, (getMeasuredWidth() + M4) / 2, bm.M(4.0f) + i4);
            eyb.q0.setColor(eyb.v0(null, gmcVar.y1, false));
            canvas.drawRoundRect(rectF, bm.M(2.0f), bm.M(2.0f), eyb.q0);
        }
        if (min2 > 0) {
            eyb.q0.setColor(gmcVar.v1);
        }
        boolean z = min2 > bm.m / 2;
        Boolean bool = this.d;
        if (bool == null || bool.booleanValue() != z) {
            boolean z2 = bm.B(eyb.u0(eyb.b5, gmcVar.H0)) > 0.721f;
            boolean z3 = bm.B(eyb.s(eyb.u0(eyb.m8, gmcVar.H0), 855638016)) > 0.721f;
            this.d = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            bm.q3(gmcVar.getWindow(), z2);
        }
        canvas.restore();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            gmc gmcVar = this.e;
            if (y < gmcVar.t1) {
                gmcVar.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.e.G0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        int size = View.MeasureSpec.getSize(i2);
        this.c = true;
        gmc gmcVar = this.e;
        xc9 xc9Var = gmcVar.j1;
        int i3 = gmcVar.s0;
        setPadding(i3, bm.m, i3, 0);
        this.c = false;
        int paddingTop = size - getPaddingTop();
        if (gmcVar.d) {
            M = bm.M(8.0f);
            gmcVar.n0(false);
            int i4 = gmcVar.t1;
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
                ofFloat.addUpdateListener(new wjb(this, (byte) 18));
                this.a.setDuration(250L);
                this.a.setInterpolator(kb.w);
                this.a.addListener(new icb(this, (byte) 22));
                this.a.start();
            } else if (this.a != null) {
                setTranslationY(this.b);
            }
        } else {
            M = (paddingTop - ((paddingTop / 5) * 3)) + bm.M(8.0f);
            gmcVar.p0 = true;
        }
        if (xc9Var.getPaddingTop() != M) {
            this.c = true;
            xc9Var.setPadding(0, M, 0, 0);
            this.c = false;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.e.I && super.onTouchEvent(motionEvent);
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
