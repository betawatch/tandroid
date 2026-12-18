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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class n30 extends FrameLayout {
    public final RectF a;
    public boolean b;
    public int c;
    public int d;
    public final /* synthetic */ z30 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n30(z30 z30Var, Activity activity) {
        super(activity);
        this.e = z30Var;
        this.a = new RectF();
        this.b = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setTag(R.id.bulletin_delegate_tag, new iz(this, (byte) 1));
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
        z30 z30Var = this.e;
        h30 h30Var = z30Var.q1;
        o30 o30Var = z30Var.l1;
        boolean z = z30Var.m2;
        if (z30Var.p2.size() <= 1) {
            z30Var.t0.setBounds(0, (getMeasuredHeight() - z30Var.w1.getMeasuredHeight()) - z30Var.u0, getMeasuredWidth(), getMeasuredHeight());
            z30Var.t0.draw(canvas);
            if (z) {
                o30Var.setVisibility(8);
                return;
            }
            return;
        }
        if (h30Var.getVisibility() == 0) {
            int M = cm.M(13.0f);
            int translationY = (int) (h30Var.getTranslationY() + ((z30Var.s2 - z30Var.u0) - M));
            if (z) {
                translationY = (translationY - a.getCurrentActionBarHeight()) + cm.M(10.0f);
            }
            int M2 = cm.M(20.0f) + translationY;
            int M3 = cm.M(15.0f) + getMeasuredHeight();
            int i = z30Var.u0;
            int i2 = M3 + i;
            if (z || i + translationY >= a.getCurrentActionBarHeight()) {
                f = 0.0f;
                f2 = 1.0f;
            } else {
                float M4 = cm.M(4.0f) + M;
                f = Math.min(1.0f, ((a.getCurrentActionBarHeight() - translationY) - z30Var.u0) / M4);
                int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - M4) * f);
                translationY -= currentActionBarHeight;
                M2 -= currentActionBarHeight;
                i2 += currentActionBarHeight;
                f2 = 1.0f - f;
            }
            int i3 = (int) ((1.0f - f) * cm.m);
            int i4 = translationY + i3;
            int i5 = M2 + i3;
            z30Var.t0.setBounds(0, i4, getMeasuredWidth(), i2);
            z30Var.t0.draw(canvas);
            RectF rectF = this.a;
            if (z || f2 == 1.0f) {
                f3 = 20.0f;
                f4 = 4.0f;
            } else {
                f3 = 20.0f;
                j6c.q0.setColor(j6c.u0(j6c.b5, z30Var.K0));
                f4 = 4.0f;
                rectF.set(z30Var.v0, z30Var.u0 + i4, getMeasuredWidth() - z30Var.v0, cm.M(24.0f) + z30Var.u0 + i4);
                canvas.drawRoundRect(rectF, cm.M(12.0f) * f2, cm.M(12.0f) * f2, j6c.q0);
            }
            if (!z && f2 != 0.0f) {
                int M5 = cm.M(36.0f);
                rectF.set((getMeasuredWidth() - M5) / 2, i5, (getMeasuredWidth() + M5) / 2, cm.M(f4) + i5);
                int u0 = j6c.u0(j6c.rj, z30Var.K0);
                int alpha = Color.alpha(u0);
                j6c.q0.setColor(u0);
                j6c.q0.setAlpha((int) (alpha * 1.0f * f2));
                canvas.drawRoundRect(rectF, cm.M(2.0f), cm.M(2.0f), j6c.q0);
            }
            if (z) {
                o30Var.setVisibility(0);
                float max = Math.max(0.0f, nk4.z(1.0f, z30Var.J2, cm.M(6.0f), cm.M(f3) + ((i4 - cm.m) - z30Var.u0)) - o30Var.getTop());
                o30Var.setTranslationY(max);
                z30Var.m1.setTranslationY(max);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002f, code lost:
    
        if (r5.getY() < (cm.M(12.0f) + r0.s2)) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0055, code lost:
    
        r0.dismiss();
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0059, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
    
        if (r5.getY() < (getMeasuredHeight() - cm.M(((r0.D0() || r0.r2) ? 0 : 52) + v18.U2))) goto L21;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            z30 z30Var = this.e;
            if (z30Var.s2 != 0 && z30Var.l1.getAlpha() == 0.0f) {
                if (z30Var.s1.b() > 0) {
                }
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        z30 z30Var = this.e;
        z30Var.P0();
        z30Var.O0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        z30 z30Var = this.e;
        c30 c30Var = z30Var.w1;
        c30 c30Var2 = z30Var.a2;
        h30 h30Var = z30Var.q1;
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i);
        if (size != this.c || size2 != this.d) {
            if (c30Var2.getTag() != null) {
                z30Var.L0(false, false);
            }
            this.d = size2;
            this.c = size;
        }
        this.b = true;
        c30Var.setVisibility((z30Var.o1 || z30Var.d) ? 4 : 0);
        z30Var.n1.setVisibility(c30Var.getVisibility());
        int paddingTop = size - getPaddingTop();
        ((FrameLayout.LayoutParams) h30Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + cm.m;
        ((FrameLayout.LayoutParams) z30Var.m1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + cm.m;
        ((FrameLayout.LayoutParams) c30Var2.getLayoutParams()).topMargin = -getPaddingTop();
        int M2 = cm.M(v18.I2 + ((z30Var.D0() || z30Var.r2) ? 0 : 52));
        if (z30Var.p2.size() > 1) {
            M2 += (cm.M(56.0f) * z30Var.p2.size()) + z30Var.u0;
        }
        if (z30Var.p1 || z30Var.d) {
            M = cm.M(8.0f);
        } else {
            if (M2 >= paddingTop) {
                M2 = (int) ((paddingTop / 5) * 3.5f);
            }
            M = cm.M(8.0f) + (paddingTop - M2);
            if (M > paddingTop - cm.M(((z30Var.D0() || z30Var.r2) ? 0 : 52) + v18.z5)) {
                M = paddingTop - cm.M(((z30Var.D0() || z30Var.r2) ? 0 : 52) + v18.z5);
            }
            if (M < 0) {
                M = 0;
            }
        }
        if (z30Var.n2) {
            M = 0;
        }
        if (h30Var.getPaddingTop() != M) {
            h30Var.setPadding(0, M, 0, (z30Var.p1 && z30Var.d) ? 0 : h30Var.getPaddingBottom());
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
