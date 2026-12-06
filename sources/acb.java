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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class acb extends FrameLayout {
    public int a;
    public final RectF b;
    public boolean c;
    public Boolean d;
    public final /* synthetic */ icb e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public acb(icb icbVar, Context context) {
        super(context);
        this.e = icbVar;
        this.b = new RectF();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        icb icbVar = this.e;
        int M = ul.M(6.0f) + (icbVar.U1 - icbVar.r0);
        int M2 = (icbVar.U1 - icbVar.r0) - ul.M(13.0f);
        int i2 = ul.m;
        int i3 = M2 + i2;
        int i4 = M + i2;
        if (this.c) {
            int i5 = icbVar.r0;
            int i6 = i2 << 1;
            if (i3 + i5 < i6) {
                i3 -= Math.min(i2, (i6 - i3) - i5);
                f = 1.0f - Math.min(1.0f, (r3 << 1) / ul.m);
            } else {
                f = 1.0f;
            }
            int i7 = icbVar.r0;
            int i8 = i3 + i7;
            int i9 = ul.m;
            i = i8 < i9 ? Math.min(i9, (i9 - i3) - i7) : 0;
        } else {
            i = 0;
            f = 1.0f;
        }
        icbVar.q0.setBounds(0, i3, getMeasuredWidth(), getMeasuredHeight());
        icbVar.q0.draw(canvas);
        RectF rectF = this.b;
        if (f != 1.0f) {
            svb.s0.setColor(svb.w0(svb.h5, icbVar.H0));
            rectF.set(icbVar.s0, icbVar.r0 + i3, getMeasuredWidth() - icbVar.s0, ul.M(24.0f) + icbVar.r0 + i3);
            canvas.drawRoundRect(rectF, ul.M(12.0f) * f, ul.M(12.0f) * f, svb.s0);
        }
        int M3 = ul.M(36.0f);
        rectF.set((getMeasuredWidth() - M3) / 2, i4, (getMeasuredWidth() + M3) / 2, ul.M(4.0f) + i4);
        svb.s0.setColor(svb.w0(svb.xj, icbVar.H0));
        svb.s0.setAlpha((int) (Math.max(0.0f, Math.min(1.0f, (i4 - ul.m) / ul.M(16.0f))) * r1.getAlpha()));
        canvas.drawRoundRect(rectF, ul.M(2.0f), ul.M(2.0f), svb.s0);
        boolean z = i > ul.m / 2;
        Boolean bool = this.d;
        if (bool == null || bool.booleanValue() != z) {
            boolean z2 = ul.B(svb.w0(svb.h5, icbVar.H0)) > 0.721f;
            boolean z3 = ul.B(svb.v(svb.w0(svb.s8, icbVar.H0), 855638016)) > 0.721f;
            this.d = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            ul.p3(icbVar.getWindow(), z2);
        }
        if (i > 0) {
            svb.s0.setColor(svb.w0(svb.h5, icbVar.H0));
            canvas.drawRect(icbVar.s0, ul.m - i, getMeasuredWidth() - icbVar.s0, ul.m, svb.s0);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            icb icbVar = this.e;
            if (icbVar.U1 != 0 && motionEvent.getY() < icbVar.U1) {
                icbVar.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = this.a;
        int i6 = i3 - i;
        icb icbVar = this.e;
        if (i5 != i6) {
            this.a = i6;
            ecb ecbVar = icbVar.j1;
            if (ecbVar != null && icbVar.M1 != null) {
                ecbVar.f();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        icbVar.P0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int max;
        int i3;
        int i4;
        int size = View.MeasureSpec.getSize(i2);
        icb icbVar = this.e;
        ArrayList arrayList = icbVar.N1;
        icbVar.W1 = true;
        int i5 = icbVar.s0;
        setPadding(i5, ul.m, i5, 0);
        icbVar.W1 = false;
        if (icbVar.F0()) {
            int measuredWidth = icbVar.i1.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = ul.q.x;
            }
            icbVar.j1.d = Math.max(1, measuredWidth / ul.M(ul.Q1() ? 60.0f : 45.0f));
            int size2 = (View.MeasureSpec.getSize(i) - ul.M(36.0f)) / icbVar.j1.d;
            icbVar.E1 = size2;
            icbVar.F1 = size2;
        } else {
            icbVar.j1.d = 5;
            icbVar.E1 = (View.MeasureSpec.getSize(i) - ul.M(36.0f)) / icbVar.j1.d;
            icbVar.F1 = ul.M(82.0f);
        }
        float f = icbVar.j1.d;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) icbVar.i1.getLayoutParams();
        if (arrayList != null) {
            i4 = (Math.max(3, (int) Math.ceil(arrayList.size() / f)) * icbVar.F1) + ul.M(48.0f) + marginLayoutParams.bottomMargin + icbVar.r0 + ul.m;
        } else {
            if (icbVar.M1 != null) {
                i3 = (icbVar.j1.n * icbVar.F1) + (icbVar.M1.size() * ul.M(60.0f)) + ul.M(8.0f) + marginLayoutParams.bottomMargin + icbVar.r0;
                max = ul.M(24.0f);
            } else {
                max = (Math.max(icbVar.F0() ? 2 : 3, icbVar.I1 != null ? (int) Math.ceil(r4.documents.size() / f) : 0) * icbVar.F1) + ul.M(48.0f) + marginLayoutParams.bottomMargin + icbVar.r0;
                i3 = ul.m;
            }
            i4 = i3 + max;
        }
        if (icbVar.F0()) {
            i4 = (int) ((icbVar.F1 * 0.15f) + i4);
        }
        float f2 = size / 5.0f;
        int i6 = ((double) i4) < ((double) f2) * 3.2d ? 0 : (int) (f2 * 2.0f);
        if (i6 != 0 && i4 < size) {
            i6 -= size - i4;
        }
        if (i6 == 0) {
            i6 = icbVar.r0;
        }
        if (icbVar.M1 != null) {
            i6 += ul.M(8.0f);
        }
        if (icbVar.i1.getPaddingTop() != i6) {
            icbVar.W1 = true;
            icbVar.i1.setPadding(ul.M(10.0f), i6, ul.M(10.0f), ul.M(8.0f));
            icbVar.A1.setPadding(0, i6, 0, 0);
            icbVar.W1 = false;
        }
        this.c = i4 >= size;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min(i4, size), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.e.I && super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.e.W1) {
            return;
        }
        super.requestLayout();
    }
}
