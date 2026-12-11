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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class bkc extends FrameLayout {
    public ValueAnimator a;
    public float b;
    public boolean c;
    public Boolean d;
    public final /* synthetic */ ekc e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bkc(ekc ekcVar, Context context) {
        super(context);
        this.e = ekcVar;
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
        ekc ekcVar = this.e;
        Drawable drawable = ekcVar.m1;
        RectF rectF = ekcVar.s1;
        int M = am.M(6.0f) + (ekcVar.t1 - ekcVar.r0);
        int M2 = (ekcVar.t1 - ekcVar.r0) - am.M(13.0f);
        int M3 = am.M(50.0f) + getMeasuredHeight();
        int i = ekcVar.r0;
        int i2 = am.m;
        int i3 = M2 + i2;
        int i4 = M + i2;
        int i5 = (M3 + i) - i2;
        float translationY = getTranslationY() + i + i3;
        int i6 = am.m;
        if (translationY < (i6 << 1)) {
            int min = (int) Math.min(i6, ((r8 - i3) - ekcVar.r0) - getTranslationY());
            i3 -= min;
            i5 += min;
            f = 1.0f - Math.min(1.0f, (min << 1) / am.m);
        } else {
            f = 1.0f;
        }
        float translationY2 = getTranslationY() + ekcVar.r0 + i3;
        float f2 = am.m;
        int min2 = translationY2 < f2 ? (int) Math.min(f2, ((r7 - i3) - ekcVar.r0) - getTranslationY()) : 0;
        drawable.setBounds(0, i3, getMeasuredWidth(), i5);
        drawable.draw(canvas);
        if (!ekcVar.I1) {
            if (f != 1.0f) {
                jwb.s0.setColor(ekcVar.v1);
                rectF.set(ekcVar.s0, ekcVar.r0 + i3, getMeasuredWidth() - ekcVar.s0, am.M(24.0f) + ekcVar.r0 + i3);
                canvas.drawRoundRect(rectF, am.M(12.0f) * f, am.M(12.0f) * f, jwb.s0);
            }
            int M4 = am.M(36.0f);
            rectF.set((getMeasuredWidth() - M4) / 2, i4, (getMeasuredWidth() + M4) / 2, am.M(4.0f) + i4);
            jwb.s0.setColor(jwb.x0(null, ekcVar.y1, false));
            canvas.drawRoundRect(rectF, am.M(2.0f), am.M(2.0f), jwb.s0);
        }
        if (min2 > 0) {
            jwb.s0.setColor(ekcVar.v1);
        }
        boolean z = min2 > am.m / 2;
        Boolean bool = this.d;
        if (bool == null || bool.booleanValue() != z) {
            boolean z2 = am.B(jwb.w0(jwb.h5, ekcVar.H0)) > 0.721f;
            boolean z3 = am.B(jwb.v(jwb.w0(jwb.s8, ekcVar.H0), 855638016)) > 0.721f;
            this.d = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            am.q3(ekcVar.getWindow(), z2);
        }
        canvas.restore();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            ekc ekcVar = this.e;
            if (y < ekcVar.t1) {
                ekcVar.dismiss();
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
        ekc ekcVar = this.e;
        k3a k3aVar = ekcVar.j1;
        int i3 = ekcVar.s0;
        setPadding(i3, am.m, i3, 0);
        this.c = false;
        int paddingTop = size - getPaddingTop();
        if (ekcVar.d) {
            M = am.M(8.0f);
            ekcVar.n0(false);
            int i4 = ekcVar.t1;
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
                ofFloat.addUpdateListener(new pmb(this, (byte) 16));
                this.a.setDuration(250L);
                this.a.setInterpolator(jb.w);
                this.a.addListener(new ocb(this, (byte) 20));
                this.a.start();
            } else if (this.a != null) {
                setTranslationY(this.b);
            }
        } else {
            M = (paddingTop - ((paddingTop / 5) * 3)) + am.M(8.0f);
            ekcVar.p0 = true;
        }
        if (k3aVar.getPaddingTop() != M) {
            this.c = true;
            k3aVar.setPadding(0, M, 0, 0);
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
