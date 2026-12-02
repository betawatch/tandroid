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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class fab extends FrameLayout {
    public int a;
    public final RectF b;
    public boolean c;
    public Boolean d;
    public final /* synthetic */ nab e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fab(nab nabVar, Context context) {
        super(context);
        this.e = nabVar;
        this.b = new RectF();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        nab nabVar = this.e;
        int M = ol.M(6.0f) + (nabVar.U1 - nabVar.r0);
        int M2 = (nabVar.U1 - nabVar.r0) - ol.M(13.0f);
        int i2 = ol.m;
        int i3 = M2 + i2;
        int i4 = M + i2;
        if (this.c) {
            int i5 = nabVar.r0;
            int i6 = i2 << 1;
            if (i3 + i5 < i6) {
                i3 -= Math.min(i2, (i6 - i3) - i5);
                f = 1.0f - Math.min(1.0f, (r3 << 1) / ol.m);
            } else {
                f = 1.0f;
            }
            int i7 = nabVar.r0;
            int i8 = i3 + i7;
            int i9 = ol.m;
            i = i8 < i9 ? Math.min(i9, (i9 - i3) - i7) : 0;
        } else {
            i = 0;
            f = 1.0f;
        }
        nabVar.q0.setBounds(0, i3, getMeasuredWidth(), getMeasuredHeight());
        nabVar.q0.draw(canvas);
        RectF rectF = this.b;
        if (f != 1.0f) {
            xtb.s0.setColor(xtb.v0(xtb.h5, nabVar.H0));
            rectF.set(nabVar.s0, nabVar.r0 + i3, getMeasuredWidth() - nabVar.s0, ol.M(24.0f) + nabVar.r0 + i3);
            canvas.drawRoundRect(rectF, ol.M(12.0f) * f, ol.M(12.0f) * f, xtb.s0);
        }
        int M3 = ol.M(36.0f);
        rectF.set((getMeasuredWidth() - M3) / 2, i4, (getMeasuredWidth() + M3) / 2, ol.M(4.0f) + i4);
        xtb.s0.setColor(xtb.v0(xtb.zj, nabVar.H0));
        xtb.s0.setAlpha((int) (Math.max(0.0f, Math.min(1.0f, (i4 - ol.m) / ol.M(16.0f))) * r1.getAlpha()));
        canvas.drawRoundRect(rectF, ol.M(2.0f), ol.M(2.0f), xtb.s0);
        boolean z = i > ol.m / 2;
        Boolean bool = this.d;
        if (bool == null || bool.booleanValue() != z) {
            boolean z2 = ol.B(xtb.v0(xtb.h5, nabVar.H0)) > 0.721f;
            boolean z3 = ol.B(xtb.v(xtb.v0(xtb.s8, nabVar.H0), 855638016)) > 0.721f;
            this.d = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            ol.o3(nabVar.getWindow(), z2);
        }
        if (i > 0) {
            xtb.s0.setColor(xtb.v0(xtb.h5, nabVar.H0));
            canvas.drawRect(nabVar.s0, ol.m - i, getMeasuredWidth() - nabVar.s0, ol.m, xtb.s0);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            nab nabVar = this.e;
            if (nabVar.U1 != 0 && motionEvent.getY() < nabVar.U1) {
                nabVar.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = this.a;
        int i6 = i3 - i;
        nab nabVar = this.e;
        if (i5 != i6) {
            this.a = i6;
            jab jabVar = nabVar.j1;
            if (jabVar != null && nabVar.M1 != null) {
                jabVar.f();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        nabVar.P0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int max;
        int i3;
        int i4;
        int size = View.MeasureSpec.getSize(i2);
        nab nabVar = this.e;
        ArrayList arrayList = nabVar.N1;
        nabVar.W1 = true;
        int i5 = nabVar.s0;
        setPadding(i5, ol.m, i5, 0);
        nabVar.W1 = false;
        if (nabVar.F0()) {
            int measuredWidth = nabVar.i1.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = ol.q.x;
            }
            nabVar.j1.d = Math.max(1, measuredWidth / ol.M(ol.P1() ? 60.0f : 45.0f));
            int size2 = (View.MeasureSpec.getSize(i) - ol.M(36.0f)) / nabVar.j1.d;
            nabVar.E1 = size2;
            nabVar.F1 = size2;
        } else {
            nabVar.j1.d = 5;
            nabVar.E1 = (View.MeasureSpec.getSize(i) - ol.M(36.0f)) / nabVar.j1.d;
            nabVar.F1 = ol.M(82.0f);
        }
        float f = nabVar.j1.d;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) nabVar.i1.getLayoutParams();
        if (arrayList != null) {
            i4 = (Math.max(3, (int) Math.ceil(arrayList.size() / f)) * nabVar.F1) + ol.M(48.0f) + marginLayoutParams.bottomMargin + nabVar.r0 + ol.m;
        } else {
            if (nabVar.M1 != null) {
                i3 = (nabVar.j1.n * nabVar.F1) + (nabVar.M1.size() * ol.M(60.0f)) + ol.M(8.0f) + marginLayoutParams.bottomMargin + nabVar.r0;
                max = ol.M(24.0f);
            } else {
                max = (Math.max(nabVar.F0() ? 2 : 3, nabVar.I1 != null ? (int) Math.ceil(r4.documents.size() / f) : 0) * nabVar.F1) + ol.M(48.0f) + marginLayoutParams.bottomMargin + nabVar.r0;
                i3 = ol.m;
            }
            i4 = i3 + max;
        }
        if (nabVar.F0()) {
            i4 = (int) ((nabVar.F1 * 0.15f) + i4);
        }
        float f2 = size / 5.0f;
        int i6 = ((double) i4) < ((double) f2) * 3.2d ? 0 : (int) (f2 * 2.0f);
        if (i6 != 0 && i4 < size) {
            i6 -= size - i4;
        }
        if (i6 == 0) {
            i6 = nabVar.r0;
        }
        if (nabVar.M1 != null) {
            i6 += ol.M(8.0f);
        }
        if (nabVar.i1.getPaddingTop() != i6) {
            nabVar.W1 = true;
            nabVar.i1.setPadding(ol.M(10.0f), i6, ol.M(10.0f), ol.M(8.0f));
            nabVar.A1.setPadding(0, i6, 0, 0);
            nabVar.W1 = false;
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
