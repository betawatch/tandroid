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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class aob extends FrameLayout {
    public int a;
    public final RectF b;
    public boolean c;
    public Boolean d;
    public final /* synthetic */ iob e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aob(iob iobVar, Context context) {
        super(context);
        this.e = iobVar;
        this.b = new RectF();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        iob iobVar = this.e;
        int M = cn.M(6.0f) + (iobVar.X1 - iobVar.u0);
        int M2 = (iobVar.X1 - iobVar.u0) - cn.M(13.0f);
        int i2 = cn.m;
        int i3 = M2 + i2;
        int i4 = M + i2;
        if (this.c) {
            int i5 = iobVar.u0;
            int i6 = i2 << 1;
            if (i3 + i5 < i6) {
                i3 -= Math.min(i2, (i6 - i3) - i5);
                f = 1.0f - Math.min(1.0f, (r3 << 1) / cn.m);
            } else {
                f = 1.0f;
            }
            int i7 = iobVar.u0;
            int i8 = i3 + i7;
            int i9 = cn.m;
            i = i8 < i9 ? Math.min(i9, (i9 - i3) - i7) : 0;
        } else {
            i = 0;
            f = 1.0f;
        }
        iobVar.t0.setBounds(0, i3, getMeasuredWidth(), getMeasuredHeight());
        iobVar.t0.draw(canvas);
        RectF rectF = this.b;
        if (f != 1.0f) {
            l8c.q0.setColor(l8c.u0(l8c.b5, iobVar.K0));
            rectF.set(iobVar.v0, iobVar.u0 + i3, getMeasuredWidth() - iobVar.v0, cn.M(24.0f) + iobVar.u0 + i3);
            canvas.drawRoundRect(rectF, cn.M(12.0f) * f, cn.M(12.0f) * f, l8c.q0);
        }
        int M3 = cn.M(36.0f);
        rectF.set((getMeasuredWidth() - M3) / 2, i4, (getMeasuredWidth() + M3) / 2, cn.M(4.0f) + i4);
        l8c.q0.setColor(l8c.u0(l8c.rj, iobVar.K0));
        l8c.q0.setAlpha((int) (Math.max(0.0f, Math.min(1.0f, (i4 - cn.m) / cn.M(16.0f))) * r1.getAlpha()));
        canvas.drawRoundRect(rectF, cn.M(2.0f), cn.M(2.0f), l8c.q0);
        boolean z = i > cn.m / 2;
        Boolean bool = this.d;
        if (bool == null || bool.booleanValue() != z) {
            boolean z2 = cn.B(l8c.u0(l8c.b5, iobVar.K0)) > 0.721f;
            boolean z3 = cn.B(l8c.s(l8c.u0(l8c.m8, iobVar.K0), 855638016)) > 0.721f;
            this.d = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            cn.r3(iobVar.getWindow(), z2);
        }
        if (i > 0) {
            l8c.q0.setColor(l8c.u0(l8c.b5, iobVar.K0));
            canvas.drawRect(iobVar.v0, cn.m - i, getMeasuredWidth() - iobVar.v0, cn.m, l8c.q0);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            iob iobVar = this.e;
            if (iobVar.X1 != 0 && motionEvent.getY() < iobVar.X1) {
                iobVar.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = this.a;
        int i6 = i3 - i;
        iob iobVar = this.e;
        if (i5 != i6) {
            this.a = i6;
            eob eobVar = iobVar.m1;
            if (eobVar != null && iobVar.P1 != null) {
                eobVar.f();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        iobVar.Q0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int max;
        int i3;
        int i4;
        int size = View.MeasureSpec.getSize(i2);
        iob iobVar = this.e;
        ArrayList arrayList = iobVar.Q1;
        iobVar.Z1 = true;
        int i5 = iobVar.v0;
        setPadding(i5, cn.m, i5, 0);
        iobVar.Z1 = false;
        if (iobVar.G0()) {
            int measuredWidth = iobVar.l1.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = cn.q.x;
            }
            iobVar.m1.d = Math.max(1, measuredWidth / cn.M(cn.S1() ? 60.0f : 45.0f));
            int size2 = (View.MeasureSpec.getSize(i) - cn.M(36.0f)) / iobVar.m1.d;
            iobVar.H1 = size2;
            iobVar.I1 = size2;
        } else {
            iobVar.m1.d = 5;
            iobVar.H1 = (View.MeasureSpec.getSize(i) - cn.M(36.0f)) / iobVar.m1.d;
            iobVar.I1 = cn.M(82.0f);
        }
        float f = iobVar.m1.d;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) iobVar.l1.getLayoutParams();
        if (arrayList != null) {
            i4 = (Math.max(3, (int) Math.ceil(arrayList.size() / f)) * iobVar.I1) + cn.M(48.0f) + marginLayoutParams.bottomMargin + iobVar.u0 + cn.m;
        } else {
            if (iobVar.P1 != null) {
                i3 = (iobVar.m1.n * iobVar.I1) + (iobVar.P1.size() * cn.M(60.0f)) + cn.M(8.0f) + marginLayoutParams.bottomMargin + iobVar.u0;
                max = cn.M(24.0f);
            } else {
                max = (Math.max(iobVar.G0() ? 2 : 3, iobVar.L1 != null ? (int) Math.ceil(r4.documents.size() / f) : 0) * iobVar.I1) + cn.M(48.0f) + marginLayoutParams.bottomMargin + iobVar.u0;
                i3 = cn.m;
            }
            i4 = i3 + max;
        }
        if (iobVar.G0()) {
            i4 = (int) ((iobVar.I1 * 0.15f) + i4);
        }
        float f2 = size / 5.0f;
        int i6 = ((double) i4) < ((double) f2) * 3.2d ? 0 : (int) (f2 * 2.0f);
        if (i6 != 0 && i4 < size) {
            i6 -= size - i4;
        }
        if (i6 == 0) {
            i6 = iobVar.u0;
        }
        if (iobVar.P1 != null) {
            i6 += cn.M(8.0f);
        }
        if (iobVar.l1.getPaddingTop() != i6) {
            iobVar.Z1 = true;
            iobVar.l1.setPadding(cn.M(10.0f), i6, cn.M(10.0f), cn.M(8.0f));
            iobVar.D1.setPadding(0, i6, 0, 0);
            iobVar.Z1 = false;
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
