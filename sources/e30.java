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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class e30 extends FrameLayout {
    public final RectF a;
    public boolean b;
    public int c;
    public int d;
    public final /* synthetic */ q30 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e30(q30 q30Var, Activity activity) {
        super(activity);
        this.e = q30Var;
        this.a = new RectF();
        this.b = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setTag(R.id.bulletin_delegate_tag, new ez(this, (byte) 1));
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
        q30 q30Var = this.e;
        y20 y20Var = q30Var.n1;
        f30 f30Var = q30Var.i1;
        boolean z = q30Var.j2;
        if (q30Var.m2.size() <= 1) {
            q30Var.q0.setBounds(0, (getMeasuredHeight() - q30Var.t1.getMeasuredHeight()) - q30Var.r0, getMeasuredWidth(), getMeasuredHeight());
            q30Var.q0.draw(canvas);
            if (z) {
                f30Var.setVisibility(8);
                return;
            }
            return;
        }
        if (y20Var.getVisibility() == 0) {
            int M = bm.M(13.0f);
            int translationY = (int) (y20Var.getTranslationY() + ((q30Var.p2 - q30Var.r0) - M));
            if (z) {
                translationY = (translationY - a.getCurrentActionBarHeight()) + bm.M(10.0f);
            }
            int M2 = bm.M(20.0f) + translationY;
            int M3 = bm.M(15.0f) + getMeasuredHeight();
            int i = q30Var.r0;
            int i2 = M3 + i;
            if (z || i + translationY >= a.getCurrentActionBarHeight()) {
                f = 0.0f;
                f2 = 1.0f;
            } else {
                float M4 = bm.M(4.0f) + M;
                f = Math.min(1.0f, ((a.getCurrentActionBarHeight() - translationY) - q30Var.r0) / M4);
                int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - M4) * f);
                translationY -= currentActionBarHeight;
                M2 -= currentActionBarHeight;
                i2 += currentActionBarHeight;
                f2 = 1.0f - f;
            }
            int i3 = (int) ((1.0f - f) * bm.m);
            int i4 = translationY + i3;
            int i5 = M2 + i3;
            q30Var.q0.setBounds(0, i4, getMeasuredWidth(), i2);
            q30Var.q0.draw(canvas);
            RectF rectF = this.a;
            if (z || f2 == 1.0f) {
                f3 = 20.0f;
                f4 = 4.0f;
            } else {
                f3 = 20.0f;
                nwb.s0.setColor(nwb.w0(nwb.h5, q30Var.H0));
                f4 = 4.0f;
                rectF.set(q30Var.s0, q30Var.r0 + i4, getMeasuredWidth() - q30Var.s0, bm.M(24.0f) + q30Var.r0 + i4);
                canvas.drawRoundRect(rectF, bm.M(12.0f) * f2, bm.M(12.0f) * f2, nwb.s0);
            }
            if (!z && f2 != 0.0f) {
                int M5 = bm.M(36.0f);
                rectF.set((getMeasuredWidth() - M5) / 2, i5, (getMeasuredWidth() + M5) / 2, bm.M(f4) + i5);
                int w0 = nwb.w0(nwb.xj, q30Var.H0);
                int alpha = Color.alpha(w0);
                nwb.s0.setColor(w0);
                nwb.s0.setAlpha((int) (alpha * 1.0f * f2));
                canvas.drawRoundRect(rectF, bm.M(2.0f), bm.M(2.0f), nwb.s0);
            }
            if (z) {
                f30Var.setVisibility(0);
                float max = Math.max(0.0f, bh4.A(1.0f, q30Var.G2, bm.M(6.0f), bm.M(f3) + ((i4 - bm.m) - q30Var.r0)) - f30Var.getTop());
                f30Var.setTranslationY(max);
                q30Var.j1.setTranslationY(max);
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
    
        if (r5.getY() < (getMeasuredHeight() - bm.M(((r0.D0() || r0.o2) ? 0 : 52) + dv7.U2))) goto L21;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            q30 q30Var = this.e;
            if (q30Var.p2 != 0 && q30Var.i1.getAlpha() == 0.0f) {
                if (q30Var.p1.b() > 0) {
                }
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        q30 q30Var = this.e;
        q30Var.P0();
        q30Var.O0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        q30 q30Var = this.e;
        t20 t20Var = q30Var.t1;
        t20 t20Var2 = q30Var.X1;
        y20 y20Var = q30Var.n1;
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i);
        if (size != this.c || size2 != this.d) {
            if (t20Var2.getTag() != null) {
                q30Var.L0(false, false);
            }
            this.d = size2;
            this.c = size;
        }
        this.b = true;
        t20Var.setVisibility((q30Var.l1 || q30Var.d) ? 4 : 0);
        q30Var.k1.setVisibility(t20Var.getVisibility());
        int paddingTop = size - getPaddingTop();
        ((FrameLayout.LayoutParams) y20Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + bm.m;
        ((FrameLayout.LayoutParams) q30Var.j1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + bm.m;
        ((FrameLayout.LayoutParams) t20Var2.getLayoutParams()).topMargin = -getPaddingTop();
        int M2 = bm.M(dv7.I2 + ((q30Var.D0() || q30Var.o2) ? 0 : 52));
        if (q30Var.m2.size() > 1) {
            M2 += (bm.M(56.0f) * q30Var.m2.size()) + q30Var.r0;
        }
        if (q30Var.m1 || q30Var.d) {
            M = bm.M(8.0f);
        } else {
            if (M2 >= paddingTop) {
                M2 = (int) ((paddingTop / 5) * 3.5f);
            }
            M = bm.M(8.0f) + (paddingTop - M2);
            if (M > paddingTop - bm.M(((q30Var.D0() || q30Var.o2) ? 0 : 52) + dv7.z5)) {
                M = paddingTop - bm.M(((q30Var.D0() || q30Var.o2) ? 0 : 52) + dv7.z5);
            }
            if (M < 0) {
                M = 0;
            }
        }
        if (q30Var.k2) {
            M = 0;
        }
        if (y20Var.getPaddingTop() != M) {
            y20Var.setPadding(0, M, 0, (q30Var.m1 && q30Var.d) ? 0 : y20Var.getPaddingBottom());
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
