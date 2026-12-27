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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class umb extends FrameLayout {
    public int a;
    public final RectF b;
    public boolean c;
    public Boolean d;
    public final /* synthetic */ cnb e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public umb(cnb cnbVar, Context context) {
        super(context);
        this.e = cnbVar;
        this.b = new RectF();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        cnb cnbVar = this.e;
        int M = an.M(6.0f) + (cnbVar.X1 - cnbVar.u0);
        int M2 = (cnbVar.X1 - cnbVar.u0) - an.M(13.0f);
        int i2 = an.m;
        int i3 = M2 + i2;
        int i4 = M + i2;
        if (this.c) {
            int i5 = cnbVar.u0;
            int i6 = i2 << 1;
            if (i3 + i5 < i6) {
                i3 -= Math.min(i2, (i6 - i3) - i5);
                f = 1.0f - Math.min(1.0f, (r3 << 1) / an.m);
            } else {
                f = 1.0f;
            }
            int i7 = cnbVar.u0;
            int i8 = i3 + i7;
            int i9 = an.m;
            i = i8 < i9 ? Math.min(i9, (i9 - i3) - i7) : 0;
        } else {
            i = 0;
            f = 1.0f;
        }
        cnbVar.t0.setBounds(0, i3, getMeasuredWidth(), getMeasuredHeight());
        cnbVar.t0.draw(canvas);
        RectF rectF = this.b;
        if (f != 1.0f) {
            fqd.q0.setColor(fqd.u0(fqd.b5, cnbVar.K0));
            rectF.set(cnbVar.v0, cnbVar.u0 + i3, getMeasuredWidth() - cnbVar.v0, an.M(24.0f) + cnbVar.u0 + i3);
            canvas.drawRoundRect(rectF, an.M(12.0f) * f, an.M(12.0f) * f, fqd.q0);
        }
        int M3 = an.M(36.0f);
        rectF.set((getMeasuredWidth() - M3) / 2, i4, (getMeasuredWidth() + M3) / 2, an.M(4.0f) + i4);
        fqd.q0.setColor(fqd.u0(fqd.rj, cnbVar.K0));
        fqd.q0.setAlpha((int) (Math.max(0.0f, Math.min(1.0f, (i4 - an.m) / an.M(16.0f))) * r1.getAlpha()));
        canvas.drawRoundRect(rectF, an.M(2.0f), an.M(2.0f), fqd.q0);
        boolean z = i > an.m / 2;
        Boolean bool = this.d;
        if (bool == null || bool.booleanValue() != z) {
            boolean z2 = an.B(fqd.u0(fqd.b5, cnbVar.K0)) > 0.721f;
            boolean z3 = an.B(fqd.s(fqd.u0(fqd.m8, cnbVar.K0), 855638016)) > 0.721f;
            this.d = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            an.s3(cnbVar.getWindow(), z2);
        }
        if (i > 0) {
            fqd.q0.setColor(fqd.u0(fqd.b5, cnbVar.K0));
            canvas.drawRect(cnbVar.v0, an.m - i, getMeasuredWidth() - cnbVar.v0, an.m, fqd.q0);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            cnb cnbVar = this.e;
            if (cnbVar.X1 != 0 && motionEvent.getY() < cnbVar.X1) {
                cnbVar.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = this.a;
        int i6 = i3 - i;
        cnb cnbVar = this.e;
        if (i5 != i6) {
            this.a = i6;
            ymb ymbVar = cnbVar.m1;
            if (ymbVar != null && cnbVar.P1 != null) {
                ymbVar.f();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        cnbVar.Q0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int max;
        int i3;
        int i4;
        int size = View.MeasureSpec.getSize(i2);
        cnb cnbVar = this.e;
        ArrayList arrayList = cnbVar.Q1;
        cnbVar.Z1 = true;
        int i5 = cnbVar.v0;
        setPadding(i5, an.m, i5, 0);
        cnbVar.Z1 = false;
        if (cnbVar.G0()) {
            int measuredWidth = cnbVar.l1.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = an.q.x;
            }
            cnbVar.m1.d = Math.max(1, measuredWidth / an.M(an.S1() ? 60.0f : 45.0f));
            int size2 = (View.MeasureSpec.getSize(i) - an.M(36.0f)) / cnbVar.m1.d;
            cnbVar.H1 = size2;
            cnbVar.I1 = size2;
        } else {
            cnbVar.m1.d = 5;
            cnbVar.H1 = (View.MeasureSpec.getSize(i) - an.M(36.0f)) / cnbVar.m1.d;
            cnbVar.I1 = an.M(82.0f);
        }
        float f = cnbVar.m1.d;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) cnbVar.l1.getLayoutParams();
        if (arrayList != null) {
            i4 = (Math.max(3, (int) Math.ceil(arrayList.size() / f)) * cnbVar.I1) + an.M(48.0f) + marginLayoutParams.bottomMargin + cnbVar.u0 + an.m;
        } else {
            if (cnbVar.P1 != null) {
                i3 = (cnbVar.m1.n * cnbVar.I1) + (cnbVar.P1.size() * an.M(60.0f)) + an.M(8.0f) + marginLayoutParams.bottomMargin + cnbVar.u0;
                max = an.M(24.0f);
            } else {
                max = (Math.max(cnbVar.G0() ? 2 : 3, cnbVar.L1 != null ? (int) Math.ceil(r4.documents.size() / f) : 0) * cnbVar.I1) + an.M(48.0f) + marginLayoutParams.bottomMargin + cnbVar.u0;
                i3 = an.m;
            }
            i4 = i3 + max;
        }
        if (cnbVar.G0()) {
            i4 = (int) ((cnbVar.I1 * 0.15f) + i4);
        }
        float f2 = size / 5.0f;
        int i6 = ((double) i4) < ((double) f2) * 3.2d ? 0 : (int) (f2 * 2.0f);
        if (i6 != 0 && i4 < size) {
            i6 -= size - i4;
        }
        if (i6 == 0) {
            i6 = cnbVar.u0;
        }
        if (cnbVar.P1 != null) {
            i6 += an.M(8.0f);
        }
        if (cnbVar.l1.getPaddingTop() != i6) {
            cnbVar.Z1 = true;
            cnbVar.l1.setPadding(an.M(10.0f), i6, an.M(10.0f), an.M(8.0f));
            cnbVar.D1.setPadding(0, i6, 0, 0);
            cnbVar.Z1 = false;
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
