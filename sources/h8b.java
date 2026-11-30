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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class h8b extends FrameLayout {
    public int a;
    public final RectF b;
    public boolean c;
    public Boolean d;
    public final /* synthetic */ p8b e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h8b(p8b p8bVar, Context context) {
        super(context);
        this.e = p8bVar;
        this.b = new RectF();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        p8b p8bVar = this.e;
        int M = hl.M(6.0f) + (p8bVar.Y1 - p8bVar.t0);
        int M2 = (p8bVar.Y1 - p8bVar.t0) - hl.M(13.0f);
        int i2 = hl.m;
        int i3 = M2 + i2;
        int i4 = M + i2;
        if (this.c) {
            int i5 = p8bVar.t0;
            int i6 = i2 << 1;
            if (i3 + i5 < i6) {
                i3 -= Math.min(i2, (i6 - i3) - i5);
                f = 1.0f - Math.min(1.0f, (r3 << 1) / hl.m);
            } else {
                f = 1.0f;
            }
            int i7 = p8bVar.t0;
            int i8 = i3 + i7;
            int i9 = hl.m;
            i = i8 < i9 ? Math.min(i9, (i9 - i3) - i7) : 0;
        } else {
            i = 0;
            f = 1.0f;
        }
        p8bVar.s0.setBounds(0, i3, getMeasuredWidth(), getMeasuredHeight());
        p8bVar.s0.draw(canvas);
        RectF rectF = this.b;
        if (f != 1.0f) {
            xrb.s0.setColor(xrb.v0(xrb.h5, p8bVar.J0));
            rectF.set(p8bVar.u0, p8bVar.t0 + i3, getMeasuredWidth() - p8bVar.u0, hl.M(24.0f) + p8bVar.t0 + i3);
            canvas.drawRoundRect(rectF, hl.M(12.0f) * f, hl.M(12.0f) * f, xrb.s0);
        }
        int M3 = hl.M(36.0f);
        rectF.set((getMeasuredWidth() - M3) / 2, i4, (getMeasuredWidth() + M3) / 2, hl.M(4.0f) + i4);
        xrb.s0.setColor(xrb.v0(xrb.zj, p8bVar.J0));
        xrb.s0.setAlpha((int) (Math.max(0.0f, Math.min(1.0f, (i4 - hl.m) / hl.M(16.0f))) * r1.getAlpha()));
        canvas.drawRoundRect(rectF, hl.M(2.0f), hl.M(2.0f), xrb.s0);
        boolean z = i > hl.m / 2;
        Boolean bool = this.d;
        if (bool == null || bool.booleanValue() != z) {
            boolean z2 = hl.B(xrb.v0(xrb.h5, p8bVar.J0)) > 0.721f;
            boolean z3 = hl.B(xrb.v(xrb.v0(xrb.s8, p8bVar.J0), 855638016)) > 0.721f;
            this.d = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            hl.o3(p8bVar.getWindow(), z2);
        }
        if (i > 0) {
            xrb.s0.setColor(xrb.v0(xrb.h5, p8bVar.J0));
            canvas.drawRect(p8bVar.u0, hl.m - i, getMeasuredWidth() - p8bVar.u0, hl.m, xrb.s0);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            p8b p8bVar = this.e;
            if (p8bVar.Y1 != 0 && motionEvent.getY() < p8bVar.Y1) {
                p8bVar.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = this.a;
        int i6 = i3 - i;
        p8b p8bVar = this.e;
        if (i5 != i6) {
            this.a = i6;
            l8b l8bVar = p8bVar.n1;
            if (l8bVar != null && p8bVar.Q1 != null) {
                l8bVar.f();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        p8bVar.V0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int max;
        int i3;
        int i4;
        int size = View.MeasureSpec.getSize(i2);
        p8b p8bVar = this.e;
        ArrayList arrayList = p8bVar.R1;
        p8bVar.a2 = true;
        int i5 = p8bVar.u0;
        setPadding(i5, hl.m, i5, 0);
        p8bVar.a2 = false;
        if (p8bVar.L0()) {
            int measuredWidth = p8bVar.m1.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = hl.q.x;
            }
            p8bVar.n1.d = Math.max(1, measuredWidth / hl.M(hl.P1() ? 60.0f : 45.0f));
            int size2 = (View.MeasureSpec.getSize(i) - hl.M(36.0f)) / p8bVar.n1.d;
            p8bVar.I1 = size2;
            p8bVar.J1 = size2;
        } else {
            p8bVar.n1.d = 5;
            p8bVar.I1 = (View.MeasureSpec.getSize(i) - hl.M(36.0f)) / p8bVar.n1.d;
            p8bVar.J1 = hl.M(82.0f);
        }
        float f = p8bVar.n1.d;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) p8bVar.m1.getLayoutParams();
        if (arrayList != null) {
            i4 = (Math.max(3, (int) Math.ceil(arrayList.size() / f)) * p8bVar.J1) + hl.M(48.0f) + marginLayoutParams.bottomMargin + p8bVar.t0 + hl.m;
        } else {
            if (p8bVar.Q1 != null) {
                i3 = (p8bVar.n1.n * p8bVar.J1) + (p8bVar.Q1.size() * hl.M(60.0f)) + hl.M(8.0f) + marginLayoutParams.bottomMargin + p8bVar.t0;
                max = hl.M(24.0f);
            } else {
                max = (Math.max(p8bVar.L0() ? 2 : 3, p8bVar.M1 != null ? (int) Math.ceil(r4.documents.size() / f) : 0) * p8bVar.J1) + hl.M(48.0f) + marginLayoutParams.bottomMargin + p8bVar.t0;
                i3 = hl.m;
            }
            i4 = i3 + max;
        }
        if (p8bVar.L0()) {
            i4 = (int) ((p8bVar.J1 * 0.15f) + i4);
        }
        float f2 = size / 5.0f;
        int i6 = ((double) i4) < ((double) f2) * 3.2d ? 0 : (int) (f2 * 2.0f);
        if (i6 != 0 && i4 < size) {
            i6 -= size - i4;
        }
        if (i6 == 0) {
            i6 = p8bVar.t0;
        }
        if (p8bVar.Q1 != null) {
            i6 += hl.M(8.0f);
        }
        if (p8bVar.m1.getPaddingTop() != i6) {
            p8bVar.a2 = true;
            p8bVar.m1.setPadding(hl.M(10.0f), i6, hl.M(10.0f), hl.M(8.0f));
            p8bVar.E1.setPadding(0, i6, 0, 0);
            p8bVar.a2 = false;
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
