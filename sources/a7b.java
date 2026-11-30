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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class a7b extends FrameLayout {
    public int a;
    public final RectF b;
    public boolean c;
    public Boolean d;
    public final /* synthetic */ i7b e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a7b(i7b i7bVar, Context context) {
        super(context);
        this.e = i7bVar;
        this.b = new RectF();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        i7b i7bVar = this.e;
        int M = gl.M(6.0f) + (i7bVar.Y1 - i7bVar.t0);
        int M2 = (i7bVar.Y1 - i7bVar.t0) - gl.M(13.0f);
        int i2 = gl.m;
        int i3 = M2 + i2;
        int i4 = M + i2;
        if (this.c) {
            int i5 = i7bVar.t0;
            int i6 = i2 << 1;
            if (i3 + i5 < i6) {
                i3 -= Math.min(i2, (i6 - i3) - i5);
                f = 1.0f - Math.min(1.0f, (r3 << 1) / gl.m);
            } else {
                f = 1.0f;
            }
            int i7 = i7bVar.t0;
            int i8 = i3 + i7;
            int i9 = gl.m;
            i = i8 < i9 ? Math.min(i9, (i9 - i3) - i7) : 0;
        } else {
            i = 0;
            f = 1.0f;
        }
        i7bVar.s0.setBounds(0, i3, getMeasuredWidth(), getMeasuredHeight());
        i7bVar.s0.draw(canvas);
        RectF rectF = this.b;
        if (f != 1.0f) {
            pqb.s0.setColor(pqb.v0(pqb.h5, i7bVar.J0));
            rectF.set(i7bVar.u0, i7bVar.t0 + i3, getMeasuredWidth() - i7bVar.u0, gl.M(24.0f) + i7bVar.t0 + i3);
            canvas.drawRoundRect(rectF, gl.M(12.0f) * f, gl.M(12.0f) * f, pqb.s0);
        }
        int M3 = gl.M(36.0f);
        rectF.set((getMeasuredWidth() - M3) / 2, i4, (getMeasuredWidth() + M3) / 2, gl.M(4.0f) + i4);
        pqb.s0.setColor(pqb.v0(pqb.zj, i7bVar.J0));
        pqb.s0.setAlpha((int) (Math.max(0.0f, Math.min(1.0f, (i4 - gl.m) / gl.M(16.0f))) * r1.getAlpha()));
        canvas.drawRoundRect(rectF, gl.M(2.0f), gl.M(2.0f), pqb.s0);
        boolean z = i > gl.m / 2;
        Boolean bool = this.d;
        if (bool == null || bool.booleanValue() != z) {
            boolean z2 = gl.B(pqb.v0(pqb.h5, i7bVar.J0)) > 0.721f;
            boolean z3 = gl.B(pqb.v(pqb.v0(pqb.s8, i7bVar.J0), 855638016)) > 0.721f;
            this.d = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            gl.o3(i7bVar.getWindow(), z2);
        }
        if (i > 0) {
            pqb.s0.setColor(pqb.v0(pqb.h5, i7bVar.J0));
            canvas.drawRect(i7bVar.u0, gl.m - i, getMeasuredWidth() - i7bVar.u0, gl.m, pqb.s0);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            i7b i7bVar = this.e;
            if (i7bVar.Y1 != 0 && motionEvent.getY() < i7bVar.Y1) {
                i7bVar.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = this.a;
        int i6 = i3 - i;
        i7b i7bVar = this.e;
        if (i5 != i6) {
            this.a = i6;
            e7b e7bVar = i7bVar.n1;
            if (e7bVar != null && i7bVar.Q1 != null) {
                e7bVar.f();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        i7bVar.V0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int max;
        int i3;
        int i4;
        int size = View.MeasureSpec.getSize(i2);
        i7b i7bVar = this.e;
        ArrayList arrayList = i7bVar.R1;
        i7bVar.a2 = true;
        int i5 = i7bVar.u0;
        setPadding(i5, gl.m, i5, 0);
        i7bVar.a2 = false;
        if (i7bVar.L0()) {
            int measuredWidth = i7bVar.m1.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = gl.q.x;
            }
            i7bVar.n1.d = Math.max(1, measuredWidth / gl.M(gl.P1() ? 60.0f : 45.0f));
            int size2 = (View.MeasureSpec.getSize(i) - gl.M(36.0f)) / i7bVar.n1.d;
            i7bVar.I1 = size2;
            i7bVar.J1 = size2;
        } else {
            i7bVar.n1.d = 5;
            i7bVar.I1 = (View.MeasureSpec.getSize(i) - gl.M(36.0f)) / i7bVar.n1.d;
            i7bVar.J1 = gl.M(82.0f);
        }
        float f = i7bVar.n1.d;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) i7bVar.m1.getLayoutParams();
        if (arrayList != null) {
            i4 = (Math.max(3, (int) Math.ceil(arrayList.size() / f)) * i7bVar.J1) + gl.M(48.0f) + marginLayoutParams.bottomMargin + i7bVar.t0 + gl.m;
        } else {
            if (i7bVar.Q1 != null) {
                i3 = (i7bVar.n1.n * i7bVar.J1) + (i7bVar.Q1.size() * gl.M(60.0f)) + gl.M(8.0f) + marginLayoutParams.bottomMargin + i7bVar.t0;
                max = gl.M(24.0f);
            } else {
                max = (Math.max(i7bVar.L0() ? 2 : 3, i7bVar.M1 != null ? (int) Math.ceil(r4.documents.size() / f) : 0) * i7bVar.J1) + gl.M(48.0f) + marginLayoutParams.bottomMargin + i7bVar.t0;
                i3 = gl.m;
            }
            i4 = i3 + max;
        }
        if (i7bVar.L0()) {
            i4 = (int) ((i7bVar.J1 * 0.15f) + i4);
        }
        float f2 = size / 5.0f;
        int i6 = ((double) i4) < ((double) f2) * 3.2d ? 0 : (int) (f2 * 2.0f);
        if (i6 != 0 && i4 < size) {
            i6 -= size - i4;
        }
        if (i6 == 0) {
            i6 = i7bVar.t0;
        }
        if (i7bVar.Q1 != null) {
            i6 += gl.M(8.0f);
        }
        if (i7bVar.m1.getPaddingTop() != i6) {
            i7bVar.a2 = true;
            i7bVar.m1.setPadding(gl.M(10.0f), i6, gl.M(10.0f), gl.M(8.0f));
            i7bVar.E1.setPadding(0, i6, 0, 0);
            i7bVar.a2 = false;
        }
        this.c = i4 >= size;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min(i4, size), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.e.J && super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.e.a2) {
            return;
        }
        super.requestLayout();
    }
}
