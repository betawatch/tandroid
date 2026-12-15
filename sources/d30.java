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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class d30 extends FrameLayout {
    public final RectF a;
    public boolean b;
    public int c;
    public int d;
    public final /* synthetic */ p30 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d30(p30 p30Var, Activity activity) {
        super(activity);
        this.e = p30Var;
        this.a = new RectF();
        this.b = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setTag(R.id.bulletin_delegate_tag, new dz(this, (byte) 1));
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
        p30 p30Var = this.e;
        x20 x20Var = p30Var.n1;
        e30 e30Var = p30Var.i1;
        boolean z = p30Var.j2;
        if (p30Var.m2.size() <= 1) {
            p30Var.q0.setBounds(0, (getMeasuredHeight() - p30Var.t1.getMeasuredHeight()) - p30Var.r0, getMeasuredWidth(), getMeasuredHeight());
            p30Var.q0.draw(canvas);
            if (z) {
                e30Var.setVisibility(8);
                return;
            }
            return;
        }
        if (x20Var.getVisibility() == 0) {
            int M = bm.M(13.0f);
            int translationY = (int) (x20Var.getTranslationY() + ((p30Var.p2 - p30Var.r0) - M));
            if (z) {
                translationY = (translationY - a.getCurrentActionBarHeight()) + bm.M(10.0f);
            }
            int M2 = bm.M(20.0f) + translationY;
            int M3 = bm.M(15.0f) + getMeasuredHeight();
            int i = p30Var.r0;
            int i2 = M3 + i;
            if (z || i + translationY >= a.getCurrentActionBarHeight()) {
                f = 0.0f;
                f2 = 1.0f;
            } else {
                float M4 = bm.M(4.0f) + M;
                f = Math.min(1.0f, ((a.getCurrentActionBarHeight() - translationY) - p30Var.r0) / M4);
                int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - M4) * f);
                translationY -= currentActionBarHeight;
                M2 -= currentActionBarHeight;
                i2 += currentActionBarHeight;
                f2 = 1.0f - f;
            }
            int i3 = (int) ((1.0f - f) * bm.m);
            int i4 = translationY + i3;
            int i5 = M2 + i3;
            p30Var.q0.setBounds(0, i4, getMeasuredWidth(), i2);
            p30Var.q0.draw(canvas);
            RectF rectF = this.a;
            if (z || f2 == 1.0f) {
                f3 = 20.0f;
                f4 = 4.0f;
            } else {
                f3 = 20.0f;
                vxb.q0.setColor(vxb.u0(vxb.b5, p30Var.H0));
                f4 = 4.0f;
                rectF.set(p30Var.s0, p30Var.r0 + i4, getMeasuredWidth() - p30Var.s0, bm.M(24.0f) + p30Var.r0 + i4);
                canvas.drawRoundRect(rectF, bm.M(12.0f) * f2, bm.M(12.0f) * f2, vxb.q0);
            }
            if (!z && f2 != 0.0f) {
                int M5 = bm.M(36.0f);
                rectF.set((getMeasuredWidth() - M5) / 2, i5, (getMeasuredWidth() + M5) / 2, bm.M(f4) + i5);
                int u0 = vxb.u0(vxb.rj, p30Var.H0);
                int alpha = Color.alpha(u0);
                vxb.q0.setColor(u0);
                vxb.q0.setAlpha((int) (alpha * 1.0f * f2));
                canvas.drawRoundRect(rectF, bm.M(2.0f), bm.M(2.0f), vxb.q0);
            }
            if (z) {
                e30Var.setVisibility(0);
                float max = Math.max(0.0f, go4.z(1.0f, p30Var.G2, bm.M(6.0f), bm.M(f3) + ((i4 - bm.m) - p30Var.r0)) - e30Var.getTop());
                e30Var.setTranslationY(max);
                p30Var.j1.setTranslationY(max);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002f, code lost:
    
        if (r5.getY() < (bm.M(12.0f) + r0.p2)) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0055, code lost:
    
        r0.dismiss();
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0059, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
    
        if (r5.getY() < (getMeasuredHeight() - bm.M(((r0.D0() || r0.o2) ? 0 : 52) + ov7.U2))) goto L21;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            p30 p30Var = this.e;
            if (p30Var.p2 != 0 && p30Var.i1.getAlpha() == 0.0f) {
                if (p30Var.p1.b() > 0) {
                }
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        p30 p30Var = this.e;
        p30Var.P0();
        p30Var.O0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        p30 p30Var = this.e;
        s20 s20Var = p30Var.t1;
        s20 s20Var2 = p30Var.X1;
        x20 x20Var = p30Var.n1;
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i);
        if (size != this.c || size2 != this.d) {
            if (s20Var2.getTag() != null) {
                p30Var.L0(false, false);
            }
            this.d = size2;
            this.c = size;
        }
        this.b = true;
        s20Var.setVisibility((p30Var.l1 || p30Var.d) ? 4 : 0);
        p30Var.k1.setVisibility(s20Var.getVisibility());
        int paddingTop = size - getPaddingTop();
        ((FrameLayout.LayoutParams) x20Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + bm.m;
        ((FrameLayout.LayoutParams) p30Var.j1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + bm.m;
        ((FrameLayout.LayoutParams) s20Var2.getLayoutParams()).topMargin = -getPaddingTop();
        int M2 = bm.M(ov7.I2 + ((p30Var.D0() || p30Var.o2) ? 0 : 52));
        if (p30Var.m2.size() > 1) {
            M2 += (bm.M(56.0f) * p30Var.m2.size()) + p30Var.r0;
        }
        if (p30Var.m1 || p30Var.d) {
            M = bm.M(8.0f);
        } else {
            if (M2 >= paddingTop) {
                M2 = (int) ((paddingTop / 5) * 3.5f);
            }
            M = bm.M(8.0f) + (paddingTop - M2);
            if (M > paddingTop - bm.M(((p30Var.D0() || p30Var.o2) ? 0 : 52) + ov7.z5)) {
                M = paddingTop - bm.M(((p30Var.D0() || p30Var.o2) ? 0 : 52) + ov7.z5);
            }
            if (M < 0) {
                M = 0;
            }
        }
        if (p30Var.k2) {
            M = 0;
        }
        if (x20Var.getPaddingTop() != M) {
            x20Var.setPadding(0, M, 0, (p30Var.m1 && p30Var.d) ? 0 : x20Var.getPaddingBottom());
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
