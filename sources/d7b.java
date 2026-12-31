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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class d7b extends FrameLayout {
    public int a;
    public final RectF b;
    public boolean c;
    public Boolean d;
    public final /* synthetic */ l7b e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d7b(l7b l7bVar, Context context) {
        super(context);
        this.e = l7bVar;
        this.b = new RectF();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        l7b l7bVar = this.e;
        int M = pm.M(6.0f) + (l7bVar.X1 - l7bVar.u0);
        int M2 = (l7bVar.X1 - l7bVar.u0) - pm.M(13.0f);
        int i2 = pm.m;
        int i3 = M2 + i2;
        int i4 = M + i2;
        if (this.c) {
            int i5 = l7bVar.u0;
            int i6 = i2 << 1;
            if (i3 + i5 < i6) {
                i3 -= Math.min(i2, (i6 - i3) - i5);
                f = 1.0f - Math.min(1.0f, (r3 << 1) / pm.m);
            } else {
                f = 1.0f;
            }
            int i7 = l7bVar.u0;
            int i8 = i3 + i7;
            int i9 = pm.m;
            i = i8 < i9 ? Math.min(i9, (i9 - i3) - i7) : 0;
        } else {
            i = 0;
            f = 1.0f;
        }
        l7bVar.t0.setBounds(0, i3, getMeasuredWidth(), getMeasuredHeight());
        l7bVar.t0.draw(canvas);
        RectF rectF = this.b;
        if (f != 1.0f) {
            ave.q0.setColor(ave.u0(ave.b5, l7bVar.K0));
            rectF.set(l7bVar.v0, l7bVar.u0 + i3, getMeasuredWidth() - l7bVar.v0, pm.M(24.0f) + l7bVar.u0 + i3);
            canvas.drawRoundRect(rectF, pm.M(12.0f) * f, pm.M(12.0f) * f, ave.q0);
        }
        int M3 = pm.M(36.0f);
        rectF.set((getMeasuredWidth() - M3) / 2, i4, (getMeasuredWidth() + M3) / 2, pm.M(4.0f) + i4);
        ave.q0.setColor(ave.u0(ave.rj, l7bVar.K0));
        ave.q0.setAlpha((int) (Math.max(0.0f, Math.min(1.0f, (i4 - pm.m) / pm.M(16.0f))) * r1.getAlpha()));
        canvas.drawRoundRect(rectF, pm.M(2.0f), pm.M(2.0f), ave.q0);
        boolean z = i > pm.m / 2;
        Boolean bool = this.d;
        if (bool == null || bool.booleanValue() != z) {
            boolean z2 = pm.B(ave.u0(ave.b5, l7bVar.K0)) > 0.721f;
            boolean z3 = pm.B(ave.s(ave.u0(ave.m8, l7bVar.K0), 855638016)) > 0.721f;
            this.d = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            pm.s3(l7bVar.getWindow(), z2);
        }
        if (i > 0) {
            ave.q0.setColor(ave.u0(ave.b5, l7bVar.K0));
            canvas.drawRect(l7bVar.v0, pm.m - i, getMeasuredWidth() - l7bVar.v0, pm.m, ave.q0);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            l7b l7bVar = this.e;
            if (l7bVar.X1 != 0 && motionEvent.getY() < l7bVar.X1) {
                l7bVar.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = this.a;
        int i6 = i3 - i;
        l7b l7bVar = this.e;
        if (i5 != i6) {
            this.a = i6;
            h7b h7bVar = l7bVar.m1;
            if (h7bVar != null && l7bVar.P1 != null) {
                h7bVar.f();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        l7bVar.Q0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int max;
        int i3;
        int i4;
        int size = View.MeasureSpec.getSize(i2);
        l7b l7bVar = this.e;
        ArrayList arrayList = l7bVar.Q1;
        l7bVar.Z1 = true;
        int i5 = l7bVar.v0;
        setPadding(i5, pm.m, i5, 0);
        l7bVar.Z1 = false;
        if (l7bVar.F0()) {
            int measuredWidth = l7bVar.l1.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = pm.q.x;
            }
            l7bVar.m1.d = Math.max(1, measuredWidth / pm.M(pm.S1() ? 60.0f : 45.0f));
            int size2 = (View.MeasureSpec.getSize(i) - pm.M(36.0f)) / l7bVar.m1.d;
            l7bVar.H1 = size2;
            l7bVar.I1 = size2;
        } else {
            l7bVar.m1.d = 5;
            l7bVar.H1 = (View.MeasureSpec.getSize(i) - pm.M(36.0f)) / l7bVar.m1.d;
            l7bVar.I1 = pm.M(82.0f);
        }
        float f = l7bVar.m1.d;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) l7bVar.l1.getLayoutParams();
        if (arrayList != null) {
            i4 = (Math.max(3, (int) Math.ceil(arrayList.size() / f)) * l7bVar.I1) + pm.M(48.0f) + marginLayoutParams.bottomMargin + l7bVar.u0 + pm.m;
        } else {
            if (l7bVar.P1 != null) {
                i3 = (l7bVar.m1.n * l7bVar.I1) + (l7bVar.P1.size() * pm.M(60.0f)) + pm.M(8.0f) + marginLayoutParams.bottomMargin + l7bVar.u0;
                max = pm.M(24.0f);
            } else {
                max = (Math.max(l7bVar.F0() ? 2 : 3, l7bVar.L1 != null ? (int) Math.ceil(r4.documents.size() / f) : 0) * l7bVar.I1) + pm.M(48.0f) + marginLayoutParams.bottomMargin + l7bVar.u0;
                i3 = pm.m;
            }
            i4 = i3 + max;
        }
        if (l7bVar.F0()) {
            i4 = (int) ((l7bVar.I1 * 0.15f) + i4);
        }
        float f2 = size / 5.0f;
        int i6 = ((double) i4) < ((double) f2) * 3.2d ? 0 : (int) (f2 * 2.0f);
        if (i6 != 0 && i4 < size) {
            i6 -= size - i4;
        }
        if (i6 == 0) {
            i6 = l7bVar.u0;
        }
        if (l7bVar.P1 != null) {
            i6 += pm.M(8.0f);
        }
        if (l7bVar.l1.getPaddingTop() != i6) {
            l7bVar.Z1 = true;
            l7bVar.l1.setPadding(pm.M(10.0f), i6, pm.M(10.0f), pm.M(8.0f));
            l7bVar.D1.setPadding(0, i6, 0, 0);
            l7bVar.Z1 = false;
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
