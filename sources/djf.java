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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class djf extends FrameLayout {
    public ValueAnimator a;
    public float b;
    public boolean c;
    public Boolean d;
    public final /* synthetic */ fjf e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public djf(fjf fjfVar, Context context) {
        super(context);
        this.e = fjfVar;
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
        fjf fjfVar = this.e;
        Drawable drawable = fjfVar.p1;
        RectF rectF = fjfVar.v1;
        int M = pm.M(6.0f) + (fjfVar.w1 - fjfVar.u0);
        int M2 = (fjfVar.w1 - fjfVar.u0) - pm.M(13.0f);
        int M3 = pm.M(50.0f) + getMeasuredHeight();
        int i = fjfVar.u0;
        int i2 = pm.m;
        int i3 = M2 + i2;
        int i4 = M + i2;
        int i5 = (M3 + i) - i2;
        float translationY = getTranslationY() + i + i3;
        int i6 = pm.m;
        if (translationY < (i6 << 1)) {
            int min = (int) Math.min(i6, ((r8 - i3) - fjfVar.u0) - getTranslationY());
            i3 -= min;
            i5 += min;
            f = 1.0f - Math.min(1.0f, (min << 1) / pm.m);
        } else {
            f = 1.0f;
        }
        float translationY2 = getTranslationY() + fjfVar.u0 + i3;
        float f2 = pm.m;
        int min2 = translationY2 < f2 ? (int) Math.min(f2, ((r7 - i3) - fjfVar.u0) - getTranslationY()) : 0;
        drawable.setBounds(0, i3, getMeasuredWidth(), i5);
        drawable.draw(canvas);
        if (!fjfVar.L1) {
            if (f != 1.0f) {
                ave.q0.setColor(fjfVar.y1);
                rectF.set(fjfVar.v0, fjfVar.u0 + i3, getMeasuredWidth() - fjfVar.v0, pm.M(24.0f) + fjfVar.u0 + i3);
                canvas.drawRoundRect(rectF, pm.M(12.0f) * f, pm.M(12.0f) * f, ave.q0);
            }
            int M4 = pm.M(36.0f);
            rectF.set((getMeasuredWidth() - M4) / 2, i4, (getMeasuredWidth() + M4) / 2, pm.M(4.0f) + i4);
            ave.q0.setColor(ave.v0(null, fjfVar.B1, false));
            canvas.drawRoundRect(rectF, pm.M(2.0f), pm.M(2.0f), ave.q0);
        }
        if (min2 > 0) {
            ave.q0.setColor(fjfVar.y1);
        }
        boolean z = min2 > pm.m / 2;
        Boolean bool = this.d;
        if (bool == null || bool.booleanValue() != z) {
            boolean z2 = pm.B(ave.u0(ave.b5, fjfVar.K0)) > 0.721f;
            boolean z3 = pm.B(ave.s(ave.u0(ave.m8, fjfVar.K0), 855638016)) > 0.721f;
            this.d = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            pm.s3(fjfVar.getWindow(), z2);
        }
        canvas.restore();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            fjf fjfVar = this.e;
            if (y < fjfVar.w1) {
                fjfVar.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.e.H0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        int size = View.MeasureSpec.getSize(i2);
        this.c = true;
        fjf fjfVar = this.e;
        u98 u98Var = fjfVar.m1;
        int i3 = fjfVar.v0;
        setPadding(i3, pm.m, i3, 0);
        this.c = false;
        int paddingTop = size - getPaddingTop();
        if (fjfVar.d) {
            M = pm.M(8.0f);
            fjfVar.n0(false);
            int i4 = fjfVar.w1;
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
                ofFloat.addUpdateListener(new fbb(this, (byte) 21));
                this.a.setDuration(250L);
                this.a.setInterpolator(kb.w);
                this.a.addListener(new msa(this, (byte) 26));
                this.a.start();
            } else if (this.a != null) {
                setTranslationY(this.b);
            }
        } else {
            M = (paddingTop - ((paddingTop / 5) * 3)) + pm.M(8.0f);
            fjfVar.s0 = true;
        }
        if (u98Var.getPaddingTop() != M) {
            this.c = true;
            u98Var.setPadding(0, M, 0, 0);
            this.c = false;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.e.L && super.onTouchEvent(motionEvent);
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
