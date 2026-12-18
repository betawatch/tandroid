// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class dmb extends FrameLayout {
    public int a;
    public final RectF b;
    public boolean c;
    public Boolean d;
    public final /* synthetic */ lmb e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dmb(lmb lmbVar, Context context) {
        super(context);
        this.e = lmbVar;
        this.b = new RectF();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        lmb lmbVar = this.e;
        int M = cm.M(6.0f) + (lmbVar.X1 - lmbVar.u0);
        int M2 = (lmbVar.X1 - lmbVar.u0) - cm.M(13.0f);
        int i2 = cm.m;
        int i3 = M2 + i2;
        int i4 = M + i2;
        if (this.c) {
            int i5 = lmbVar.u0;
            int i6 = i2 << 1;
            if (i3 + i5 < i6) {
                i3 -= Math.min(i2, (i6 - i3) - i5);
                f = 1.0f - Math.min(1.0f, (r3 << 1) / cm.m);
            } else {
                f = 1.0f;
            }
            int i7 = lmbVar.u0;
            int i8 = i3 + i7;
            int i9 = cm.m;
            i = i8 < i9 ? Math.min(i9, (i9 - i3) - i7) : 0;
        } else {
            i = 0;
            f = 1.0f;
        }
        lmbVar.t0.setBounds(0, i3, getMeasuredWidth(), getMeasuredHeight());
        lmbVar.t0.draw(canvas);
        RectF rectF = this.b;
        if (f != 1.0f) {
            j6c.q0.setColor(j6c.u0(j6c.b5, lmbVar.K0));
            rectF.set(lmbVar.v0, lmbVar.u0 + i3, getMeasuredWidth() - lmbVar.v0, cm.M(24.0f) + lmbVar.u0 + i3);
            canvas.drawRoundRect(rectF, cm.M(12.0f) * f, cm.M(12.0f) * f, j6c.q0);
        }
        int M3 = cm.M(36.0f);
        rectF.set((getMeasuredWidth() - M3) / 2, i4, (getMeasuredWidth() + M3) / 2, cm.M(4.0f) + i4);
        j6c.q0.setColor(j6c.u0(j6c.rj, lmbVar.K0));
        j6c.q0.setAlpha((int) (Math.max(0.0f, Math.min(1.0f, (i4 - cm.m) / cm.M(16.0f))) * r1.getAlpha()));
        canvas.drawRoundRect(rectF, cm.M(2.0f), cm.M(2.0f), j6c.q0);
        boolean z = i > cm.m / 2;
        Boolean bool = this.d;
        if (bool == null || bool.booleanValue() != z) {
            boolean z2 = cm.B(j6c.u0(j6c.b5, lmbVar.K0)) > 0.721f;
            boolean z3 = cm.B(j6c.s(j6c.u0(j6c.m8, lmbVar.K0), 855638016)) > 0.721f;
            this.d = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            cm.q3(lmbVar.getWindow(), z2);
        }
        if (i > 0) {
            j6c.q0.setColor(j6c.u0(j6c.b5, lmbVar.K0));
            canvas.drawRect(lmbVar.v0, cm.m - i, getMeasuredWidth() - lmbVar.v0, cm.m, j6c.q0);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            lmb lmbVar = this.e;
            if (lmbVar.X1 != 0 && motionEvent.getY() < lmbVar.X1) {
                lmbVar.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = this.a;
        int i6 = i3 - i;
        lmb lmbVar = this.e;
        if (i5 != i6) {
            this.a = i6;
            hmb hmbVar = lmbVar.m1;
            if (hmbVar != null && lmbVar.P1 != null) {
                hmbVar.f();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        lmbVar.P0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int max;
        int i3;
        int i4;
        int size = View.MeasureSpec.getSize(i2);
        lmb lmbVar = this.e;
        ArrayList arrayList = lmbVar.Q1;
        lmbVar.Z1 = true;
        int i5 = lmbVar.v0;
        setPadding(i5, cm.m, i5, 0);
        lmbVar.Z1 = false;
        if (lmbVar.F0()) {
            int measuredWidth = lmbVar.l1.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = cm.q.x;
            }
            lmbVar.m1.d = Math.max(1, measuredWidth / cm.M(cm.R1() ? 60.0f : 45.0f));
            int size2 = (View.MeasureSpec.getSize(i) - cm.M(36.0f)) / lmbVar.m1.d;
            lmbVar.H1 = size2;
            lmbVar.I1 = size2;
        } else {
            lmbVar.m1.d = 5;
            lmbVar.H1 = (View.MeasureSpec.getSize(i) - cm.M(36.0f)) / lmbVar.m1.d;
            lmbVar.I1 = cm.M(82.0f);
        }
        float f = lmbVar.m1.d;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) lmbVar.l1.getLayoutParams();
        if (arrayList != null) {
            i4 = (Math.max(3, (int) Math.ceil(arrayList.size() / f)) * lmbVar.I1) + cm.M(48.0f) + marginLayoutParams.bottomMargin + lmbVar.u0 + cm.m;
        } else {
            if (lmbVar.P1 != null) {
                i3 = (lmbVar.m1.n * lmbVar.I1) + (lmbVar.P1.size() * cm.M(60.0f)) + cm.M(8.0f) + marginLayoutParams.bottomMargin + lmbVar.u0;
                max = cm.M(24.0f);
            } else {
                max = (Math.max(lmbVar.F0() ? 2 : 3, lmbVar.L1 != null ? (int) Math.ceil(r4.documents.size() / f) : 0) * lmbVar.I1) + cm.M(48.0f) + marginLayoutParams.bottomMargin + lmbVar.u0;
                i3 = cm.m;
            }
            i4 = i3 + max;
        }
        if (lmbVar.F0()) {
            i4 = (int) ((lmbVar.I1 * 0.15f) + i4);
        }
        float f2 = size / 5.0f;
        int i6 = ((double) i4) < ((double) f2) * 3.2d ? 0 : (int) (f2 * 2.0f);
        if (i6 != 0 && i4 < size) {
            i6 -= size - i4;
        }
        if (i6 == 0) {
            i6 = lmbVar.u0;
        }
        if (lmbVar.P1 != null) {
            i6 += cm.M(8.0f);
        }
        if (lmbVar.l1.getPaddingTop() != i6) {
            lmbVar.Z1 = true;
            lmbVar.l1.setPadding(cm.M(10.0f), i6, cm.M(10.0f), cm.M(8.0f));
            lmbVar.D1.setPadding(0, i6, 0, 0);
            lmbVar.Z1 = false;
        }
        this.c = i4 >= size;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min(i4, size), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.e.L && super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.e.Z1) {
            return;
        }
        super.requestLayout();
    }
}
