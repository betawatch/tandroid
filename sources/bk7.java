// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class bk7 extends uo9 {
    public final ArrayList i3;
    public final io j3;
    public final io k3;
    public final b73 l3;
    public final /* synthetic */ fk7 m3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bk7(fk7 fk7Var, Context context, h8c h8cVar) {
        super(context, h8cVar);
        this.m3 = fk7Var;
        this.i3 = new ArrayList(10);
        m93 m93Var = m93.h;
        this.j3 = new io(this, 0L, 360L, m93Var);
        this.k3 = new io(this, 0L, 360L, m93Var);
        this.l3 = new b73((byte) 13);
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
    @Override // uo9, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList;
        int i;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ai7 currentMessagesGroup;
        int i2;
        float f;
        ArrayList arrayList4;
        ai7 ai7Var;
        bk7 bk7Var;
        bk7 bk7Var2;
        ArrayList arrayList5;
        fk7 fk7Var;
        int i3;
        ai7 currentMessagesGroup2;
        int x;
        int x2;
        int y;
        int y2;
        int i4;
        int i5;
        int i6;
        int i7;
        ai7 currentMessagesGroup3;
        fk7 fk7Var2 = this.m3;
        ak7 ak7Var = fk7Var2.J;
        int measuredHeight = ak7Var.getMeasuredHeight();
        bk7 bk7Var3 = fk7Var2.N;
        int childCount = bk7Var3.getChildCount();
        boolean z = false;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = bk7Var3.getChildAt(i8);
            if (childAt instanceof eg2) {
                eg2 eg2Var = (eg2) childAt;
                RectF rectF = c6d.h;
                c6d.c(eg2Var, ak7Var, rectF);
                float f2 = rectF.top;
                int i9 = (int) f2;
                childAt.getMeasuredHeight();
                int i10 = i9 >= 0 ? 0 : -i9;
                int measuredHeight2 = childAt.getMeasuredHeight();
                if (measuredHeight2 > measuredHeight) {
                    measuredHeight2 = i10 + measuredHeight;
                }
                eg2Var.T3(i10, measuredHeight2 - i10, measuredHeight, f2, f2, ak7Var.getMeasuredWidth(), ak7Var.getMeasuredHeight(), 0, 0, 0);
            }
        }
        boolean z2 = true;
        canvas.saveLayerAlpha(0.0f, getScrollY() + 1, getWidth(), (getHeight() + getScrollY()) - 1, j38.d4, 31);
        Canvas canvas2 = canvas;
        canvas2.save();
        int childCount2 = getChildCount();
        ai7 ai7Var2 = null;
        for (int i11 = 0; i11 < childCount2; i11++) {
            View childAt2 = getChildAt(i11);
            if ((childAt2 instanceof eg2) && ((currentMessagesGroup3 = ((eg2) childAt2).getCurrentMessagesGroup()) == null || currentMessagesGroup3 != ai7Var2)) {
                ai7Var2 = currentMessagesGroup3;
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
            if (i12 != 2 || bk7Var3.Z1) {
                int i14 = z ? 1 : 0;
                ?? r9 = z;
                while (i14 < childCount2) {
                    View childAt3 = bk7Var3.getChildAt(i14);
                    if (childAt3 instanceof eg2) {
                        eg2 eg2Var2 = (eg2) childAt3;
                        if (childAt3.getY() <= bk7Var3.getHeight() && childAt3.getY() + childAt3.getHeight() >= 0.0f && (currentMessagesGroup2 = eg2Var2.getCurrentMessagesGroup()) != null) {
                            zh7 zh7Var = currentMessagesGroup2.m;
                            if ((i12 != 0 || currentMessagesGroup2.d.size() != z2) && ((i12 != z2 || zh7Var.i) && ((i12 != 0 || !eg2Var2.getMessageObject().Z) && (i12 != z2 || eg2Var2.getMessageObject().Z)))) {
                                boolean z3 = eg2Var2.Ya;
                                if (i12 == i13) {
                                    if (!z3) {
                                    }
                                    if (!arrayList.contains(currentMessagesGroup2)) {
                                        zh7Var.a = r9;
                                        zh7Var.b = r9;
                                        zh7Var.c = r9;
                                        zh7Var.d = r9;
                                        zh7Var.l = r9;
                                        zh7Var.k = r9;
                                        zh7Var.m = eg2Var2;
                                        arrayList.add(currentMessagesGroup2);
                                    }
                                    zh7Var.k = eg2Var2.V2();
                                    zh7Var.l = eg2Var2.U2();
                                    x = (int) (eg2Var2.getX() + eg2Var2.getBackgroundDrawableLeft());
                                    x2 = (int) (eg2Var2.getX() + eg2Var2.getBackgroundDrawableRight());
                                    y = (int) (eg2Var2.getY() + eg2Var2.getPaddingTop() + eg2Var2.getBackgroundDrawableTop());
                                    y2 = (int) (eg2Var2.getY() + eg2Var2.getPaddingTop() + eg2Var2.getBackgroundDrawableBottom());
                                    if ((eg2Var2.getCurrentPosition().l & 4) == 0) {
                                        y -= cn.M(10.0f);
                                    }
                                    if ((eg2Var2.getCurrentPosition().l & 8) == 0) {
                                        y2 += cn.M(10.0f);
                                    }
                                    if (eg2Var2.Ya) {
                                        zh7Var.m = eg2Var2;
                                    }
                                    i4 = zh7Var.b;
                                    if (i4 != 0 || y < i4) {
                                        zh7Var.b = y;
                                    }
                                    i5 = zh7Var.d;
                                    if (i5 != 0 || y2 > i5) {
                                        zh7Var.d = y2;
                                    }
                                    i6 = zh7Var.a;
                                    if (i6 != 0 || x < i6) {
                                        zh7Var.a = x;
                                    }
                                    i7 = zh7Var.c;
                                    if (i7 != 0 || x2 > i7) {
                                        zh7Var.c = x2;
                                    }
                                } else {
                                    if (z3) {
                                    }
                                    if (!arrayList.contains(currentMessagesGroup2)) {
                                    }
                                    zh7Var.k = eg2Var2.V2();
                                    zh7Var.l = eg2Var2.U2();
                                    x = (int) (eg2Var2.getX() + eg2Var2.getBackgroundDrawableLeft());
                                    x2 = (int) (eg2Var2.getX() + eg2Var2.getBackgroundDrawableRight());
                                    y = (int) (eg2Var2.getY() + eg2Var2.getPaddingTop() + eg2Var2.getBackgroundDrawableTop());
                                    y2 = (int) (eg2Var2.getY() + eg2Var2.getPaddingTop() + eg2Var2.getBackgroundDrawableBottom());
                                    if ((eg2Var2.getCurrentPosition().l & 4) == 0) {
                                    }
                                    if ((eg2Var2.getCurrentPosition().l & 8) == 0) {
                                    }
                                    if (eg2Var2.Ya) {
                                    }
                                    i4 = zh7Var.b;
                                    if (i4 != 0) {
                                    }
                                    zh7Var.b = y;
                                    i5 = zh7Var.d;
                                    if (i5 != 0) {
                                    }
                                    zh7Var.d = y2;
                                    i6 = zh7Var.a;
                                    if (i6 != 0) {
                                    }
                                    zh7Var.a = x;
                                    i7 = zh7Var.c;
                                    if (i7 != 0) {
                                    }
                                    zh7Var.c = x2;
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
                    ai7 ai7Var3 = (ai7) arrayList6.get(i15);
                    if (ai7Var3 == null) {
                        arrayList5 = arrayList6;
                        bk7Var2 = bk7Var3;
                        fk7Var = fk7Var2;
                        i3 = i15;
                    } else {
                        zh7 zh7Var2 = ai7Var3.m;
                        float X1 = zh7Var2.m.X1(z2);
                        float f3 = zh7Var2.a + X1 + zh7Var2.e;
                        float f4 = zh7Var2.b + zh7Var2.f;
                        float f5 = zh7Var2.g + zh7Var2.c + X1;
                        float f6 = zh7Var2.d + zh7Var2.h;
                        if (f4 < (-cn.M(20.0f))) {
                            f4 = -cn.M(20.0f);
                        }
                        if (f6 > cn.M(20.0f) + bk7Var3.getMeasuredHeight()) {
                            f6 = cn.M(20.0f) + bk7Var3.getMeasuredHeight();
                        }
                        boolean z4 = (zh7Var2.m.getScaleX() == 1.0f && zh7Var2.m.getScaleY() == 1.0f) ? false : z2;
                        if (z4) {
                            canvas2.save();
                            arrayList4 = arrayList6;
                            ai7Var = ai7Var3;
                            bk7Var = bk7Var3;
                            canvas2.scale(zh7Var2.m.getScaleX(), zh7Var2.m.getScaleY(), ds1.x(f5, f3, 2.0f, f3), ds1.x(f6, f4, 2.0f, f4));
                        } else {
                            arrayList4 = arrayList6;
                            ai7Var = ai7Var3;
                            bk7Var = bk7Var3;
                        }
                        float f7 = f4;
                        float f8 = f6;
                        bk7Var2 = bk7Var;
                        arrayList5 = arrayList4;
                        fk7Var = fk7Var2;
                        ai7 ai7Var4 = ai7Var;
                        i3 = i15;
                        zh7Var2.m.L0(canvas, (int) f3, (int) f4, (int) f5, (int) f6, zh7Var2.k, zh7Var2.l, false, 0);
                        zh7Var2.m = null;
                        zh7Var2.o = ai7Var4.c;
                        if (z4) {
                            canvas.restore();
                            for (int i16 = 0; i16 < childCount2; i16++) {
                                View childAt4 = bk7Var2.getChildAt(i16);
                                if (childAt4 instanceof eg2) {
                                    eg2 eg2Var3 = (eg2) childAt4;
                                    if (eg2Var3.getCurrentMessagesGroup() == ai7Var4) {
                                        int left = eg2Var3.getLeft();
                                        int top = eg2Var3.getTop();
                                        childAt4.setPivotX(((f5 - f3) / 2.0f) + (f3 - left));
                                        childAt4.setPivotY(((f8 - f7) / 2.0f) + (f7 - top));
                                    }
                                }
                            }
                        }
                    }
                    i15 = i3 + 1;
                    canvas2 = canvas;
                    bk7Var3 = bk7Var2;
                    fk7Var2 = fk7Var;
                    arrayList6 = arrayList5;
                    z2 = true;
                }
            }
            i12++;
            canvas2 = canvas;
            bk7Var3 = bk7Var3;
            fk7Var2 = fk7Var2;
            z = false;
            z2 = true;
        }
        ArrayList arrayList7 = arrayList;
        bk7 bk7Var4 = bk7Var3;
        fk7 fk7Var3 = fk7Var2;
        float f9 = 0.0f;
        super.dispatchDraw(canvas);
        int childCount3 = getChildCount();
        ai7 ai7Var5 = null;
        int i17 = 0;
        while (i17 < childCount3) {
            View childAt5 = getChildAt(i17);
            if (childAt5 instanceof eg2) {
                eg2 eg2Var4 = (eg2) childAt5;
                ai7 currentMessagesGroup4 = eg2Var4.getCurrentMessagesGroup();
                if (currentMessagesGroup4 == null) {
                    i2 = i;
                    f = f9;
                    fk7Var3.h(eg2Var4.getBoundsLeft(), eg2Var4.getY(), eg2Var4.getBoundsRight(), eg2Var4.getY() + eg2Var4.getHeight(), canvas);
                } else if (currentMessagesGroup4 != ai7Var5) {
                    i2 = i;
                    f = f9;
                }
                ai7Var5 = currentMessagesGroup4;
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
            if (i19 != 2 || bk7Var4.Z1) {
                int i20 = 0;
                while (i20 < childCount3) {
                    View childAt6 = bk7Var4.getChildAt(i20);
                    if (childAt6 instanceof eg2) {
                        eg2 eg2Var5 = (eg2) childAt6;
                        if (childAt6.getY() <= bk7Var4.getHeight() && childAt6.getY() + childAt6.getHeight() >= f10 && (currentMessagesGroup = eg2Var5.getCurrentMessagesGroup()) != null) {
                            zh7 zh7Var3 = currentMessagesGroup.m;
                            int i21 = i19 == 0 ? 1 : 1;
                            if ((i19 != i21 || zh7Var3.i) && ((i19 != 0 || !eg2Var5.getMessageObject().Z) && (i19 != 1 || eg2Var5.getMessageObject().Z))) {
                                boolean z5 = eg2Var5.Ya;
                                if (i19 != 2 ? !z5 : z5) {
                                    arrayList3 = arrayList7;
                                    if (!arrayList3.contains(currentMessagesGroup)) {
                                        zh7Var3.a = 0;
                                        zh7Var3.b = 0;
                                        zh7Var3.c = 0;
                                        zh7Var3.d = 0;
                                        zh7Var3.l = false;
                                        zh7Var3.k = false;
                                        zh7Var3.m = eg2Var5;
                                        arrayList3.add(currentMessagesGroup);
                                    }
                                    zh7Var3.k = eg2Var5.V2();
                                    zh7Var3.l = eg2Var5.U2();
                                    int x3 = (int) (eg2Var5.getX() + eg2Var5.getBackgroundDrawableLeft());
                                    int x4 = (int) (eg2Var5.getX() + eg2Var5.getBackgroundDrawableRight());
                                    int y3 = (int) (eg2Var5.getY() + eg2Var5.getPaddingTop() + eg2Var5.getBackgroundDrawableTop());
                                    int y4 = (int) (eg2Var5.getY() + eg2Var5.getPaddingTop() + eg2Var5.getBackgroundDrawableBottom());
                                    if ((eg2Var5.getCurrentPosition().l & 4) == 0) {
                                        y3 -= cn.M(10.0f);
                                    }
                                    if ((eg2Var5.getCurrentPosition().l & 8) == 0) {
                                        y4 += cn.M(10.0f);
                                    }
                                    if (eg2Var5.Ya) {
                                        zh7Var3.m = eg2Var5;
                                    }
                                    int i22 = zh7Var3.b;
                                    if (i22 == 0 || y3 < i22) {
                                        zh7Var3.b = y3;
                                    }
                                    int i23 = zh7Var3.d;
                                    if (i23 == 0 || y4 > i23) {
                                        zh7Var3.d = y4;
                                    }
                                    int i24 = zh7Var3.a;
                                    if (i24 == 0 || x3 < i24) {
                                        zh7Var3.a = x3;
                                    }
                                    int i25 = zh7Var3.c;
                                    if (i25 == 0 || x4 > i25) {
                                        zh7Var3.c = x4;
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
                    zh7 zh7Var4 = ((ai7) arrayList2.get(i26)).m;
                    float X12 = zh7Var4.m.X1(true);
                    float f11 = zh7Var4.a + X12 + zh7Var4.e;
                    float f12 = zh7Var4.b + zh7Var4.f;
                    float f13 = zh7Var4.c + X12 + zh7Var4.g;
                    float f14 = zh7Var4.d + zh7Var4.h;
                    if (f12 < (-cn.M(20.0f))) {
                        f12 = -cn.M(20.0f);
                    }
                    if (f14 > cn.M(20.0f) + bk7Var4.getMeasuredHeight()) {
                        f14 = cn.M(20.0f) + bk7Var4.getMeasuredHeight();
                    }
                    float f15 = f14;
                    fk7 fk7Var4 = fk7Var3;
                    fk7Var4.h(f11, f12, f13, f15, canvas);
                    fk7Var3 = fk7Var4;
                    zh7Var4.m = null;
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
        RectF rectF2 = cn.P;
        rectF2.set(f10, getScrollY(), getWidth(), cn.M(14.0f) + getScrollY());
        b73 b73Var = this.l3;
        b73Var.l(canvas, rectF2, 1, e);
        rectF2.set(f10, (getHeight() + getScrollY()) - cn.M(14.0f), getWidth(), getHeight() + getScrollY());
        b73Var.l(canvas, rectF2, i18, e2);
        canvas.restore();
        canvas.restore();
        canvas.restore();
    }

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        eg2 eg2Var;
        fk7 fk7Var = this.m3;
        if (fk7Var.w && ((view == (eg2Var = fk7Var.T) && eg2Var != null && eg2Var.getCurrentPosition() == null) || view == fk7Var.a0)) {
            return false;
        }
        if (!(view instanceof eg2)) {
            return true;
        }
        eg2 eg2Var2 = (eg2) view;
        eg2Var2.setInvalidatesParent(true);
        eg2Var2.T0(canvas);
        canvas.save();
        canvas.translate(eg2Var2.getX(), eg2Var2.getY());
        canvas.scale(eg2Var2.getScaleX(), eg2Var2.getScaleY(), eg2Var2.getPivotX(), eg2Var2.getPivotY());
        if (eg2Var2.M0() && eg2Var2.getCurrentPosition() == null) {
            canvas.save();
            canvas.translate(0.0f, eg2Var2.getPaddingTop());
            eg2Var2.N0(canvas, true, false);
            canvas.restore();
        }
        canvas.restore();
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.save();
        canvas.translate(eg2Var2.getX(), eg2Var2.getY() + eg2Var2.getPaddingTop());
        canvas.scale(eg2Var2.getScaleX(), eg2Var2.getScaleY(), eg2Var2.getPivotX(), eg2Var2.getPivotY());
        if (eg2Var2.getCurrentPosition() != null && (((eg2Var2.getCurrentPosition().l & eg2Var2.z()) != 0 && (eg2Var2.getCurrentPosition().l & 1) != 0) || (eg2Var2.getCurrentMessagesGroup() != null && eg2Var2.getCurrentMessagesGroup().i))) {
            eg2Var2.R0(eg2Var2.getAlpha(), canvas, false);
        }
        if (eg2Var2.getCurrentPosition() != null && (((eg2Var2.getCurrentPosition().l & 8) != 0 && (eg2Var2.getCurrentPosition().l & 1) != 0) || (eg2Var2.getCurrentMessagesGroup() != null && eg2Var2.getCurrentMessagesGroup().i))) {
            eg2Var2.r1(canvas, eg2Var2.getAlpha(), null);
            eg2Var2.W0(canvas, eg2Var2.getAlpha());
        }
        if (eg2Var2.getCurrentPosition() != null) {
            eg2Var2.i1(canvas, eg2Var2.getAlpha());
        }
        if (eg2Var2.getCurrentPosition() == null || eg2Var2.getCurrentPosition().h) {
            eg2Var2.B1(eg2Var2.getAlpha(), canvas, true);
        }
        eg2Var2.j1(canvas);
        eg2Var2.getTransitionParams().d();
        canvas.restore();
        eg2Var2.setInvalidatesParent(false);
        return drawChild;
    }

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getTop() != 0 && (childAt instanceof ek7)) {
                ek7 ek7Var = (ek7) childAt;
                ek7Var.Ke = childAt.getTop();
                ek7Var.Le = childAt.getBottom();
                ek7Var.Me = ek7Var.getMessageObject().i1();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        fk7 fk7Var = this.m3;
        int M = cn.M(fk7Var.Q.isEmpty() ? -6.0f : 48.0f);
        ViewGroup viewGroup = fk7Var.c0;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, ((cn.q.y - (M + (viewGroup == null ? 0 : viewGroup.getMeasuredHeight()))) - cn.M(8.0f)) - fk7Var.d.b), TLObject.FLAG_31));
        int max = Math.max(cn.M(12.0f) + (fk7Var.s0 ? fk7Var.b0 : fk7Var.Z.l()), -((cn.M(7.0f) + fk7Var.u0[0]) - getMeasuredWidth()));
        float max2 = Math.max(1, getMeasuredWidth() - max) / Math.max(1, ((getMeasuredWidth() - max) - cn.M(8.0f)) + Math.max(0, fk7Var.R - ((getMeasuredWidth() - max) - cn.M((fk7Var.S.i() ? 0 : 40) + 8))));
        setPivotX(getMeasuredWidth());
        setPivotY(getMeasuredHeight());
        setScaleX(max2);
        setScaleY(max2);
    }
}
