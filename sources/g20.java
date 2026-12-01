// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class g20 extends FrameLayout {
    public final RectF a;
    public boolean b;
    public int c;
    public int d;
    public final /* synthetic */ s20 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g20(s20 s20Var, Activity activity) {
        super(activity);
        this.e = s20Var;
        this.a = new RectF();
        this.b = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setTag(R.id.bulletin_delegate_tag, new fy(this, (byte) 1));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(R.id.bulletin_delegate_tag, null);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        float f4;
        s20 s20Var = this.e;
        a20 a20Var = s20Var.n1;
        h20 h20Var = s20Var.i1;
        boolean z = s20Var.j2;
        if (s20Var.m2.size() <= 1) {
            s20Var.q0.setBounds(0, (getMeasuredHeight() - s20Var.t1.getMeasuredHeight()) - s20Var.r0, getMeasuredWidth(), getMeasuredHeight());
            s20Var.q0.draw(canvas);
            if (z) {
                h20Var.setVisibility(8);
                return;
            }
            return;
        }
        if (a20Var.getVisibility() == 0) {
            int M = gl.M(13.0f);
            int translationY = (int) (a20Var.getTranslationY() + ((s20Var.p2 - s20Var.r0) - M));
            if (z) {
                translationY = (translationY - a.getCurrentActionBarHeight()) + gl.M(10.0f);
            }
            int M2 = gl.M(20.0f) + translationY;
            int M3 = gl.M(15.0f) + getMeasuredHeight();
            int i = s20Var.r0;
            int i2 = M3 + i;
            if (z || i + translationY >= a.getCurrentActionBarHeight()) {
                f = 0.0f;
                f2 = 1.0f;
            } else {
                float M4 = gl.M(4.0f) + M;
                f = Math.min(1.0f, ((a.getCurrentActionBarHeight() - translationY) - s20Var.r0) / M4);
                int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - M4) * f);
                translationY -= currentActionBarHeight;
                M2 -= currentActionBarHeight;
                i2 += currentActionBarHeight;
                f2 = 1.0f - f;
            }
            int i3 = (int) ((1.0f - f) * gl.m);
            int i4 = translationY + i3;
            int i5 = M2 + i3;
            s20Var.q0.setBounds(0, i4, getMeasuredWidth(), i2);
            s20Var.q0.draw(canvas);
            RectF rectF = this.a;
            if (z || f2 == 1.0f) {
                f3 = 20.0f;
                f4 = 4.0f;
            } else {
                f3 = 20.0f;
                etb.s0.setColor(etb.v0(etb.h5, s20Var.H0));
                f4 = 4.0f;
                rectF.set(s20Var.s0, s20Var.r0 + i4, getMeasuredWidth() - s20Var.s0, gl.M(24.0f) + s20Var.r0 + i4);
                canvas.drawRoundRect(rectF, gl.M(12.0f) * f2, gl.M(12.0f) * f2, etb.s0);
            }
            if (!z && f2 != 0.0f) {
                int M5 = gl.M(36.0f);
                rectF.set((getMeasuredWidth() - M5) / 2, i5, (getMeasuredWidth() + M5) / 2, gl.M(f4) + i5);
                int v0 = etb.v0(etb.zj, s20Var.H0);
                int alpha = Color.alpha(v0);
                etb.s0.setColor(v0);
                etb.s0.setAlpha((int) (alpha * 1.0f * f2));
                canvas.drawRoundRect(rectF, gl.M(2.0f), gl.M(2.0f), etb.s0);
            }
            if (z) {
                h20Var.setVisibility(0);
                float max = Math.max(0.0f, nf4.A(1.0f, s20Var.G2, gl.M(6.0f), gl.M(f3) + ((i4 - gl.m) - s20Var.r0)) - h20Var.getTop());
                h20Var.setTranslationY(max);
                s20Var.j1.setTranslationY(max);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002f, code lost:
    
        if (r5.getY() < (gl.M(12.0f) + r0.p2)) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0055, code lost:
    
        r0.dismiss();
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0059, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
    
        if (r5.getY() < (getMeasuredHeight() - gl.M(((r0.D0() || r0.o2) ? 0 : 52) + or7.U2))) goto L21;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            s20 s20Var = this.e;
            if (s20Var.p2 != 0 && s20Var.i1.getAlpha() == 0.0f) {
                if (s20Var.p1.b() > 0) {
                }
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        s20 s20Var = this.e;
        s20Var.P0();
        s20Var.O0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        s20 s20Var = this.e;
        v10 v10Var = s20Var.t1;
        v10 v10Var2 = s20Var.X1;
        a20 a20Var = s20Var.n1;
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i);
        if (size != this.c || size2 != this.d) {
            if (v10Var2.getTag() != null) {
                s20Var.L0(false, false);
            }
            this.d = size2;
            this.c = size;
        }
        this.b = true;
        v10Var.setVisibility((s20Var.l1 || s20Var.d) ? 4 : 0);
        s20Var.k1.setVisibility(v10Var.getVisibility());
        int paddingTop = size - getPaddingTop();
        ((FrameLayout.LayoutParams) a20Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + gl.m;
        ((FrameLayout.LayoutParams) s20Var.j1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + gl.m;
        ((FrameLayout.LayoutParams) v10Var2.getLayoutParams()).topMargin = -getPaddingTop();
        int M2 = gl.M(or7.I2 + ((s20Var.D0() || s20Var.o2) ? 0 : 52));
        if (s20Var.m2.size() > 1) {
            M2 += (gl.M(56.0f) * s20Var.m2.size()) + s20Var.r0;
        }
        if (s20Var.m1 || s20Var.d) {
            M = gl.M(8.0f);
        } else {
            if (M2 >= paddingTop) {
                M2 = (int) ((paddingTop / 5) * 3.5f);
            }
            M = gl.M(8.0f) + (paddingTop - M2);
            if (M > paddingTop - gl.M(((s20Var.D0() || s20Var.o2) ? 0 : 52) + or7.z5)) {
                M = paddingTop - gl.M(((s20Var.D0() || s20Var.o2) ? 0 : 52) + or7.z5);
            }
            if (M < 0) {
                M = 0;
            }
        }
        if (s20Var.k2) {
            M = 0;
        }
        if (a20Var.getPaddingTop() != M) {
            a20Var.setPadding(0, M, 0, (s20Var.m1 && s20Var.d) ? 0 : a20Var.getPaddingBottom());
        }
        this.b = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
        getMeasuredHeight();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.e.I && super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.b) {
            return;
        }
        super.requestLayout();
    }
}
