// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class d77 extends a89 {
    public final ArrayList i3;
    public final un j3;
    public final un k3;
    public final qg2 l3;
    public final /* synthetic */ h77 m3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d77(h77 h77Var, Context context, ave aveVar) {
        super(context, aveVar);
        this.m3 = h77Var;
        this.i3 = new ArrayList(10);
        q33 q33Var = q33.h;
        this.j3 = new un(this, 0L, 360L, q33Var);
        this.k3 = new un(this, 0L, 360L, q33Var);
        this.l3 = new qg2((byte) 21);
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
    @Override // a89, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList;
        int i;
        ArrayList arrayList2;
        ArrayList arrayList3;
        i57 currentMessagesGroup;
        int i2;
        float f;
        ArrayList arrayList4;
        i57 i57Var;
        d77 d77Var;
        d77 d77Var2;
        ArrayList arrayList5;
        h77 h77Var;
        int i3;
        i57 currentMessagesGroup2;
        int x;
        int x2;
        int y;
        int y2;
        int i4;
        int i5;
        int i6;
        int i7;
        i57 currentMessagesGroup3;
        h77 h77Var2 = this.m3;
        c77 c77Var = h77Var2.J;
        int measuredHeight = c77Var.getMeasuredHeight();
        d77 d77Var3 = h77Var2.N;
        int childCount = d77Var3.getChildCount();
        boolean z = false;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = d77Var3.getChildAt(i8);
            if (childAt instanceof nb2) {
                nb2 nb2Var = (nb2) childAt;
                RectF rectF = vrf.h;
                vrf.c(nb2Var, c77Var, rectF);
                float f2 = rectF.top;
                int i9 = (int) f2;
                childAt.getMeasuredHeight();
                int i10 = i9 >= 0 ? 0 : -i9;
                int measuredHeight2 = childAt.getMeasuredHeight();
                if (measuredHeight2 > measuredHeight) {
                    measuredHeight2 = i10 + measuredHeight;
                }
                nb2Var.X3(i10, measuredHeight2 - i10, measuredHeight, f2, f2, c77Var.getMeasuredWidth(), c77Var.getMeasuredHeight(), 0, 0, 0);
            }
        }
        boolean z2 = true;
        canvas.saveLayerAlpha(0.0f, getScrollY() + 1, getWidth(), (getHeight() + getScrollY()) - 1, jq7.d4, 31);
        Canvas canvas2 = canvas;
        canvas2.save();
        int childCount2 = getChildCount();
        i57 i57Var2 = null;
        for (int i11 = 0; i11 < childCount2; i11++) {
            View childAt2 = getChildAt(i11);
            if ((childAt2 instanceof nb2) && ((currentMessagesGroup3 = ((nb2) childAt2).getCurrentMessagesGroup()) == null || currentMessagesGroup3 != i57Var2)) {
                i57Var2 = currentMessagesGroup3;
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
            if (i12 != 2 || d77Var3.Z1) {
                int i14 = z ? 1 : 0;
                ?? r9 = z;
                while (i14 < childCount2) {
                    View childAt3 = d77Var3.getChildAt(i14);
                    if (childAt3 instanceof nb2) {
                        nb2 nb2Var2 = (nb2) childAt3;
                        if (childAt3.getY() <= d77Var3.getHeight() && childAt3.getY() + childAt3.getHeight() >= 0.0f && (currentMessagesGroup2 = nb2Var2.getCurrentMessagesGroup()) != null) {
                            h57 h57Var = currentMessagesGroup2.m;
                            if ((i12 != 0 || currentMessagesGroup2.d.size() != z2) && ((i12 != z2 || h57Var.i) && ((i12 != 0 || !nb2Var2.getMessageObject().Z) && (i12 != z2 || nb2Var2.getMessageObject().Z)))) {
                                boolean z3 = nb2Var2.lb;
                                if (i12 == i13) {
                                    if (!z3) {
                                    }
                                    if (!arrayList.contains(currentMessagesGroup2)) {
                                        h57Var.a = r9;
                                        h57Var.b = r9;
                                        h57Var.c = r9;
                                        h57Var.d = r9;
                                        h57Var.l = r9;
                                        h57Var.k = r9;
                                        h57Var.m = nb2Var2;
                                        arrayList.add(currentMessagesGroup2);
                                    }
                                    h57Var.k = nb2Var2.Y2();
                                    h57Var.l = nb2Var2.X2();
                                    x = (int) (nb2Var2.getX() + nb2Var2.getBackgroundDrawableLeft());
                                    x2 = (int) (nb2Var2.getX() + nb2Var2.getBackgroundDrawableRight());
                                    y = (int) (nb2Var2.getY() + nb2Var2.getPaddingTop() + nb2Var2.getBackgroundDrawableTop());
                                    y2 = (int) (nb2Var2.getY() + nb2Var2.getPaddingTop() + nb2Var2.getBackgroundDrawableBottom());
                                    if ((nb2Var2.getCurrentPosition().l & 4) == 0) {
                                        y -= pm.M(10.0f);
                                    }
                                    if ((nb2Var2.getCurrentPosition().l & 8) == 0) {
                                        y2 += pm.M(10.0f);
                                    }
                                    if (nb2Var2.lb) {
                                        h57Var.m = nb2Var2;
                                    }
                                    i4 = h57Var.b;
                                    if (i4 != 0 || y < i4) {
                                        h57Var.b = y;
                                    }
                                    i5 = h57Var.d;
                                    if (i5 != 0 || y2 > i5) {
                                        h57Var.d = y2;
                                    }
                                    i6 = h57Var.a;
                                    if (i6 != 0 || x < i6) {
                                        h57Var.a = x;
                                    }
                                    i7 = h57Var.c;
                                    if (i7 != 0 || x2 > i7) {
                                        h57Var.c = x2;
                                    }
                                } else {
                                    if (z3) {
                                    }
                                    if (!arrayList.contains(currentMessagesGroup2)) {
                                    }
                                    h57Var.k = nb2Var2.Y2();
                                    h57Var.l = nb2Var2.X2();
                                    x = (int) (nb2Var2.getX() + nb2Var2.getBackgroundDrawableLeft());
                                    x2 = (int) (nb2Var2.getX() + nb2Var2.getBackgroundDrawableRight());
                                    y = (int) (nb2Var2.getY() + nb2Var2.getPaddingTop() + nb2Var2.getBackgroundDrawableTop());
                                    y2 = (int) (nb2Var2.getY() + nb2Var2.getPaddingTop() + nb2Var2.getBackgroundDrawableBottom());
                                    if ((nb2Var2.getCurrentPosition().l & 4) == 0) {
                                    }
                                    if ((nb2Var2.getCurrentPosition().l & 8) == 0) {
                                    }
                                    if (nb2Var2.lb) {
                                    }
                                    i4 = h57Var.b;
                                    if (i4 != 0) {
                                    }
                                    h57Var.b = y;
                                    i5 = h57Var.d;
                                    if (i5 != 0) {
                                    }
                                    h57Var.d = y2;
                                    i6 = h57Var.a;
                                    if (i6 != 0) {
                                    }
                                    h57Var.a = x;
                                    i7 = h57Var.c;
                                    if (i7 != 0) {
                                    }
                                    h57Var.c = x2;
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
                    i57 i57Var3 = (i57) arrayList6.get(i15);
                    if (i57Var3 == null) {
                        arrayList5 = arrayList6;
                        d77Var2 = d77Var3;
                        h77Var = h77Var2;
                        i3 = i15;
                    } else {
                        h57 h57Var2 = i57Var3.m;
                        float a2 = h57Var2.m.a2(z2);
                        float f3 = h57Var2.a + a2 + h57Var2.e;
                        float f4 = h57Var2.b + h57Var2.f;
                        float f5 = h57Var2.g + h57Var2.c + a2;
                        float f6 = h57Var2.d + h57Var2.h;
                        if (f4 < (-pm.M(20.0f))) {
                            f4 = -pm.M(20.0f);
                        }
                        if (f6 > pm.M(20.0f) + d77Var3.getMeasuredHeight()) {
                            f6 = pm.M(20.0f) + d77Var3.getMeasuredHeight();
                        }
                        boolean z4 = (h57Var2.m.getScaleX() == 1.0f && h57Var2.m.getScaleY() == 1.0f) ? false : z2;
                        if (z4) {
                            canvas2.save();
                            arrayList4 = arrayList6;
                            i57Var = i57Var3;
                            d77Var = d77Var3;
                            canvas2.scale(h57Var2.m.getScaleX(), h57Var2.m.getScaleY(), op1.x(f5, f3, 2.0f, f3), op1.x(f6, f4, 2.0f, f4));
                        } else {
                            arrayList4 = arrayList6;
                            i57Var = i57Var3;
                            d77Var = d77Var3;
                        }
                        float f7 = f4;
                        float f8 = f6;
                        d77Var2 = d77Var;
                        arrayList5 = arrayList4;
                        h77Var = h77Var2;
                        i57 i57Var4 = i57Var;
                        i3 = i15;
                        h57Var2.m.K0(canvas, (int) f3, (int) f4, (int) f5, (int) f6, h57Var2.k, h57Var2.l, false, 0);
                        h57Var2.m = null;
                        h57Var2.o = i57Var4.c;
                        if (z4) {
                            canvas.restore();
                            for (int i16 = 0; i16 < childCount2; i16++) {
                                View childAt4 = d77Var2.getChildAt(i16);
                                if (childAt4 instanceof nb2) {
                                    nb2 nb2Var3 = (nb2) childAt4;
                                    if (nb2Var3.getCurrentMessagesGroup() == i57Var4) {
                                        int left = nb2Var3.getLeft();
                                        int top = nb2Var3.getTop();
                                        childAt4.setPivotX(((f5 - f3) / 2.0f) + (f3 - left));
                                        childAt4.setPivotY(((f8 - f7) / 2.0f) + (f7 - top));
                                    }
                                }
                            }
                        }
                    }
                    i15 = i3 + 1;
                    canvas2 = canvas;
                    d77Var3 = d77Var2;
                    h77Var2 = h77Var;
                    arrayList6 = arrayList5;
                    z2 = true;
                }
            }
            i12++;
            canvas2 = canvas;
            d77Var3 = d77Var3;
            h77Var2 = h77Var2;
            z = false;
            z2 = true;
        }
        ArrayList arrayList7 = arrayList;
        d77 d77Var4 = d77Var3;
        h77 h77Var3 = h77Var2;
        float f9 = 0.0f;
        super.dispatchDraw(canvas);
        int childCount3 = getChildCount();
        i57 i57Var5 = null;
        int i17 = 0;
        while (i17 < childCount3) {
            View childAt5 = getChildAt(i17);
            if (childAt5 instanceof nb2) {
                nb2 nb2Var4 = (nb2) childAt5;
                i57 currentMessagesGroup4 = nb2Var4.getCurrentMessagesGroup();
                if (currentMessagesGroup4 == null) {
                    i2 = i;
                    f = f9;
                    h77Var3.h(nb2Var4.getBoundsLeft(), nb2Var4.getY(), nb2Var4.getBoundsRight(), nb2Var4.getY() + nb2Var4.getHeight(), canvas);
                } else if (currentMessagesGroup4 != i57Var5) {
                    i2 = i;
                    f = f9;
                }
                i57Var5 = currentMessagesGroup4;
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
            if (i19 != 2 || d77Var4.Z1) {
                int i20 = 0;
                while (i20 < childCount3) {
                    View childAt6 = d77Var4.getChildAt(i20);
                    if (childAt6 instanceof nb2) {
                        nb2 nb2Var5 = (nb2) childAt6;
                        if (childAt6.getY() <= d77Var4.getHeight() && childAt6.getY() + childAt6.getHeight() >= f10 && (currentMessagesGroup = nb2Var5.getCurrentMessagesGroup()) != null) {
                            h57 h57Var3 = currentMessagesGroup.m;
                            int i21 = i19 == 0 ? 1 : 1;
                            if ((i19 != i21 || h57Var3.i) && ((i19 != 0 || !nb2Var5.getMessageObject().Z) && (i19 != 1 || nb2Var5.getMessageObject().Z))) {
                                boolean z5 = nb2Var5.lb;
                                if (i19 != 2 ? !z5 : z5) {
                                    arrayList3 = arrayList7;
                                    if (!arrayList3.contains(currentMessagesGroup)) {
                                        h57Var3.a = 0;
                                        h57Var3.b = 0;
                                        h57Var3.c = 0;
                                        h57Var3.d = 0;
                                        h57Var3.l = false;
                                        h57Var3.k = false;
                                        h57Var3.m = nb2Var5;
                                        arrayList3.add(currentMessagesGroup);
                                    }
                                    h57Var3.k = nb2Var5.Y2();
                                    h57Var3.l = nb2Var5.X2();
                                    int x3 = (int) (nb2Var5.getX() + nb2Var5.getBackgroundDrawableLeft());
                                    int x4 = (int) (nb2Var5.getX() + nb2Var5.getBackgroundDrawableRight());
                                    int y3 = (int) (nb2Var5.getY() + nb2Var5.getPaddingTop() + nb2Var5.getBackgroundDrawableTop());
                                    int y4 = (int) (nb2Var5.getY() + nb2Var5.getPaddingTop() + nb2Var5.getBackgroundDrawableBottom());
                                    if ((nb2Var5.getCurrentPosition().l & 4) == 0) {
                                        y3 -= pm.M(10.0f);
                                    }
                                    if ((nb2Var5.getCurrentPosition().l & 8) == 0) {
                                        y4 += pm.M(10.0f);
                                    }
                                    if (nb2Var5.lb) {
                                        h57Var3.m = nb2Var5;
                                    }
                                    int i22 = h57Var3.b;
                                    if (i22 == 0 || y3 < i22) {
                                        h57Var3.b = y3;
                                    }
                                    int i23 = h57Var3.d;
                                    if (i23 == 0 || y4 > i23) {
                                        h57Var3.d = y4;
                                    }
                                    int i24 = h57Var3.a;
                                    if (i24 == 0 || x3 < i24) {
                                        h57Var3.a = x3;
                                    }
                                    int i25 = h57Var3.c;
                                    if (i25 == 0 || x4 > i25) {
                                        h57Var3.c = x4;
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
                    h57 h57Var4 = ((i57) arrayList2.get(i26)).m;
                    float a22 = h57Var4.m.a2(true);
                    float f11 = h57Var4.a + a22 + h57Var4.e;
                    float f12 = h57Var4.b + h57Var4.f;
                    float f13 = h57Var4.c + a22 + h57Var4.g;
                    float f14 = h57Var4.d + h57Var4.h;
                    if (f12 < (-pm.M(20.0f))) {
                        f12 = -pm.M(20.0f);
                    }
                    if (f14 > pm.M(20.0f) + d77Var4.getMeasuredHeight()) {
                        f14 = pm.M(20.0f) + d77Var4.getMeasuredHeight();
                    }
                    float f15 = f14;
                    h77 h77Var4 = h77Var3;
                    h77Var4.h(f11, f12, f13, f15, canvas);
                    h77Var3 = h77Var4;
                    h57Var4.m = null;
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
        qg2 qg2Var = this.l3;
        qg2Var.l(canvas, rectF2, 1, e);
        rectF2.set(f10, (getHeight() + getScrollY()) - pm.M(14.0f), getWidth(), getHeight() + getScrollY());
        qg2Var.l(canvas, rectF2, i18, e2);
        canvas.restore();
        canvas.restore();
        canvas.restore();
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        nb2 nb2Var;
        h77 h77Var = this.m3;
        if (h77Var.w && ((view == (nb2Var = h77Var.T) && nb2Var != null && nb2Var.getCurrentPosition() == null) || view == h77Var.a0)) {
            return false;
        }
        if (!(view instanceof nb2)) {
            return true;
        }
        nb2 nb2Var2 = (nb2) view;
        nb2Var2.setInvalidatesParent(true);
        nb2Var2.T0(canvas);
        canvas.save();
        canvas.translate(nb2Var2.getX(), nb2Var2.getY());
        canvas.scale(nb2Var2.getScaleX(), nb2Var2.getScaleY(), nb2Var2.getPivotX(), nb2Var2.getPivotY());
        if (nb2Var2.L0() && nb2Var2.getCurrentPosition() == null) {
            canvas.save();
            canvas.translate(0.0f, nb2Var2.getPaddingTop());
            nb2Var2.M0(canvas, true, false);
            canvas.restore();
        }
        canvas.restore();
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.save();
        canvas.translate(nb2Var2.getX(), nb2Var2.getY() + nb2Var2.getPaddingTop());
        canvas.scale(nb2Var2.getScaleX(), nb2Var2.getScaleY(), nb2Var2.getPivotX(), nb2Var2.getPivotY());
        if (nb2Var2.getCurrentPosition() != null && (((nb2Var2.getCurrentPosition().l & nb2Var2.y()) != 0 && (nb2Var2.getCurrentPosition().l & 1) != 0) || (nb2Var2.getCurrentMessagesGroup() != null && nb2Var2.getCurrentMessagesGroup().i))) {
            nb2Var2.R0(nb2Var2.getAlpha(), canvas, false);
        }
        if (nb2Var2.getCurrentPosition() != null && (((nb2Var2.getCurrentPosition().l & 8) != 0 && (nb2Var2.getCurrentPosition().l & 1) != 0) || (nb2Var2.getCurrentMessagesGroup() != null && nb2Var2.getCurrentMessagesGroup().i))) {
            nb2Var2.s1(canvas, nb2Var2.getAlpha(), null);
            nb2Var2.W0(canvas, nb2Var2.getAlpha());
        }
        if (nb2Var2.getCurrentPosition() != null) {
            nb2Var2.j1(canvas, nb2Var2.getAlpha());
        }
        if (nb2Var2.getCurrentPosition() == null || nb2Var2.getCurrentPosition().h) {
            nb2Var2.D1(nb2Var2.getAlpha(), canvas, true);
        }
        nb2Var2.k1(canvas);
        nb2Var2.getTransitionParams().d();
        canvas.restore();
        nb2Var2.setInvalidatesParent(false);
        return drawChild;
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getTop() != 0 && (childAt instanceof g77)) {
                g77 g77Var = (g77) childAt;
                g77Var.Ye = childAt.getTop();
                g77Var.Ze = childAt.getBottom();
                g77Var.af = g77Var.getMessageObject().j1();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        h77 h77Var = this.m3;
        int M = pm.M(h77Var.Q.isEmpty() ? -6.0f : 48.0f);
        ViewGroup viewGroup = h77Var.c0;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, ((pm.q.y - (M + (viewGroup == null ? 0 : viewGroup.getMeasuredHeight()))) - pm.M(8.0f)) - h77Var.d.b), TLObject.FLAG_31));
        int max = Math.max(pm.M(12.0f) + (h77Var.s0 ? h77Var.b0 : h77Var.Z.l()), -((pm.M(7.0f) + h77Var.u0[0]) - getMeasuredWidth()));
        float max2 = Math.max(1, getMeasuredWidth() - max) / Math.max(1, ((getMeasuredWidth() - max) - pm.M(8.0f)) + Math.max(0, h77Var.R - ((getMeasuredWidth() - max) - pm.M((h77Var.S.i() ? 0 : 40) + 8))));
        setPivotX(getMeasuredWidth());
        setPivotY(getMeasuredHeight());
        setScaleX(max2);
        setScaleY(max2);
    }
}
