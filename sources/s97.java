// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class s97 extends rb9 {
    public final ArrayList i3;
    public final un j3;
    public final un k3;
    public final oh2 l3;
    public final /* synthetic */ w97 m3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s97(w97 w97Var, Context context, wue wueVar) {
        super(context, wueVar);
        this.m3 = w97Var;
        this.i3 = new ArrayList(10);
        t43 t43Var = t43.h;
        this.j3 = new un(this, 0L, 360L, t43Var);
        this.k3 = new un(this, 0L, 360L, t43Var);
        this.l3 = new oh2((byte) 20);
    }

    /* JADX WARN: Code restructure failed: missing block: B:186:0x038a, code lost:
    
        if (r2.d.size() != 1) goto L157;
     */
    /* JADX WARN: Removed duplicated region for block: B:72:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0186  */
    /* JADX WARN: Type inference failed for: r9v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v31 */
    @Override // rb9, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList;
        int i;
        ArrayList arrayList2;
        ArrayList arrayList3;
        u77 currentMessagesGroup;
        int i2;
        float f;
        ArrayList arrayList4;
        u77 u77Var;
        s97 s97Var;
        s97 s97Var2;
        ArrayList arrayList5;
        w97 w97Var;
        int i3;
        u77 currentMessagesGroup2;
        int x;
        int x2;
        int y;
        int y2;
        int i4;
        int i5;
        int i6;
        int i7;
        u77 currentMessagesGroup3;
        w97 w97Var2 = this.m3;
        r97 r97Var = w97Var2.J;
        int measuredHeight = r97Var.getMeasuredHeight();
        s97 s97Var3 = w97Var2.N;
        int childCount = s97Var3.getChildCount();
        boolean z = false;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = s97Var3.getChildAt(i8);
            if (childAt instanceof hc2) {
                hc2 hc2Var = (hc2) childAt;
                RectF rectF = xrf.h;
                xrf.c(hc2Var, r97Var, rectF);
                float f2 = rectF.top;
                int i9 = (int) f2;
                childAt.getMeasuredHeight();
                int i10 = i9 >= 0 ? 0 : -i9;
                int measuredHeight2 = childAt.getMeasuredHeight();
                if (measuredHeight2 > measuredHeight) {
                    measuredHeight2 = i10 + measuredHeight;
                }
                hc2Var.X3(i10, measuredHeight2 - i10, measuredHeight, f2, f2, r97Var.getMeasuredWidth(), r97Var.getMeasuredHeight(), 0, 0, 0);
            }
        }
        boolean z2 = true;
        canvas.saveLayerAlpha(0.0f, getScrollY() + 1, getWidth(), (getHeight() + getScrollY()) - 1, ws7.d4, 31);
        Canvas canvas2 = canvas;
        canvas2.save();
        int childCount2 = getChildCount();
        u77 u77Var2 = null;
        for (int i11 = 0; i11 < childCount2; i11++) {
            View childAt2 = getChildAt(i11);
            if ((childAt2 instanceof hc2) && ((currentMessagesGroup3 = ((hc2) childAt2).getCurrentMessagesGroup()) == null || currentMessagesGroup3 != u77Var2)) {
                u77Var2 = currentMessagesGroup3;
            }
        }
        int i12 = 0;
        while (true) {
            arrayList = this.i3;
            int i13 = 2;
            i = 3;
            if (i12 >= 3) {
                break;
            }
            arrayList.clear();
            if (i12 != 2 || s97Var3.Z1) {
                int i14 = z ? 1 : 0;
                ?? r9 = z;
                while (i14 < childCount2) {
                    View childAt3 = s97Var3.getChildAt(i14);
                    if (childAt3 instanceof hc2) {
                        hc2 hc2Var2 = (hc2) childAt3;
                        if (childAt3.getY() <= s97Var3.getHeight() && childAt3.getY() + childAt3.getHeight() >= 0.0f && (currentMessagesGroup2 = hc2Var2.getCurrentMessagesGroup()) != null) {
                            t77 t77Var = currentMessagesGroup2.m;
                            if ((i12 != 0 || currentMessagesGroup2.d.size() != z2) && ((i12 != z2 || t77Var.i) && ((i12 != 0 || !hc2Var2.getMessageObject().Z) && (i12 != z2 || hc2Var2.getMessageObject().Z)))) {
                                boolean z3 = hc2Var2.lb;
                                if (i12 == i13) {
                                    if (!z3) {
                                    }
                                    if (!arrayList.contains(currentMessagesGroup2)) {
                                        t77Var.a = r9;
                                        t77Var.b = r9;
                                        t77Var.c = r9;
                                        t77Var.d = r9;
                                        t77Var.l = r9;
                                        t77Var.k = r9;
                                        t77Var.m = hc2Var2;
                                        arrayList.add(currentMessagesGroup2);
                                    }
                                    t77Var.k = hc2Var2.Y2();
                                    t77Var.l = hc2Var2.X2();
                                    x = (int) (hc2Var2.getX() + hc2Var2.getBackgroundDrawableLeft());
                                    x2 = (int) (hc2Var2.getX() + hc2Var2.getBackgroundDrawableRight());
                                    y = (int) (hc2Var2.getY() + hc2Var2.getPaddingTop() + hc2Var2.getBackgroundDrawableTop());
                                    y2 = (int) (hc2Var2.getY() + hc2Var2.getPaddingTop() + hc2Var2.getBackgroundDrawableBottom());
                                    if ((hc2Var2.getCurrentPosition().l & 4) == 0) {
                                        y -= pm.M(10.0f);
                                    }
                                    if ((hc2Var2.getCurrentPosition().l & 8) == 0) {
                                        y2 += pm.M(10.0f);
                                    }
                                    if (hc2Var2.lb) {
                                        t77Var.m = hc2Var2;
                                    }
                                    i4 = t77Var.b;
                                    if (i4 != 0 || y < i4) {
                                        t77Var.b = y;
                                    }
                                    i5 = t77Var.d;
                                    if (i5 != 0 || y2 > i5) {
                                        t77Var.d = y2;
                                    }
                                    i6 = t77Var.a;
                                    if (i6 != 0 || x < i6) {
                                        t77Var.a = x;
                                    }
                                    i7 = t77Var.c;
                                    if (i7 != 0 || x2 > i7) {
                                        t77Var.c = x2;
                                    }
                                } else {
                                    if (z3) {
                                    }
                                    if (!arrayList.contains(currentMessagesGroup2)) {
                                    }
                                    t77Var.k = hc2Var2.Y2();
                                    t77Var.l = hc2Var2.X2();
                                    x = (int) (hc2Var2.getX() + hc2Var2.getBackgroundDrawableLeft());
                                    x2 = (int) (hc2Var2.getX() + hc2Var2.getBackgroundDrawableRight());
                                    y = (int) (hc2Var2.getY() + hc2Var2.getPaddingTop() + hc2Var2.getBackgroundDrawableTop());
                                    y2 = (int) (hc2Var2.getY() + hc2Var2.getPaddingTop() + hc2Var2.getBackgroundDrawableBottom());
                                    if ((hc2Var2.getCurrentPosition().l & 4) == 0) {
                                    }
                                    if ((hc2Var2.getCurrentPosition().l & 8) == 0) {
                                    }
                                    if (hc2Var2.lb) {
                                    }
                                    i4 = t77Var.b;
                                    if (i4 != 0) {
                                    }
                                    t77Var.b = y;
                                    i5 = t77Var.d;
                                    if (i5 != 0) {
                                    }
                                    t77Var.d = y2;
                                    i6 = t77Var.a;
                                    if (i6 != 0) {
                                    }
                                    t77Var.a = x;
                                    i7 = t77Var.c;
                                    if (i7 != 0) {
                                    }
                                    t77Var.c = x2;
                                }
                            }
                        }
                    }
                    i14++;
                    i13 = 2;
                    r9 = 0;
                }
                int i15 = 0;
                ArrayList arrayList6 = arrayList;
                while (i15 < arrayList6.size()) {
                    u77 u77Var3 = (u77) arrayList6.get(i15);
                    if (u77Var3 == null) {
                        arrayList5 = arrayList6;
                        s97Var2 = s97Var3;
                        w97Var = w97Var2;
                        i3 = i15;
                    } else {
                        t77 t77Var2 = u77Var3.m;
                        float a2 = t77Var2.m.a2(z2);
                        float f3 = t77Var2.a + a2 + t77Var2.e;
                        float f4 = t77Var2.b + t77Var2.f;
                        float f5 = t77Var2.g + t77Var2.c + a2;
                        float f6 = t77Var2.d + t77Var2.h;
                        if (f4 < (-pm.M(20.0f))) {
                            f4 = -pm.M(20.0f);
                        }
                        if (f6 > pm.M(20.0f) + s97Var3.getMeasuredHeight()) {
                            f6 = pm.M(20.0f) + s97Var3.getMeasuredHeight();
                        }
                        boolean z4 = (t77Var2.m.getScaleX() == 1.0f && t77Var2.m.getScaleY() == 1.0f) ? false : z2;
                        if (z4) {
                            canvas2.save();
                            arrayList4 = arrayList6;
                            u77Var = u77Var3;
                            s97Var = s97Var3;
                            canvas2.scale(t77Var2.m.getScaleX(), t77Var2.m.getScaleY(), vp1.x(f5, f3, 2.0f, f3), vp1.x(f6, f4, 2.0f, f4));
                        } else {
                            arrayList4 = arrayList6;
                            u77Var = u77Var3;
                            s97Var = s97Var3;
                        }
                        float f7 = f4;
                        float f8 = f6;
                        s97Var2 = s97Var;
                        arrayList5 = arrayList4;
                        w97Var = w97Var2;
                        u77 u77Var4 = u77Var;
                        i3 = i15;
                        t77Var2.m.L0(canvas, (int) f3, (int) f4, (int) f5, (int) f6, t77Var2.k, t77Var2.l, false, 0);
                        t77Var2.m = null;
                        t77Var2.o = u77Var4.c;
                        if (z4) {
                            canvas.restore();
                            for (int i16 = 0; i16 < childCount2; i16++) {
                                View childAt4 = s97Var2.getChildAt(i16);
                                if (childAt4 instanceof hc2) {
                                    hc2 hc2Var3 = (hc2) childAt4;
                                    if (hc2Var3.getCurrentMessagesGroup() == u77Var4) {
                                        int left = hc2Var3.getLeft();
                                        int top = hc2Var3.getTop();
                                        childAt4.setPivotX(((f5 - f3) / 2.0f) + (f3 - left));
                                        childAt4.setPivotY(((f8 - f7) / 2.0f) + (f7 - top));
                                    }
                                }
                            }
                        }
                    }
                    i15 = i3 + 1;
                    canvas2 = canvas;
                    s97Var3 = s97Var2;
                    w97Var2 = w97Var;
                    arrayList6 = arrayList5;
                    z2 = true;
                }
            }
            i12++;
            canvas2 = canvas;
            s97Var3 = s97Var3;
            w97Var2 = w97Var2;
            z = false;
            z2 = true;
        }
        ArrayList arrayList7 = arrayList;
        s97 s97Var4 = s97Var3;
        w97 w97Var3 = w97Var2;
        float f9 = 0.0f;
        super.dispatchDraw(canvas);
        int childCount3 = getChildCount();
        u77 u77Var5 = null;
        int i17 = 0;
        while (i17 < childCount3) {
            View childAt5 = getChildAt(i17);
            if (childAt5 instanceof hc2) {
                hc2 hc2Var4 = (hc2) childAt5;
                u77 currentMessagesGroup4 = hc2Var4.getCurrentMessagesGroup();
                if (currentMessagesGroup4 == null) {
                    i2 = i;
                    f = f9;
                    w97Var3.h(hc2Var4.getBoundsLeft(), hc2Var4.getY(), hc2Var4.getBoundsRight(), hc2Var4.getY() + hc2Var4.getHeight(), canvas);
                } else if (currentMessagesGroup4 != u77Var5) {
                    i2 = i;
                    f = f9;
                }
                u77Var5 = currentMessagesGroup4;
                i17++;
                i = i2;
                f9 = f;
            }
            i2 = i;
            f = f9;
            i17++;
            i = i2;
            f9 = f;
        }
        int i18 = i;
        float f10 = f9;
        int i19 = 0;
        while (i19 < i18) {
            arrayList7.clear();
            if (i19 != 2 || s97Var4.Z1) {
                int i20 = 0;
                while (i20 < childCount3) {
                    View childAt6 = s97Var4.getChildAt(i20);
                    if (childAt6 instanceof hc2) {
                        hc2 hc2Var5 = (hc2) childAt6;
                        if (childAt6.getY() <= s97Var4.getHeight() && childAt6.getY() + childAt6.getHeight() >= f10 && (currentMessagesGroup = hc2Var5.getCurrentMessagesGroup()) != null) {
                            t77 t77Var3 = currentMessagesGroup.m;
                            int i21 = i19 == 0 ? 1 : 1;
                            if ((i19 != i21 || t77Var3.i) && ((i19 != 0 || !hc2Var5.getMessageObject().Z) && (i19 != 1 || hc2Var5.getMessageObject().Z))) {
                                boolean z5 = hc2Var5.lb;
                                if (i19 != 2 ? !z5 : z5) {
                                    arrayList3 = arrayList7;
                                    if (!arrayList3.contains(currentMessagesGroup)) {
                                        t77Var3.a = 0;
                                        t77Var3.b = 0;
                                        t77Var3.c = 0;
                                        t77Var3.d = 0;
                                        t77Var3.l = false;
                                        t77Var3.k = false;
                                        t77Var3.m = hc2Var5;
                                        arrayList3.add(currentMessagesGroup);
                                    }
                                    t77Var3.k = hc2Var5.Y2();
                                    t77Var3.l = hc2Var5.X2();
                                    int x3 = (int) (hc2Var5.getX() + hc2Var5.getBackgroundDrawableLeft());
                                    int x4 = (int) (hc2Var5.getX() + hc2Var5.getBackgroundDrawableRight());
                                    int y3 = (int) (hc2Var5.getY() + hc2Var5.getPaddingTop() + hc2Var5.getBackgroundDrawableTop());
                                    int y4 = (int) (hc2Var5.getY() + hc2Var5.getPaddingTop() + hc2Var5.getBackgroundDrawableBottom());
                                    if ((hc2Var5.getCurrentPosition().l & 4) == 0) {
                                        y3 -= pm.M(10.0f);
                                    }
                                    if ((hc2Var5.getCurrentPosition().l & 8) == 0) {
                                        y4 += pm.M(10.0f);
                                    }
                                    if (hc2Var5.lb) {
                                        t77Var3.m = hc2Var5;
                                    }
                                    int i22 = t77Var3.b;
                                    if (i22 == 0 || y3 < i22) {
                                        t77Var3.b = y3;
                                    }
                                    int i23 = t77Var3.d;
                                    if (i23 == 0 || y4 > i23) {
                                        t77Var3.d = y4;
                                    }
                                    int i24 = t77Var3.a;
                                    if (i24 == 0 || x3 < i24) {
                                        t77Var3.a = x3;
                                    }
                                    int i25 = t77Var3.c;
                                    if (i25 == 0 || x4 > i25) {
                                        t77Var3.c = x4;
                                    }
                                    i20++;
                                    arrayList7 = arrayList3;
                                }
                            }
                        }
                    }
                    arrayList3 = arrayList7;
                    i20++;
                    arrayList7 = arrayList3;
                }
                arrayList2 = arrayList7;
                for (int i26 = 0; i26 < arrayList2.size(); i26++) {
                    t77 t77Var4 = ((u77) arrayList2.get(i26)).m;
                    float a22 = t77Var4.m.a2(true);
                    float f11 = t77Var4.a + a22 + t77Var4.e;
                    float f12 = t77Var4.b + t77Var4.f;
                    float f13 = t77Var4.c + a22 + t77Var4.g;
                    float f14 = t77Var4.d + t77Var4.h;
                    if (f12 < (-pm.M(20.0f))) {
                        f12 = -pm.M(20.0f);
                    }
                    if (f14 > pm.M(20.0f) + s97Var4.getMeasuredHeight()) {
                        f14 = pm.M(20.0f) + s97Var4.getMeasuredHeight();
                    }
                    float f15 = f14;
                    w97 w97Var4 = w97Var3;
                    w97Var4.h(f11, f12, f13, f15, canvas);
                    w97Var3 = w97Var4;
                    t77Var4.m = null;
                }
            } else {
                arrayList2 = arrayList7;
            }
            i19++;
            arrayList7 = arrayList2;
        }
        canvas.save();
        float e = this.j3.e(canScrollVertically(-1));
        float e2 = this.k3.e(canScrollVertically(1));
        RectF rectF2 = pm.P;
        rectF2.set(f10, getScrollY(), getWidth(), pm.M(14.0f) + getScrollY());
        oh2 oh2Var = this.l3;
        oh2Var.l(canvas, rectF2, 1, e);
        rectF2.set(f10, (getHeight() + getScrollY()) - pm.M(14.0f), getWidth(), getHeight() + getScrollY());
        oh2Var.l(canvas, rectF2, i18, e2);
        canvas.restore();
        canvas.restore();
        canvas.restore();
    }

    @Override // rb9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        hc2 hc2Var;
        w97 w97Var = this.m3;
        if (w97Var.w && ((view == (hc2Var = w97Var.T) && hc2Var != null && hc2Var.getCurrentPosition() == null) || view == w97Var.a0)) {
            return false;
        }
        if (!(view instanceof hc2)) {
            return true;
        }
        hc2 hc2Var2 = (hc2) view;
        hc2Var2.setInvalidatesParent(true);
        hc2Var2.T0(canvas);
        canvas.save();
        canvas.translate(hc2Var2.getX(), hc2Var2.getY());
        canvas.scale(hc2Var2.getScaleX(), hc2Var2.getScaleY(), hc2Var2.getPivotX(), hc2Var2.getPivotY());
        if (hc2Var2.M0() && hc2Var2.getCurrentPosition() == null) {
            canvas.save();
            canvas.translate(0.0f, hc2Var2.getPaddingTop());
            hc2Var2.N0(canvas, true, false);
            canvas.restore();
        }
        canvas.restore();
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.save();
        canvas.translate(hc2Var2.getX(), hc2Var2.getY() + hc2Var2.getPaddingTop());
        canvas.scale(hc2Var2.getScaleX(), hc2Var2.getScaleY(), hc2Var2.getPivotX(), hc2Var2.getPivotY());
        if (hc2Var2.getCurrentPosition() != null && (((hc2Var2.getCurrentPosition().l & hc2Var2.y()) != 0 && (hc2Var2.getCurrentPosition().l & 1) != 0) || (hc2Var2.getCurrentMessagesGroup() != null && hc2Var2.getCurrentMessagesGroup().i))) {
            hc2Var2.R0(hc2Var2.getAlpha(), canvas, false);
        }
        if (hc2Var2.getCurrentPosition() != null && (((hc2Var2.getCurrentPosition().l & 8) != 0 && (hc2Var2.getCurrentPosition().l & 1) != 0) || (hc2Var2.getCurrentMessagesGroup() != null && hc2Var2.getCurrentMessagesGroup().i))) {
            hc2Var2.s1(canvas, hc2Var2.getAlpha(), null);
            hc2Var2.W0(canvas, hc2Var2.getAlpha());
        }
        if (hc2Var2.getCurrentPosition() != null) {
            hc2Var2.j1(canvas, hc2Var2.getAlpha());
        }
        if (hc2Var2.getCurrentPosition() == null || hc2Var2.getCurrentPosition().h) {
            hc2Var2.D1(hc2Var2.getAlpha(), canvas, true);
        }
        hc2Var2.k1(canvas);
        hc2Var2.getTransitionParams().d();
        canvas.restore();
        hc2Var2.setInvalidatesParent(false);
        return drawChild;
    }

    @Override // rb9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getTop() != 0 && (childAt instanceof v97)) {
                v97 v97Var = (v97) childAt;
                v97Var.Ye = childAt.getTop();
                v97Var.Ze = childAt.getBottom();
                v97Var.af = v97Var.getMessageObject().j1();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // rb9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        w97 w97Var = this.m3;
        int M = pm.M(w97Var.Q.isEmpty() ? -6.0f : 48.0f);
        ViewGroup viewGroup = w97Var.c0;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, ((pm.q.y - (M + (viewGroup == null ? 0 : viewGroup.getMeasuredHeight()))) - pm.M(8.0f)) - w97Var.d.b), TLObject.FLAG_31));
        int max = Math.max(pm.M(12.0f) + (w97Var.s0 ? w97Var.b0 : w97Var.Z.l()), -((pm.M(7.0f) + w97Var.u0[0]) - getMeasuredWidth()));
        float max2 = Math.max(1, getMeasuredWidth() - max) / Math.max(1, ((getMeasuredWidth() - max) - pm.M(8.0f)) + Math.max(0, w97Var.R - ((getMeasuredWidth() - max) - pm.M((w97Var.S.i() ? 0 : 40) + 8))));
        setPivotX(getMeasuredWidth());
        setPivotY(getMeasuredHeight());
        setScaleX(max2);
        setScaleY(max2);
    }
}
