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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public class mec extends FrameLayout {
    public ValueAnimator a;
    public float b;
    public boolean c;
    public Boolean d;
    public final /* synthetic */ oec e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mec(oec oecVar, Context context) {
        super(context);
        this.e = oecVar;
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
        oec oecVar = this.e;
        Drawable drawable = oecVar.q1;
        RectF rectF = oecVar.w1;
        int M = gl.M(6.0f) + (oecVar.x1 - oecVar.t0);
        int M2 = (oecVar.x1 - oecVar.t0) - gl.M(13.0f);
        int M3 = gl.M(50.0f) + getMeasuredHeight();
        int i = oecVar.t0;
        int i2 = gl.m;
        int i3 = M2 + i2;
        int i4 = M + i2;
        int i5 = (M3 + i) - i2;
        float translationY = getTranslationY() + i + i3;
        int i6 = gl.m;
        if (translationY < (i6 << 1)) {
            int min = (int) Math.min(i6, ((r8 - i3) - oecVar.t0) - getTranslationY());
            i3 -= min;
            i5 += min;
            f = 1.0f - Math.min(1.0f, (min << 1) / gl.m);
        } else {
            f = 1.0f;
        }
        float translationY2 = getTranslationY() + oecVar.t0 + i3;
        float f2 = gl.m;
        int min2 = translationY2 < f2 ? (int) Math.min(f2, ((r7 - i3) - oecVar.t0) - getTranslationY()) : 0;
        drawable.setBounds(0, i3, getMeasuredWidth(), i5);
        drawable.draw(canvas);
        if (!oecVar.M1) {
            if (f != 1.0f) {
                pqb.s0.setColor(oecVar.z1);
                rectF.set(oecVar.u0, oecVar.t0 + i3, getMeasuredWidth() - oecVar.u0, gl.M(24.0f) + oecVar.t0 + i3);
                canvas.drawRoundRect(rectF, gl.M(12.0f) * f, gl.M(12.0f) * f, pqb.s0);
            }
            int M4 = gl.M(36.0f);
            rectF.set((getMeasuredWidth() - M4) / 2, i4, (getMeasuredWidth() + M4) / 2, gl.M(4.0f) + i4);
            pqb.s0.setColor(pqb.w0(null, oecVar.C1, false));
            canvas.drawRoundRect(rectF, gl.M(2.0f), gl.M(2.0f), pqb.s0);
        }
        if (min2 > 0) {
            pqb.s0.setColor(oecVar.z1);
        }
        boolean z = min2 > gl.m / 2;
        Boolean bool = this.d;
        if (bool == null || bool.booleanValue() != z) {
            boolean z2 = gl.B(pqb.v0(pqb.h5, oecVar.J0)) > 0.721f;
            boolean z3 = gl.B(pqb.v(pqb.v0(pqb.s8, oecVar.J0), 855638016)) > 0.721f;
            this.d = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            gl.o3(oecVar.getWindow(), z2);
        }
        canvas.restore();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            oec oecVar = this.e;
            if (y < oecVar.x1) {
                oecVar.dismiss();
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
        oec oecVar = this.e;
        ry9 ry9Var = oecVar.n1;
        int i3 = oecVar.u0;
        setPadding(i3, gl.m, i3, 0);
        this.c = false;
        int paddingTop = size - getPaddingTop();
        if (oecVar.d) {
            M = gl.M(8.0f);
            oecVar.r0(false);
            int i4 = oecVar.x1;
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
                ofFloat.addUpdateListener(new h2c(this, (byte) 5));
                this.a.setDuration(250L);
                this.a.setInterpolator(gb.w);
                this.a.addListener(new epb(this, (byte) 13));
                this.a.start();
            } else if (this.a != null) {
                setTranslationY(this.b);
            }
        } else {
            M = (paddingTop - ((paddingTop / 5) * 3)) + gl.M(8.0f);
            oecVar.r0 = true;
        }
        if (ry9Var.getPaddingTop() != M) {
            this.c = true;
            ry9Var.setPadding(0, M, 0, 0);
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
