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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class h7b extends FrameLayout {
    public int a;
    public final RectF b;
    public boolean c;
    public Boolean d;
    public final /* synthetic */ p7b e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h7b(p7b p7bVar, Context context) {
        super(context);
        this.e = p7bVar;
        this.b = new RectF();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        p7b p7bVar = this.e;
        int L = hm.L(6.0f) + (p7bVar.Y1 - p7bVar.t0);
        int L2 = (p7bVar.Y1 - p7bVar.t0) - hm.L(13.0f);
        int i2 = hm.m;
        int i3 = L2 + i2;
        int i4 = L + i2;
        if (this.c) {
            int i5 = p7bVar.t0;
            int i6 = i2 << 1;
            if (i3 + i5 < i6) {
                i3 -= Math.min(i2, (i6 - i3) - i5);
                f = 1.0f - Math.min(1.0f, (r3 << 1) / hm.m);
            } else {
                f = 1.0f;
            }
            int i7 = p7bVar.t0;
            int i8 = i3 + i7;
            int i9 = hm.m;
            i = i8 < i9 ? Math.min(i9, (i9 - i3) - i7) : 0;
        } else {
            i = 0;
            f = 1.0f;
        }
        p7bVar.s0.setBounds(0, i3, getMeasuredWidth(), getMeasuredHeight());
        p7bVar.s0.draw(canvas);
        RectF rectF = this.b;
        if (f != 1.0f) {
            brb.s0.setColor(brb.v0(brb.h5, p7bVar.J0));
            rectF.set(p7bVar.u0, p7bVar.t0 + i3, getMeasuredWidth() - p7bVar.u0, hm.L(24.0f) + p7bVar.t0 + i3);
            canvas.drawRoundRect(rectF, hm.L(12.0f) * f, hm.L(12.0f) * f, brb.s0);
        }
        int L3 = hm.L(36.0f);
        rectF.set((getMeasuredWidth() - L3) / 2, i4, (getMeasuredWidth() + L3) / 2, hm.L(4.0f) + i4);
        brb.s0.setColor(brb.v0(brb.zj, p7bVar.J0));
        brb.s0.setAlpha((int) (Math.max(0.0f, Math.min(1.0f, (i4 - hm.m) / hm.L(16.0f))) * r1.getAlpha()));
        canvas.drawRoundRect(rectF, hm.L(2.0f), hm.L(2.0f), brb.s0);
        boolean z = i > hm.m / 2;
        Boolean bool = this.d;
        if (bool == null || bool.booleanValue() != z) {
            boolean z2 = hm.B(brb.v0(brb.h5, p7bVar.J0)) > 0.721f;
            boolean z3 = hm.B(brb.v(brb.v0(brb.s8, p7bVar.J0), 855638016)) > 0.721f;
            this.d = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            hm.n3(p7bVar.getWindow(), z2);
        }
        if (i > 0) {
            brb.s0.setColor(brb.v0(brb.h5, p7bVar.J0));
            canvas.drawRect(p7bVar.u0, hm.m - i, getMeasuredWidth() - p7bVar.u0, hm.m, brb.s0);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            p7b p7bVar = this.e;
            if (p7bVar.Y1 != 0 && motionEvent.getY() < p7bVar.Y1) {
                p7bVar.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = this.a;
        int i6 = i3 - i;
        p7b p7bVar = this.e;
        if (i5 != i6) {
            this.a = i6;
            l7b l7bVar = p7bVar.n1;
            if (l7bVar != null && p7bVar.Q1 != null) {
                l7bVar.f();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        p7bVar.V0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int max;
        int i3;
        int i4;
        int size = View.MeasureSpec.getSize(i2);
        p7b p7bVar = this.e;
        ArrayList arrayList = p7bVar.R1;
        p7bVar.a2 = true;
        int i5 = p7bVar.u0;
        setPadding(i5, hm.m, i5, 0);
        p7bVar.a2 = false;
        if (p7bVar.L0()) {
            int measuredWidth = p7bVar.m1.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = hm.q.x;
            }
            p7bVar.n1.d = Math.max(1, measuredWidth / hm.L(hm.O1() ? 60.0f : 45.0f));
            int size2 = (View.MeasureSpec.getSize(i) - hm.L(36.0f)) / p7bVar.n1.d;
            p7bVar.I1 = size2;
            p7bVar.J1 = size2;
        } else {
            p7bVar.n1.d = 5;
            p7bVar.I1 = (View.MeasureSpec.getSize(i) - hm.L(36.0f)) / p7bVar.n1.d;
            p7bVar.J1 = hm.L(82.0f);
        }
        float f = p7bVar.n1.d;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) p7bVar.m1.getLayoutParams();
        if (arrayList != null) {
            i4 = (Math.max(3, (int) Math.ceil(arrayList.size() / f)) * p7bVar.J1) + hm.L(48.0f) + marginLayoutParams.bottomMargin + p7bVar.t0 + hm.m;
        } else {
            if (p7bVar.Q1 != null) {
                i3 = (p7bVar.n1.n * p7bVar.J1) + (p7bVar.Q1.size() * hm.L(60.0f)) + hm.L(8.0f) + marginLayoutParams.bottomMargin + p7bVar.t0;
                max = hm.L(24.0f);
            } else {
                max = (Math.max(p7bVar.L0() ? 2 : 3, p7bVar.M1 != null ? (int) Math.ceil(r4.documents.size() / f) : 0) * p7bVar.J1) + hm.L(48.0f) + marginLayoutParams.bottomMargin + p7bVar.t0;
                i3 = hm.m;
            }
            i4 = i3 + max;
        }
        if (p7bVar.L0()) {
            i4 = (int) ((p7bVar.J1 * 0.15f) + i4);
        }
        float f2 = size / 5.0f;
        int i6 = ((double) i4) < ((double) f2) * 3.2d ? 0 : (int) (f2 * 2.0f);
        if (i6 != 0 && i4 < size) {
            i6 -= size - i4;
        }
        if (i6 == 0) {
            i6 = p7bVar.t0;
        }
        if (p7bVar.Q1 != null) {
            i6 += hm.L(8.0f);
        }
        if (p7bVar.m1.getPaddingTop() != i6) {
            p7bVar.a2 = true;
            p7bVar.m1.setPadding(hm.L(10.0f), i6, hm.L(10.0f), hm.L(8.0f));
            p7bVar.E1.setPadding(0, i6, 0, 0);
            p7bVar.a2 = false;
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
