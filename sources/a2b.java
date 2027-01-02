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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class a2b extends FrameLayout {
    public int a;
    public final RectF b;
    public boolean c;
    public Boolean d;
    public final /* synthetic */ i2b e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2b(i2b i2bVar, Context context) {
        super(context);
        this.e = i2bVar;
        this.b = new RectF();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        i2b i2bVar = this.e;
        int M = pm.M(6.0f) + (i2bVar.X1 - i2bVar.u0);
        int M2 = (i2bVar.X1 - i2bVar.u0) - pm.M(13.0f);
        int i2 = pm.m;
        int i3 = M2 + i2;
        int i4 = M + i2;
        if (this.c) {
            int i5 = i2bVar.u0;
            int i6 = i2 << 1;
            if (i3 + i5 < i6) {
                i3 -= Math.min(i2, (i6 - i3) - i5);
                f = 1.0f - Math.min(1.0f, (r3 << 1) / pm.m);
            } else {
                f = 1.0f;
            }
            int i7 = i2bVar.u0;
            int i8 = i3 + i7;
            int i9 = pm.m;
            i = i8 < i9 ? Math.min(i9, (i9 - i3) - i7) : 0;
        } else {
            i = 0;
            f = 1.0f;
        }
        i2bVar.t0.setBounds(0, i3, getMeasuredWidth(), getMeasuredHeight());
        i2bVar.t0.draw(canvas);
        RectF rectF = this.b;
        if (f != 1.0f) {
            eve.q0.setColor(eve.u0(eve.b5, i2bVar.K0));
            rectF.set(i2bVar.v0, i2bVar.u0 + i3, getMeasuredWidth() - i2bVar.v0, pm.M(24.0f) + i2bVar.u0 + i3);
            canvas.drawRoundRect(rectF, pm.M(12.0f) * f, pm.M(12.0f) * f, eve.q0);
        }
        int M3 = pm.M(36.0f);
        rectF.set((getMeasuredWidth() - M3) / 2, i4, (getMeasuredWidth() + M3) / 2, pm.M(4.0f) + i4);
        eve.q0.setColor(eve.u0(eve.rj, i2bVar.K0));
        eve.q0.setAlpha((int) (Math.max(0.0f, Math.min(1.0f, (i4 - pm.m) / pm.M(16.0f))) * r1.getAlpha()));
        canvas.drawRoundRect(rectF, pm.M(2.0f), pm.M(2.0f), eve.q0);
        boolean z = i > pm.m / 2;
        Boolean bool = this.d;
        if (bool == null || bool.booleanValue() != z) {
            boolean z2 = pm.B(eve.u0(eve.b5, i2bVar.K0)) > 0.721f;
            boolean z3 = pm.B(eve.s(eve.u0(eve.m8, i2bVar.K0), 855638016)) > 0.721f;
            this.d = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            pm.s3(i2bVar.getWindow(), z2);
        }
        if (i > 0) {
            eve.q0.setColor(eve.u0(eve.b5, i2bVar.K0));
            canvas.drawRect(i2bVar.v0, pm.m - i, getMeasuredWidth() - i2bVar.v0, pm.m, eve.q0);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            i2b i2bVar = this.e;
            if (i2bVar.X1 != 0 && motionEvent.getY() < i2bVar.X1) {
                i2bVar.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = this.a;
        int i6 = i3 - i;
        i2b i2bVar = this.e;
        if (i5 != i6) {
            this.a = i6;
            e2b e2bVar = i2bVar.m1;
            if (e2bVar != null && i2bVar.P1 != null) {
                e2bVar.f();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        i2bVar.Q0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int max;
        int i3;
        int i4;
        int size = View.MeasureSpec.getSize(i2);
        i2b i2bVar = this.e;
        ArrayList arrayList = i2bVar.Q1;
        i2bVar.Z1 = true;
        int i5 = i2bVar.v0;
        setPadding(i5, pm.m, i5, 0);
        i2bVar.Z1 = false;
        if (i2bVar.G0()) {
            int measuredWidth = i2bVar.l1.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = pm.q.x;
            }
            i2bVar.m1.d = Math.max(1, measuredWidth / pm.M(pm.S1() ? 60.0f : 45.0f));
            int size2 = (View.MeasureSpec.getSize(i) - pm.M(36.0f)) / i2bVar.m1.d;
            i2bVar.H1 = size2;
            i2bVar.I1 = size2;
        } else {
            i2bVar.m1.d = 5;
            i2bVar.H1 = (View.MeasureSpec.getSize(i) - pm.M(36.0f)) / i2bVar.m1.d;
            i2bVar.I1 = pm.M(82.0f);
        }
        float f = i2bVar.m1.d;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) i2bVar.l1.getLayoutParams();
        if (arrayList != null) {
            i4 = (Math.max(3, (int) Math.ceil(arrayList.size() / f)) * i2bVar.I1) + pm.M(48.0f) + marginLayoutParams.bottomMargin + i2bVar.u0 + pm.m;
        } else {
            if (i2bVar.P1 != null) {
                i3 = (i2bVar.m1.n * i2bVar.I1) + (i2bVar.P1.size() * pm.M(60.0f)) + pm.M(8.0f) + marginLayoutParams.bottomMargin + i2bVar.u0;
                max = pm.M(24.0f);
            } else {
                max = (Math.max(i2bVar.G0() ? 2 : 3, i2bVar.L1 != null ? (int) Math.ceil(r4.documents.size() / f) : 0) * i2bVar.I1) + pm.M(48.0f) + marginLayoutParams.bottomMargin + i2bVar.u0;
                i3 = pm.m;
            }
            i4 = i3 + max;
        }
        if (i2bVar.G0()) {
            i4 = (int) ((i2bVar.I1 * 0.15f) + i4);
        }
        float f2 = size / 5.0f;
        int i6 = ((double) i4) < ((double) f2) * 3.2d ? 0 : (int) (f2 * 2.0f);
        if (i6 != 0 && i4 < size) {
            i6 -= size - i4;
        }
        if (i6 == 0) {
            i6 = i2bVar.u0;
        }
        if (i2bVar.P1 != null) {
            i6 += pm.M(8.0f);
        }
        if (i2bVar.l1.getPaddingTop() != i6) {
            i2bVar.Z1 = true;
            i2bVar.l1.setPadding(pm.M(10.0f), i6, pm.M(10.0f), pm.M(8.0f));
            i2bVar.D1.setPadding(0, i6, 0, 0);
            i2bVar.Z1 = false;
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
