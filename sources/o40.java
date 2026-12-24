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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class o40 extends FrameLayout {
    public final RectF a;
    public boolean b;
    public int c;
    public int d;
    public final /* synthetic */ a50 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o40(a50 a50Var, Activity activity) {
        super(activity);
        this.e = a50Var;
        this.a = new RectF();
        this.b = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setTag(R.id.bulletin_delegate_tag, new k00(this, (byte) 1));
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
        a50 a50Var = this.e;
        i40 i40Var = a50Var.q1;
        p40 p40Var = a50Var.l1;
        boolean z = a50Var.m2;
        if (a50Var.p2.size() <= 1) {
            a50Var.t0.setBounds(0, (getMeasuredHeight() - a50Var.w1.getMeasuredHeight()) - a50Var.u0, getMeasuredWidth(), getMeasuredHeight());
            a50Var.t0.draw(canvas);
            if (z) {
                p40Var.setVisibility(8);
                return;
            }
            return;
        }
        if (i40Var.getVisibility() == 0) {
            int M = cn.M(13.0f);
            int translationY = (int) (i40Var.getTranslationY() + ((a50Var.s2 - a50Var.u0) - M));
            if (z) {
                translationY = (translationY - a.getCurrentActionBarHeight()) + cn.M(10.0f);
            }
            int M2 = cn.M(20.0f) + translationY;
            int M3 = cn.M(15.0f) + getMeasuredHeight();
            int i = a50Var.u0;
            int i2 = M3 + i;
            if (z || i + translationY >= a.getCurrentActionBarHeight()) {
                f = 0.0f;
                f2 = 1.0f;
            } else {
                float M4 = cn.M(4.0f) + M;
                f = Math.min(1.0f, ((a.getCurrentActionBarHeight() - translationY) - a50Var.u0) / M4);
                int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - M4) * f);
                translationY -= currentActionBarHeight;
                M2 -= currentActionBarHeight;
                i2 += currentActionBarHeight;
                f2 = 1.0f - f;
            }
            int i3 = (int) ((1.0f - f) * cn.m);
            int i4 = translationY + i3;
            int i5 = M2 + i3;
            a50Var.t0.setBounds(0, i4, getMeasuredWidth(), i2);
            a50Var.t0.draw(canvas);
            RectF rectF = this.a;
            if (z || f2 == 1.0f) {
                f3 = 20.0f;
                f4 = 4.0f;
            } else {
                f3 = 20.0f;
                l8c.q0.setColor(l8c.u0(l8c.b5, a50Var.K0));
                f4 = 4.0f;
                rectF.set(a50Var.v0, a50Var.u0 + i4, getMeasuredWidth() - a50Var.v0, cn.M(24.0f) + a50Var.u0 + i4);
                canvas.drawRoundRect(rectF, cn.M(12.0f) * f2, cn.M(12.0f) * f2, l8c.q0);
            }
            if (!z && f2 != 0.0f) {
                int M5 = cn.M(36.0f);
                rectF.set((getMeasuredWidth() - M5) / 2, i5, (getMeasuredWidth() + M5) / 2, cn.M(f4) + i5);
                int u0 = l8c.u0(l8c.rj, a50Var.K0);
                int alpha = Color.alpha(u0);
                l8c.q0.setColor(u0);
                l8c.q0.setAlpha((int) (alpha * 1.0f * f2));
                canvas.drawRoundRect(rectF, cn.M(2.0f), cn.M(2.0f), l8c.q0);
            }
            if (z) {
                p40Var.setVisibility(0);
                float max = Math.max(0.0f, rl4.z(1.0f, a50Var.J2, cn.M(6.0f), cn.M(f3) + ((i4 - cn.m) - a50Var.u0)) - p40Var.getTop());
                p40Var.setTranslationY(max);
                a50Var.m1.setTranslationY(max);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002f, code lost:
    
        if (r5.getY() < (cn.M(12.0f) + r0.s2)) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0055, code lost:
    
        r0.dismiss();
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0059, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
    
        if (r5.getY() < (getMeasuredHeight() - cn.M(((r0.E0() || r0.r2) ? 0 : 52) + j38.U2))) goto L21;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            a50 a50Var = this.e;
            if (a50Var.s2 != 0 && a50Var.l1.getAlpha() == 0.0f) {
                if (a50Var.s1.b() > 0) {
                }
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        a50 a50Var = this.e;
        a50Var.Q0();
        a50Var.P0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        a50 a50Var = this.e;
        d40 d40Var = a50Var.w1;
        d40 d40Var2 = a50Var.a2;
        i40 i40Var = a50Var.q1;
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i);
        if (size != this.c || size2 != this.d) {
            if (d40Var2.getTag() != null) {
                a50Var.M0(false, false);
            }
            this.d = size2;
            this.c = size;
        }
        this.b = true;
        d40Var.setVisibility((a50Var.o1 || a50Var.d) ? 4 : 0);
        a50Var.n1.setVisibility(d40Var.getVisibility());
        int paddingTop = size - getPaddingTop();
        ((FrameLayout.LayoutParams) i40Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + cn.m;
        ((FrameLayout.LayoutParams) a50Var.m1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + cn.m;
        ((FrameLayout.LayoutParams) d40Var2.getLayoutParams()).topMargin = -getPaddingTop();
        int M2 = cn.M(j38.I2 + ((a50Var.E0() || a50Var.r2) ? 0 : 52));
        if (a50Var.p2.size() > 1) {
            M2 += (cn.M(56.0f) * a50Var.p2.size()) + a50Var.u0;
        }
        if (a50Var.p1 || a50Var.d) {
            M = cn.M(8.0f);
        } else {
            if (M2 >= paddingTop) {
                M2 = (int) ((paddingTop / 5) * 3.5f);
            }
            M = cn.M(8.0f) + (paddingTop - M2);
            if (M > paddingTop - cn.M(((a50Var.E0() || a50Var.r2) ? 0 : 52) + j38.z5)) {
                M = paddingTop - cn.M(((a50Var.E0() || a50Var.r2) ? 0 : 52) + j38.z5);
            }
            if (M < 0) {
                M = 0;
            }
        }
        if (a50Var.n2) {
            M = 0;
        }
        if (i40Var.getPaddingTop() != M) {
            i40Var.setPadding(0, M, 0, (a50Var.p1 && a50Var.d) ? 0 : i40Var.getPaddingBottom());
        }
        this.b = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
        getMeasuredHeight();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.e.L && super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.b) {
            return;
        }
        super.requestLayout();
    }
}
