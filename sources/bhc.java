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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public class bhc extends FrameLayout {
    public ValueAnimator a;
    public float b;
    public boolean c;
    public Boolean d;
    public final /* synthetic */ dhc e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bhc(dhc dhcVar, Context context) {
        super(context);
        this.e = dhcVar;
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
        dhc dhcVar = this.e;
        Drawable drawable = dhcVar.m1;
        RectF rectF = dhcVar.s1;
        int M = gl.M(6.0f) + (dhcVar.t1 - dhcVar.r0);
        int M2 = (dhcVar.t1 - dhcVar.r0) - gl.M(13.0f);
        int M3 = gl.M(50.0f) + getMeasuredHeight();
        int i = dhcVar.r0;
        int i2 = gl.m;
        int i3 = M2 + i2;
        int i4 = M + i2;
        int i5 = (M3 + i) - i2;
        float translationY = getTranslationY() + i + i3;
        int i6 = gl.m;
        if (translationY < (i6 << 1)) {
            int min = (int) Math.min(i6, ((r8 - i3) - dhcVar.r0) - getTranslationY());
            i3 -= min;
            i5 += min;
            f = 1.0f - Math.min(1.0f, (min << 1) / gl.m);
        } else {
            f = 1.0f;
        }
        float translationY2 = getTranslationY() + dhcVar.r0 + i3;
        float f2 = gl.m;
        int min2 = translationY2 < f2 ? (int) Math.min(f2, ((r7 - i3) - dhcVar.r0) - getTranslationY()) : 0;
        drawable.setBounds(0, i3, getMeasuredWidth(), i5);
        drawable.draw(canvas);
        if (!dhcVar.I1) {
            if (f != 1.0f) {
                etb.s0.setColor(dhcVar.v1);
                rectF.set(dhcVar.s0, dhcVar.r0 + i3, getMeasuredWidth() - dhcVar.s0, gl.M(24.0f) + dhcVar.r0 + i3);
                canvas.drawRoundRect(rectF, gl.M(12.0f) * f, gl.M(12.0f) * f, etb.s0);
            }
            int M4 = gl.M(36.0f);
            rectF.set((getMeasuredWidth() - M4) / 2, i4, (getMeasuredWidth() + M4) / 2, gl.M(4.0f) + i4);
            etb.s0.setColor(etb.w0(null, dhcVar.y1, false));
            canvas.drawRoundRect(rectF, gl.M(2.0f), gl.M(2.0f), etb.s0);
        }
        if (min2 > 0) {
            etb.s0.setColor(dhcVar.v1);
        }
        boolean z = min2 > gl.m / 2;
        Boolean bool = this.d;
        if (bool == null || bool.booleanValue() != z) {
            boolean z2 = gl.B(etb.v0(etb.h5, dhcVar.H0)) > 0.721f;
            boolean z3 = gl.B(etb.v(etb.v0(etb.s8, dhcVar.H0), 855638016)) > 0.721f;
            this.d = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            gl.o3(dhcVar.getWindow(), z2);
        }
        canvas.restore();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            dhc dhcVar = this.e;
            if (y < dhcVar.t1) {
                dhcVar.dismiss();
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
        dhc dhcVar = this.e;
        c1a c1aVar = dhcVar.j1;
        int i3 = dhcVar.s0;
        setPadding(i3, gl.m, i3, 0);
        this.c = false;
        int paddingTop = size - getPaddingTop();
        if (dhcVar.d) {
            M = gl.M(8.0f);
            dhcVar.n0(false);
            int i4 = dhcVar.t1;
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
                ofFloat.addUpdateListener(new a2c(this, (byte) 9));
                this.a.setDuration(250L);
                this.a.setInterpolator(gb.w);
                this.a.addListener(new reb(this, (byte) 15));
                this.a.start();
            } else if (this.a != null) {
                setTranslationY(this.b);
            }
        } else {
            M = (paddingTop - ((paddingTop / 5) * 3)) + gl.M(8.0f);
            dhcVar.p0 = true;
        }
        if (c1aVar.getPaddingTop() != M) {
            this.c = true;
            c1aVar.setPadding(0, M, 0, 0);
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
