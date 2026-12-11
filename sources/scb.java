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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class scb extends FrameLayout {
    public int a;
    public final RectF b;
    public boolean c;
    public Boolean d;
    public final /* synthetic */ adb e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public scb(adb adbVar, Context context) {
        super(context);
        this.e = adbVar;
        this.b = new RectF();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        adb adbVar = this.e;
        int M = am.M(6.0f) + (adbVar.U1 - adbVar.r0);
        int M2 = (adbVar.U1 - adbVar.r0) - am.M(13.0f);
        int i2 = am.m;
        int i3 = M2 + i2;
        int i4 = M + i2;
        if (this.c) {
            int i5 = adbVar.r0;
            int i6 = i2 << 1;
            if (i3 + i5 < i6) {
                i3 -= Math.min(i2, (i6 - i3) - i5);
                f = 1.0f - Math.min(1.0f, (r3 << 1) / am.m);
            } else {
                f = 1.0f;
            }
            int i7 = adbVar.r0;
            int i8 = i3 + i7;
            int i9 = am.m;
            i = i8 < i9 ? Math.min(i9, (i9 - i3) - i7) : 0;
        } else {
            i = 0;
            f = 1.0f;
        }
        adbVar.q0.setBounds(0, i3, getMeasuredWidth(), getMeasuredHeight());
        adbVar.q0.draw(canvas);
        RectF rectF = this.b;
        if (f != 1.0f) {
            jwb.s0.setColor(jwb.w0(jwb.h5, adbVar.H0));
            rectF.set(adbVar.s0, adbVar.r0 + i3, getMeasuredWidth() - adbVar.s0, am.M(24.0f) + adbVar.r0 + i3);
            canvas.drawRoundRect(rectF, am.M(12.0f) * f, am.M(12.0f) * f, jwb.s0);
        }
        int M3 = am.M(36.0f);
        rectF.set((getMeasuredWidth() - M3) / 2, i4, (getMeasuredWidth() + M3) / 2, am.M(4.0f) + i4);
        jwb.s0.setColor(jwb.w0(jwb.xj, adbVar.H0));
        jwb.s0.setAlpha((int) (Math.max(0.0f, Math.min(1.0f, (i4 - am.m) / am.M(16.0f))) * r1.getAlpha()));
        canvas.drawRoundRect(rectF, am.M(2.0f), am.M(2.0f), jwb.s0);
        boolean z = i > am.m / 2;
        Boolean bool = this.d;
        if (bool == null || bool.booleanValue() != z) {
            boolean z2 = am.B(jwb.w0(jwb.h5, adbVar.H0)) > 0.721f;
            boolean z3 = am.B(jwb.v(jwb.w0(jwb.s8, adbVar.H0), 855638016)) > 0.721f;
            this.d = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            am.q3(adbVar.getWindow(), z2);
        }
        if (i > 0) {
            jwb.s0.setColor(jwb.w0(jwb.h5, adbVar.H0));
            canvas.drawRect(adbVar.s0, am.m - i, getMeasuredWidth() - adbVar.s0, am.m, jwb.s0);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            adb adbVar = this.e;
            if (adbVar.U1 != 0 && motionEvent.getY() < adbVar.U1) {
                adbVar.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = this.a;
        int i6 = i3 - i;
        adb adbVar = this.e;
        if (i5 != i6) {
            this.a = i6;
            wcb wcbVar = adbVar.j1;
            if (wcbVar != null && adbVar.M1 != null) {
                wcbVar.f();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        adbVar.P0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int max;
        int i3;
        int i4;
        int size = View.MeasureSpec.getSize(i2);
        adb adbVar = this.e;
        ArrayList arrayList = adbVar.N1;
        adbVar.W1 = true;
        int i5 = adbVar.s0;
        setPadding(i5, am.m, i5, 0);
        adbVar.W1 = false;
        if (adbVar.F0()) {
            int measuredWidth = adbVar.i1.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = am.q.x;
            }
            adbVar.j1.d = Math.max(1, measuredWidth / am.M(am.R1() ? 60.0f : 45.0f));
            int size2 = (View.MeasureSpec.getSize(i) - am.M(36.0f)) / adbVar.j1.d;
            adbVar.E1 = size2;
            adbVar.F1 = size2;
        } else {
            adbVar.j1.d = 5;
            adbVar.E1 = (View.MeasureSpec.getSize(i) - am.M(36.0f)) / adbVar.j1.d;
            adbVar.F1 = am.M(82.0f);
        }
        float f = adbVar.j1.d;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) adbVar.i1.getLayoutParams();
        if (arrayList != null) {
            i4 = (Math.max(3, (int) Math.ceil(arrayList.size() / f)) * adbVar.F1) + am.M(48.0f) + marginLayoutParams.bottomMargin + adbVar.r0 + am.m;
        } else {
            if (adbVar.M1 != null) {
                i3 = (adbVar.j1.n * adbVar.F1) + (adbVar.M1.size() * am.M(60.0f)) + am.M(8.0f) + marginLayoutParams.bottomMargin + adbVar.r0;
                max = am.M(24.0f);
            } else {
                max = (Math.max(adbVar.F0() ? 2 : 3, adbVar.I1 != null ? (int) Math.ceil(r4.documents.size() / f) : 0) * adbVar.F1) + am.M(48.0f) + marginLayoutParams.bottomMargin + adbVar.r0;
                i3 = am.m;
            }
            i4 = i3 + max;
        }
        if (adbVar.F0()) {
            i4 = (int) ((adbVar.F1 * 0.15f) + i4);
        }
        float f2 = size / 5.0f;
        int i6 = ((double) i4) < ((double) f2) * 3.2d ? 0 : (int) (f2 * 2.0f);
        if (i6 != 0 && i4 < size) {
            i6 -= size - i4;
        }
        if (i6 == 0) {
            i6 = adbVar.r0;
        }
        if (adbVar.M1 != null) {
            i6 += am.M(8.0f);
        }
        if (adbVar.i1.getPaddingTop() != i6) {
            adbVar.W1 = true;
            adbVar.i1.setPadding(am.M(10.0f), i6, am.M(10.0f), am.M(8.0f));
            adbVar.A1.setPadding(0, i6, 0, 0);
            adbVar.W1 = false;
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
