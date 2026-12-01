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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class l9b extends FrameLayout {
    public int a;
    public final RectF b;
    public boolean c;
    public Boolean d;
    public final /* synthetic */ t9b e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l9b(t9b t9bVar, Context context) {
        super(context);
        this.e = t9bVar;
        this.b = new RectF();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        t9b t9bVar = this.e;
        int M = gl.M(6.0f) + (t9bVar.U1 - t9bVar.r0);
        int M2 = (t9bVar.U1 - t9bVar.r0) - gl.M(13.0f);
        int i2 = gl.m;
        int i3 = M2 + i2;
        int i4 = M + i2;
        if (this.c) {
            int i5 = t9bVar.r0;
            int i6 = i2 << 1;
            if (i3 + i5 < i6) {
                i3 -= Math.min(i2, (i6 - i3) - i5);
                f = 1.0f - Math.min(1.0f, (r3 << 1) / gl.m);
            } else {
                f = 1.0f;
            }
            int i7 = t9bVar.r0;
            int i8 = i3 + i7;
            int i9 = gl.m;
            i = i8 < i9 ? Math.min(i9, (i9 - i3) - i7) : 0;
        } else {
            i = 0;
            f = 1.0f;
        }
        t9bVar.q0.setBounds(0, i3, getMeasuredWidth(), getMeasuredHeight());
        t9bVar.q0.draw(canvas);
        RectF rectF = this.b;
        if (f != 1.0f) {
            ctb.s0.setColor(ctb.v0(ctb.h5, t9bVar.H0));
            rectF.set(t9bVar.s0, t9bVar.r0 + i3, getMeasuredWidth() - t9bVar.s0, gl.M(24.0f) + t9bVar.r0 + i3);
            canvas.drawRoundRect(rectF, gl.M(12.0f) * f, gl.M(12.0f) * f, ctb.s0);
        }
        int M3 = gl.M(36.0f);
        rectF.set((getMeasuredWidth() - M3) / 2, i4, (getMeasuredWidth() + M3) / 2, gl.M(4.0f) + i4);
        ctb.s0.setColor(ctb.v0(ctb.zj, t9bVar.H0));
        ctb.s0.setAlpha((int) (Math.max(0.0f, Math.min(1.0f, (i4 - gl.m) / gl.M(16.0f))) * r1.getAlpha()));
        canvas.drawRoundRect(rectF, gl.M(2.0f), gl.M(2.0f), ctb.s0);
        boolean z = i > gl.m / 2;
        Boolean bool = this.d;
        if (bool == null || bool.booleanValue() != z) {
            boolean z2 = gl.B(ctb.v0(ctb.h5, t9bVar.H0)) > 0.721f;
            boolean z3 = gl.B(ctb.v(ctb.v0(ctb.s8, t9bVar.H0), 855638016)) > 0.721f;
            this.d = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            gl.o3(t9bVar.getWindow(), z2);
        }
        if (i > 0) {
            ctb.s0.setColor(ctb.v0(ctb.h5, t9bVar.H0));
            canvas.drawRect(t9bVar.s0, gl.m - i, getMeasuredWidth() - t9bVar.s0, gl.m, ctb.s0);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            t9b t9bVar = this.e;
            if (t9bVar.U1 != 0 && motionEvent.getY() < t9bVar.U1) {
                t9bVar.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = this.a;
        int i6 = i3 - i;
        t9b t9bVar = this.e;
        if (i5 != i6) {
            this.a = i6;
            p9b p9bVar = t9bVar.j1;
            if (p9bVar != null && t9bVar.M1 != null) {
                p9bVar.f();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        t9bVar.P0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int max;
        int i3;
        int i4;
        int size = View.MeasureSpec.getSize(i2);
        t9b t9bVar = this.e;
        ArrayList arrayList = t9bVar.N1;
        t9bVar.W1 = true;
        int i5 = t9bVar.s0;
        setPadding(i5, gl.m, i5, 0);
        t9bVar.W1 = false;
        if (t9bVar.F0()) {
            int measuredWidth = t9bVar.i1.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = gl.q.x;
            }
            t9bVar.j1.d = Math.max(1, measuredWidth / gl.M(gl.P1() ? 60.0f : 45.0f));
            int size2 = (View.MeasureSpec.getSize(i) - gl.M(36.0f)) / t9bVar.j1.d;
            t9bVar.E1 = size2;
            t9bVar.F1 = size2;
        } else {
            t9bVar.j1.d = 5;
            t9bVar.E1 = (View.MeasureSpec.getSize(i) - gl.M(36.0f)) / t9bVar.j1.d;
            t9bVar.F1 = gl.M(82.0f);
        }
        float f = t9bVar.j1.d;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) t9bVar.i1.getLayoutParams();
        if (arrayList != null) {
            i4 = (Math.max(3, (int) Math.ceil(arrayList.size() / f)) * t9bVar.F1) + gl.M(48.0f) + marginLayoutParams.bottomMargin + t9bVar.r0 + gl.m;
        } else {
            if (t9bVar.M1 != null) {
                i3 = (t9bVar.j1.n * t9bVar.F1) + (t9bVar.M1.size() * gl.M(60.0f)) + gl.M(8.0f) + marginLayoutParams.bottomMargin + t9bVar.r0;
                max = gl.M(24.0f);
            } else {
                max = (Math.max(t9bVar.F0() ? 2 : 3, t9bVar.I1 != null ? (int) Math.ceil(r4.documents.size() / f) : 0) * t9bVar.F1) + gl.M(48.0f) + marginLayoutParams.bottomMargin + t9bVar.r0;
                i3 = gl.m;
            }
            i4 = i3 + max;
        }
        if (t9bVar.F0()) {
            i4 = (int) ((t9bVar.F1 * 0.15f) + i4);
        }
        float f2 = size / 5.0f;
        int i6 = ((double) i4) < ((double) f2) * 3.2d ? 0 : (int) (f2 * 2.0f);
        if (i6 != 0 && i4 < size) {
            i6 -= size - i4;
        }
        if (i6 == 0) {
            i6 = t9bVar.r0;
        }
        if (t9bVar.M1 != null) {
            i6 += gl.M(8.0f);
        }
        if (t9bVar.i1.getPaddingTop() != i6) {
            t9bVar.W1 = true;
            t9bVar.i1.setPadding(gl.M(10.0f), i6, gl.M(10.0f), gl.M(8.0f));
            t9bVar.A1.setPadding(0, i6, 0, 0);
            t9bVar.W1 = false;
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
