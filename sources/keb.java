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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class keb extends FrameLayout {
    public int a;
    public final RectF b;
    public boolean c;
    public Boolean d;
    public final /* synthetic */ seb e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public keb(seb sebVar, Context context) {
        super(context);
        this.e = sebVar;
        this.b = new RectF();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        seb sebVar = this.e;
        int M = bm.M(6.0f) + (sebVar.U1 - sebVar.r0);
        int M2 = (sebVar.U1 - sebVar.r0) - bm.M(13.0f);
        int i2 = bm.m;
        int i3 = M2 + i2;
        int i4 = M + i2;
        if (this.c) {
            int i5 = sebVar.r0;
            int i6 = i2 << 1;
            if (i3 + i5 < i6) {
                i3 -= Math.min(i2, (i6 - i3) - i5);
                f = 1.0f - Math.min(1.0f, (r3 << 1) / bm.m);
            } else {
                f = 1.0f;
            }
            int i7 = sebVar.r0;
            int i8 = i3 + i7;
            int i9 = bm.m;
            i = i8 < i9 ? Math.min(i9, (i9 - i3) - i7) : 0;
        } else {
            i = 0;
            f = 1.0f;
        }
        sebVar.q0.setBounds(0, i3, getMeasuredWidth(), getMeasuredHeight());
        sebVar.q0.draw(canvas);
        RectF rectF = this.b;
        if (f != 1.0f) {
            gyb.q0.setColor(gyb.u0(gyb.b5, sebVar.H0));
            rectF.set(sebVar.s0, sebVar.r0 + i3, getMeasuredWidth() - sebVar.s0, bm.M(24.0f) + sebVar.r0 + i3);
            canvas.drawRoundRect(rectF, bm.M(12.0f) * f, bm.M(12.0f) * f, gyb.q0);
        }
        int M3 = bm.M(36.0f);
        rectF.set((getMeasuredWidth() - M3) / 2, i4, (getMeasuredWidth() + M3) / 2, bm.M(4.0f) + i4);
        gyb.q0.setColor(gyb.u0(gyb.rj, sebVar.H0));
        gyb.q0.setAlpha((int) (Math.max(0.0f, Math.min(1.0f, (i4 - bm.m) / bm.M(16.0f))) * r1.getAlpha()));
        canvas.drawRoundRect(rectF, bm.M(2.0f), bm.M(2.0f), gyb.q0);
        boolean z = i > bm.m / 2;
        Boolean bool = this.d;
        if (bool == null || bool.booleanValue() != z) {
            boolean z2 = bm.B(gyb.u0(gyb.b5, sebVar.H0)) > 0.721f;
            boolean z3 = bm.B(gyb.s(gyb.u0(gyb.m8, sebVar.H0), 855638016)) > 0.721f;
            this.d = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            bm.q3(sebVar.getWindow(), z2);
        }
        if (i > 0) {
            gyb.q0.setColor(gyb.u0(gyb.b5, sebVar.H0));
            canvas.drawRect(sebVar.s0, bm.m - i, getMeasuredWidth() - sebVar.s0, bm.m, gyb.q0);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            seb sebVar = this.e;
            if (sebVar.U1 != 0 && motionEvent.getY() < sebVar.U1) {
                sebVar.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = this.a;
        int i6 = i3 - i;
        seb sebVar = this.e;
        if (i5 != i6) {
            this.a = i6;
            oeb oebVar = sebVar.j1;
            if (oebVar != null && sebVar.M1 != null) {
                oebVar.f();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        sebVar.P0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int max;
        int i3;
        int i4;
        int size = View.MeasureSpec.getSize(i2);
        seb sebVar = this.e;
        ArrayList arrayList = sebVar.N1;
        sebVar.W1 = true;
        int i5 = sebVar.s0;
        setPadding(i5, bm.m, i5, 0);
        sebVar.W1 = false;
        if (sebVar.F0()) {
            int measuredWidth = sebVar.i1.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = bm.q.x;
            }
            sebVar.j1.d = Math.max(1, measuredWidth / bm.M(bm.R1() ? 60.0f : 45.0f));
            int size2 = (View.MeasureSpec.getSize(i) - bm.M(36.0f)) / sebVar.j1.d;
            sebVar.E1 = size2;
            sebVar.F1 = size2;
        } else {
            sebVar.j1.d = 5;
            sebVar.E1 = (View.MeasureSpec.getSize(i) - bm.M(36.0f)) / sebVar.j1.d;
            sebVar.F1 = bm.M(82.0f);
        }
        float f = sebVar.j1.d;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) sebVar.i1.getLayoutParams();
        if (arrayList != null) {
            i4 = (Math.max(3, (int) Math.ceil(arrayList.size() / f)) * sebVar.F1) + bm.M(48.0f) + marginLayoutParams.bottomMargin + sebVar.r0 + bm.m;
        } else {
            if (sebVar.M1 != null) {
                i3 = (sebVar.j1.n * sebVar.F1) + (sebVar.M1.size() * bm.M(60.0f)) + bm.M(8.0f) + marginLayoutParams.bottomMargin + sebVar.r0;
                max = bm.M(24.0f);
            } else {
                max = (Math.max(sebVar.F0() ? 2 : 3, sebVar.I1 != null ? (int) Math.ceil(r4.documents.size() / f) : 0) * sebVar.F1) + bm.M(48.0f) + marginLayoutParams.bottomMargin + sebVar.r0;
                i3 = bm.m;
            }
            i4 = i3 + max;
        }
        if (sebVar.F0()) {
            i4 = (int) ((sebVar.F1 * 0.15f) + i4);
        }
        float f2 = size / 5.0f;
        int i6 = ((double) i4) < ((double) f2) * 3.2d ? 0 : (int) (f2 * 2.0f);
        if (i6 != 0 && i4 < size) {
            i6 -= size - i4;
        }
        if (i6 == 0) {
            i6 = sebVar.r0;
        }
        if (sebVar.M1 != null) {
            i6 += bm.M(8.0f);
        }
        if (sebVar.i1.getPaddingTop() != i6) {
            sebVar.W1 = true;
            sebVar.i1.setPadding(bm.M(10.0f), i6, bm.M(10.0f), bm.M(8.0f));
            sebVar.A1.setPadding(0, i6, 0, 0);
            sebVar.W1 = false;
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
