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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class tnb extends FrameLayout {
    public int a;
    public final RectF b;
    public boolean c;
    public Boolean d;
    public final /* synthetic */ bob e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tnb(bob bobVar, Context context) {
        super(context);
        this.e = bobVar;
        this.b = new RectF();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        bob bobVar = this.e;
        int M = an.M(6.0f) + (bobVar.X1 - bobVar.u0);
        int M2 = (bobVar.X1 - bobVar.u0) - an.M(13.0f);
        int i2 = an.m;
        int i3 = M2 + i2;
        int i4 = M + i2;
        if (this.c) {
            int i5 = bobVar.u0;
            int i6 = i2 << 1;
            if (i3 + i5 < i6) {
                i3 -= Math.min(i2, (i6 - i3) - i5);
                f = 1.0f - Math.min(1.0f, (r3 << 1) / an.m);
            } else {
                f = 1.0f;
            }
            int i7 = bobVar.u0;
            int i8 = i3 + i7;
            int i9 = an.m;
            i = i8 < i9 ? Math.min(i9, (i9 - i3) - i7) : 0;
        } else {
            i = 0;
            f = 1.0f;
        }
        bobVar.t0.setBounds(0, i3, getMeasuredWidth(), getMeasuredHeight());
        bobVar.t0.draw(canvas);
        RectF rectF = this.b;
        if (f != 1.0f) {
            ord.q0.setColor(ord.u0(ord.b5, bobVar.K0));
            rectF.set(bobVar.v0, bobVar.u0 + i3, getMeasuredWidth() - bobVar.v0, an.M(24.0f) + bobVar.u0 + i3);
            canvas.drawRoundRect(rectF, an.M(12.0f) * f, an.M(12.0f) * f, ord.q0);
        }
        int M3 = an.M(36.0f);
        rectF.set((getMeasuredWidth() - M3) / 2, i4, (getMeasuredWidth() + M3) / 2, an.M(4.0f) + i4);
        ord.q0.setColor(ord.u0(ord.rj, bobVar.K0));
        ord.q0.setAlpha((int) (Math.max(0.0f, Math.min(1.0f, (i4 - an.m) / an.M(16.0f))) * r1.getAlpha()));
        canvas.drawRoundRect(rectF, an.M(2.0f), an.M(2.0f), ord.q0);
        boolean z = i > an.m / 2;
        Boolean bool = this.d;
        if (bool == null || bool.booleanValue() != z) {
            boolean z2 = an.B(ord.u0(ord.b5, bobVar.K0)) > 0.721f;
            boolean z3 = an.B(ord.s(ord.u0(ord.m8, bobVar.K0), 855638016)) > 0.721f;
            this.d = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            an.s3(bobVar.getWindow(), z2);
        }
        if (i > 0) {
            ord.q0.setColor(ord.u0(ord.b5, bobVar.K0));
            canvas.drawRect(bobVar.v0, an.m - i, getMeasuredWidth() - bobVar.v0, an.m, ord.q0);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            bob bobVar = this.e;
            if (bobVar.X1 != 0 && motionEvent.getY() < bobVar.X1) {
                bobVar.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = this.a;
        int i6 = i3 - i;
        bob bobVar = this.e;
        if (i5 != i6) {
            this.a = i6;
            xnb xnbVar = bobVar.m1;
            if (xnbVar != null && bobVar.P1 != null) {
                xnbVar.f();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        bobVar.Q0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int max;
        int i3;
        int i4;
        int size = View.MeasureSpec.getSize(i2);
        bob bobVar = this.e;
        ArrayList arrayList = bobVar.Q1;
        bobVar.Z1 = true;
        int i5 = bobVar.v0;
        setPadding(i5, an.m, i5, 0);
        bobVar.Z1 = false;
        if (bobVar.G0()) {
            int measuredWidth = bobVar.l1.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = an.q.x;
            }
            bobVar.m1.d = Math.max(1, measuredWidth / an.M(an.S1() ? 60.0f : 45.0f));
            int size2 = (View.MeasureSpec.getSize(i) - an.M(36.0f)) / bobVar.m1.d;
            bobVar.H1 = size2;
            bobVar.I1 = size2;
        } else {
            bobVar.m1.d = 5;
            bobVar.H1 = (View.MeasureSpec.getSize(i) - an.M(36.0f)) / bobVar.m1.d;
            bobVar.I1 = an.M(82.0f);
        }
        float f = bobVar.m1.d;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) bobVar.l1.getLayoutParams();
        if (arrayList != null) {
            i4 = (Math.max(3, (int) Math.ceil(arrayList.size() / f)) * bobVar.I1) + an.M(48.0f) + marginLayoutParams.bottomMargin + bobVar.u0 + an.m;
        } else {
            if (bobVar.P1 != null) {
                i3 = (bobVar.m1.n * bobVar.I1) + (bobVar.P1.size() * an.M(60.0f)) + an.M(8.0f) + marginLayoutParams.bottomMargin + bobVar.u0;
                max = an.M(24.0f);
            } else {
                max = (Math.max(bobVar.G0() ? 2 : 3, bobVar.L1 != null ? (int) Math.ceil(r4.documents.size() / f) : 0) * bobVar.I1) + an.M(48.0f) + marginLayoutParams.bottomMargin + bobVar.u0;
                i3 = an.m;
            }
            i4 = i3 + max;
        }
        if (bobVar.G0()) {
            i4 = (int) ((bobVar.I1 * 0.15f) + i4);
        }
        float f2 = size / 5.0f;
        int i6 = ((double) i4) < ((double) f2) * 3.2d ? 0 : (int) (f2 * 2.0f);
        if (i6 != 0 && i4 < size) {
            i6 -= size - i4;
        }
        if (i6 == 0) {
            i6 = bobVar.u0;
        }
        if (bobVar.P1 != null) {
            i6 += an.M(8.0f);
        }
        if (bobVar.l1.getPaddingTop() != i6) {
            bobVar.Z1 = true;
            bobVar.l1.setPadding(an.M(10.0f), i6, an.M(10.0f), an.M(8.0f));
            bobVar.D1.setPadding(0, i6, 0, 0);
            bobVar.Z1 = false;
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
