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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class lcb extends FrameLayout {
    public int a;
    public final RectF b;
    public boolean c;
    public Boolean d;
    public final /* synthetic */ tcb e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lcb(tcb tcbVar, Context context) {
        super(context);
        this.e = tcbVar;
        this.b = new RectF();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        tcb tcbVar = this.e;
        int M = nm.M(6.0f) + (tcbVar.X1 - tcbVar.u0);
        int M2 = (tcbVar.X1 - tcbVar.u0) - nm.M(13.0f);
        int i2 = nm.m;
        int i3 = M2 + i2;
        int i4 = M + i2;
        if (this.c) {
            int i5 = tcbVar.u0;
            int i6 = i2 << 1;
            if (i3 + i5 < i6) {
                i3 -= Math.min(i2, (i6 - i3) - i5);
                f = 1.0f - Math.min(1.0f, (r3 << 1) / nm.m);
            } else {
                f = 1.0f;
            }
            int i7 = tcbVar.u0;
            int i8 = i3 + i7;
            int i9 = nm.m;
            i = i8 < i9 ? Math.min(i9, (i9 - i3) - i7) : 0;
        } else {
            i = 0;
            f = 1.0f;
        }
        tcbVar.t0.setBounds(0, i3, getMeasuredWidth(), getMeasuredHeight());
        tcbVar.t0.draw(canvas);
        RectF rectF = this.b;
        if (f != 1.0f) {
            aje.q0.setColor(aje.u0(aje.b5, tcbVar.K0));
            rectF.set(tcbVar.v0, tcbVar.u0 + i3, getMeasuredWidth() - tcbVar.v0, nm.M(24.0f) + tcbVar.u0 + i3);
            canvas.drawRoundRect(rectF, nm.M(12.0f) * f, nm.M(12.0f) * f, aje.q0);
        }
        int M3 = nm.M(36.0f);
        rectF.set((getMeasuredWidth() - M3) / 2, i4, (getMeasuredWidth() + M3) / 2, nm.M(4.0f) + i4);
        aje.q0.setColor(aje.u0(aje.rj, tcbVar.K0));
        aje.q0.setAlpha((int) (Math.max(0.0f, Math.min(1.0f, (i4 - nm.m) / nm.M(16.0f))) * r1.getAlpha()));
        canvas.drawRoundRect(rectF, nm.M(2.0f), nm.M(2.0f), aje.q0);
        boolean z = i > nm.m / 2;
        Boolean bool = this.d;
        if (bool == null || bool.booleanValue() != z) {
            boolean z2 = nm.B(aje.u0(aje.b5, tcbVar.K0)) > 0.721f;
            boolean z3 = nm.B(aje.s(aje.u0(aje.m8, tcbVar.K0), 855638016)) > 0.721f;
            this.d = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            nm.s3(tcbVar.getWindow(), z2);
        }
        if (i > 0) {
            aje.q0.setColor(aje.u0(aje.b5, tcbVar.K0));
            canvas.drawRect(tcbVar.v0, nm.m - i, getMeasuredWidth() - tcbVar.v0, nm.m, aje.q0);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            tcb tcbVar = this.e;
            if (tcbVar.X1 != 0 && motionEvent.getY() < tcbVar.X1) {
                tcbVar.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = this.a;
        int i6 = i3 - i;
        tcb tcbVar = this.e;
        if (i5 != i6) {
            this.a = i6;
            pcb pcbVar = tcbVar.m1;
            if (pcbVar != null && tcbVar.P1 != null) {
                pcbVar.f();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        tcbVar.Q0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int max;
        int i3;
        int i4;
        int size = View.MeasureSpec.getSize(i2);
        tcb tcbVar = this.e;
        ArrayList arrayList = tcbVar.Q1;
        tcbVar.Z1 = true;
        int i5 = tcbVar.v0;
        setPadding(i5, nm.m, i5, 0);
        tcbVar.Z1 = false;
        if (tcbVar.G0()) {
            int measuredWidth = tcbVar.l1.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = nm.q.x;
            }
            tcbVar.m1.d = Math.max(1, measuredWidth / nm.M(nm.S1() ? 60.0f : 45.0f));
            int size2 = (View.MeasureSpec.getSize(i) - nm.M(36.0f)) / tcbVar.m1.d;
            tcbVar.H1 = size2;
            tcbVar.I1 = size2;
        } else {
            tcbVar.m1.d = 5;
            tcbVar.H1 = (View.MeasureSpec.getSize(i) - nm.M(36.0f)) / tcbVar.m1.d;
            tcbVar.I1 = nm.M(82.0f);
        }
        float f = tcbVar.m1.d;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) tcbVar.l1.getLayoutParams();
        if (arrayList != null) {
            i4 = (Math.max(3, (int) Math.ceil(arrayList.size() / f)) * tcbVar.I1) + nm.M(48.0f) + marginLayoutParams.bottomMargin + tcbVar.u0 + nm.m;
        } else {
            if (tcbVar.P1 != null) {
                i3 = (tcbVar.m1.n * tcbVar.I1) + (tcbVar.P1.size() * nm.M(60.0f)) + nm.M(8.0f) + marginLayoutParams.bottomMargin + tcbVar.u0;
                max = nm.M(24.0f);
            } else {
                max = (Math.max(tcbVar.G0() ? 2 : 3, tcbVar.L1 != null ? (int) Math.ceil(r4.documents.size() / f) : 0) * tcbVar.I1) + nm.M(48.0f) + marginLayoutParams.bottomMargin + tcbVar.u0;
                i3 = nm.m;
            }
            i4 = i3 + max;
        }
        if (tcbVar.G0()) {
            i4 = (int) ((tcbVar.I1 * 0.15f) + i4);
        }
        float f2 = size / 5.0f;
        int i6 = ((double) i4) < ((double) f2) * 3.2d ? 0 : (int) (f2 * 2.0f);
        if (i6 != 0 && i4 < size) {
            i6 -= size - i4;
        }
        if (i6 == 0) {
            i6 = tcbVar.u0;
        }
        if (tcbVar.P1 != null) {
            i6 += nm.M(8.0f);
        }
        if (tcbVar.l1.getPaddingTop() != i6) {
            tcbVar.Z1 = true;
            tcbVar.l1.setPadding(nm.M(10.0f), i6, nm.M(10.0f), nm.M(8.0f));
            tcbVar.D1.setPadding(0, i6, 0, 0);
            tcbVar.Z1 = false;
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
