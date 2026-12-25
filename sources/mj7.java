// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class mj7 extends un9 {
    public final ArrayList i3;
    public final io j3;
    public final io k3;
    public final z63 l3;
    public final /* synthetic */ qj7 m3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mj7(qj7 qj7Var, Context context, z6c z6cVar) {
        super(context, z6cVar);
        this.m3 = qj7Var;
        this.i3 = new ArrayList(10);
        k93 k93Var = k93.h;
        this.j3 = new io(this, 0L, 360L, k93Var);
        this.k3 = new io(this, 0L, 360L, k93Var);
        this.l3 = new z63((byte) 13);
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
    @Override // un9, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList;
        int i;
        ArrayList arrayList2;
        ArrayList arrayList3;
        lh7 currentMessagesGroup;
        int i2;
        float f;
        ArrayList arrayList4;
        lh7 lh7Var;
        mj7 mj7Var;
        mj7 mj7Var2;
        ArrayList arrayList5;
        qj7 qj7Var;
        int i3;
        lh7 currentMessagesGroup2;
        int x;
        int x2;
        int y;
        int y2;
        int i4;
        int i5;
        int i6;
        int i7;
        lh7 currentMessagesGroup3;
        qj7 qj7Var2 = this.m3;
        lj7 lj7Var = qj7Var2.J;
        int measuredHeight = lj7Var.getMeasuredHeight();
        mj7 mj7Var3 = qj7Var2.N;
        int childCount = mj7Var3.getChildCount();
        boolean z = false;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = mj7Var3.getChildAt(i8);
            if (childAt instanceof dg2) {
                dg2 dg2Var = (dg2) childAt;
                RectF rectF = r4d.h;
                r4d.c(dg2Var, lj7Var, rectF);
                float f2 = rectF.top;
                int i9 = (int) f2;
                childAt.getMeasuredHeight();
                int i10 = i9 >= 0 ? 0 : -i9;
                int measuredHeight2 = childAt.getMeasuredHeight();
                if (measuredHeight2 > measuredHeight) {
                    measuredHeight2 = i10 + measuredHeight;
                }
                dg2Var.T3(i10, measuredHeight2 - i10, measuredHeight, f2, f2, lj7Var.getMeasuredWidth(), lj7Var.getMeasuredHeight(), 0, 0, 0);
            }
        }
        boolean z2 = true;
        canvas.saveLayerAlpha(0.0f, getScrollY() + 1, getWidth(), (getHeight() + getScrollY()) - 1, v28.d4, 31);
        Canvas canvas2 = canvas;
        canvas2.save();
        int childCount2 = getChildCount();
        lh7 lh7Var2 = null;
        for (int i11 = 0; i11 < childCount2; i11++) {
            View childAt2 = getChildAt(i11);
            if ((childAt2 instanceof dg2) && ((currentMessagesGroup3 = ((dg2) childAt2).getCurrentMessagesGroup()) == null || currentMessagesGroup3 != lh7Var2)) {
                lh7Var2 = currentMessagesGroup3;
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
            if (i12 != 2 || mj7Var3.Z1) {
                int i14 = z ? 1 : 0;
                ?? r9 = z;
                while (i14 < childCount2) {
                    View childAt3 = mj7Var3.getChildAt(i14);
                    if (childAt3 instanceof dg2) {
                        dg2 dg2Var2 = (dg2) childAt3;
                        if (childAt3.getY() <= mj7Var3.getHeight() && childAt3.getY() + childAt3.getHeight() >= 0.0f && (currentMessagesGroup2 = dg2Var2.getCurrentMessagesGroup()) != null) {
                            kh7 kh7Var = currentMessagesGroup2.m;
                            if ((i12 != 0 || currentMessagesGroup2.d.size() != z2) && ((i12 != z2 || kh7Var.i) && ((i12 != 0 || !dg2Var2.getMessageObject().Z) && (i12 != z2 || dg2Var2.getMessageObject().Z)))) {
                                boolean z3 = dg2Var2.Ya;
                                if (i12 == i13) {
                                    if (!z3) {
                                    }
                                    if (!arrayList.contains(currentMessagesGroup2)) {
                                        kh7Var.a = r9;
                                        kh7Var.b = r9;
                                        kh7Var.c = r9;
                                        kh7Var.d = r9;
                                        kh7Var.l = r9;
                                        kh7Var.k = r9;
                                        kh7Var.m = dg2Var2;
                                        arrayList.add(currentMessagesGroup2);
                                    }
                                    kh7Var.k = dg2Var2.V2();
                                    kh7Var.l = dg2Var2.U2();
                                    x = (int) (dg2Var2.getX() + dg2Var2.getBackgroundDrawableLeft());
                                    x2 = (int) (dg2Var2.getX() + dg2Var2.getBackgroundDrawableRight());
                                    y = (int) (dg2Var2.getY() + dg2Var2.getPaddingTop() + dg2Var2.getBackgroundDrawableTop());
                                    y2 = (int) (dg2Var2.getY() + dg2Var2.getPaddingTop() + dg2Var2.getBackgroundDrawableBottom());
                                    if ((dg2Var2.getCurrentPosition().l & 4) == 0) {
                                        y -= cn.M(10.0f);
                                    }
                                    if ((dg2Var2.getCurrentPosition().l & 8) == 0) {
                                        y2 += cn.M(10.0f);
                                    }
                                    if (dg2Var2.Ya) {
                                        kh7Var.m = dg2Var2;
                                    }
                                    i4 = kh7Var.b;
                                    if (i4 != 0 || y < i4) {
                                        kh7Var.b = y;
                                    }
                                    i5 = kh7Var.d;
                                    if (i5 != 0 || y2 > i5) {
                                        kh7Var.d = y2;
                                    }
                                    i6 = kh7Var.a;
                                    if (i6 != 0 || x < i6) {
                                        kh7Var.a = x;
                                    }
                                    i7 = kh7Var.c;
                                    if (i7 != 0 || x2 > i7) {
                                        kh7Var.c = x2;
                                    }
                                } else {
                                    if (z3) {
                                    }
                                    if (!arrayList.contains(currentMessagesGroup2)) {
                                    }
                                    kh7Var.k = dg2Var2.V2();
                                    kh7Var.l = dg2Var2.U2();
                                    x = (int) (dg2Var2.getX() + dg2Var2.getBackgroundDrawableLeft());
                                    x2 = (int) (dg2Var2.getX() + dg2Var2.getBackgroundDrawableRight());
                                    y = (int) (dg2Var2.getY() + dg2Var2.getPaddingTop() + dg2Var2.getBackgroundDrawableTop());
                                    y2 = (int) (dg2Var2.getY() + dg2Var2.getPaddingTop() + dg2Var2.getBackgroundDrawableBottom());
                                    if ((dg2Var2.getCurrentPosition().l & 4) == 0) {
                                    }
                                    if ((dg2Var2.getCurrentPosition().l & 8) == 0) {
                                    }
                                    if (dg2Var2.Ya) {
                                    }
                                    i4 = kh7Var.b;
                                    if (i4 != 0) {
                                    }
                                    kh7Var.b = y;
                                    i5 = kh7Var.d;
                                    if (i5 != 0) {
                                    }
                                    kh7Var.d = y2;
                                    i6 = kh7Var.a;
                                    if (i6 != 0) {
                                    }
                                    kh7Var.a = x;
                                    i7 = kh7Var.c;
                                    if (i7 != 0) {
                                    }
                                    kh7Var.c = x2;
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
                    lh7 lh7Var3 = (lh7) arrayList6.get(i15);
                    if (lh7Var3 == null) {
                        arrayList5 = arrayList6;
                        mj7Var2 = mj7Var3;
                        qj7Var = qj7Var2;
                        i3 = i15;
                    } else {
                        kh7 kh7Var2 = lh7Var3.m;
                        float X1 = kh7Var2.m.X1(z2);
                        float f3 = kh7Var2.a + X1 + kh7Var2.e;
                        float f4 = kh7Var2.b + kh7Var2.f;
                        float f5 = kh7Var2.g + kh7Var2.c + X1;
                        float f6 = kh7Var2.d + kh7Var2.h;
                        if (f4 < (-cn.M(20.0f))) {
                            f4 = -cn.M(20.0f);
                        }
                        if (f6 > cn.M(20.0f) + mj7Var3.getMeasuredHeight()) {
                            f6 = cn.M(20.0f) + mj7Var3.getMeasuredHeight();
                        }
                        boolean z4 = (kh7Var2.m.getScaleX() == 1.0f && kh7Var2.m.getScaleY() == 1.0f) ? false : z2;
                        if (z4) {
                            canvas2.save();
                            arrayList4 = arrayList6;
                            lh7Var = lh7Var3;
                            mj7Var = mj7Var3;
                            canvas2.scale(kh7Var2.m.getScaleX(), kh7Var2.m.getScaleY(), bs1.x(f5, f3, 2.0f, f3), bs1.x(f6, f4, 2.0f, f4));
                        } else {
                            arrayList4 = arrayList6;
                            lh7Var = lh7Var3;
                            mj7Var = mj7Var3;
                        }
                        float f7 = f4;
                        float f8 = f6;
                        mj7Var2 = mj7Var;
                        arrayList5 = arrayList4;
                        qj7Var = qj7Var2;
                        lh7 lh7Var4 = lh7Var;
                        i3 = i15;
                        kh7Var2.m.L0(canvas, (int) f3, (int) f4, (int) f5, (int) f6, kh7Var2.k, kh7Var2.l, false, 0);
                        kh7Var2.m = null;
                        kh7Var2.o = lh7Var4.c;
                        if (z4) {
                            canvas.restore();
                            for (int i16 = 0; i16 < childCount2; i16++) {
                                View childAt4 = mj7Var2.getChildAt(i16);
                                if (childAt4 instanceof dg2) {
                                    dg2 dg2Var3 = (dg2) childAt4;
                                    if (dg2Var3.getCurrentMessagesGroup() == lh7Var4) {
                                        int left = dg2Var3.getLeft();
                                        int top = dg2Var3.getTop();
                                        childAt4.setPivotX(((f5 - f3) / 2.0f) + (f3 - left));
                                        childAt4.setPivotY(((f8 - f7) / 2.0f) + (f7 - top));
                                    }
                                }
                            }
                        }
                    }
                    i15 = i3 + 1;
                    canvas2 = canvas;
                    mj7Var3 = mj7Var2;
                    qj7Var2 = qj7Var;
                    arrayList6 = arrayList5;
                    z2 = true;
                }
            }
            i12++;
            canvas2 = canvas;
            mj7Var3 = mj7Var3;
            qj7Var2 = qj7Var2;
            z = false;
            z2 = true;
        }
        ArrayList arrayList7 = arrayList;
        mj7 mj7Var4 = mj7Var3;
        qj7 qj7Var3 = qj7Var2;
        float f9 = 0.0f;
        super.dispatchDraw(canvas);
        int childCount3 = getChildCount();
        lh7 lh7Var5 = null;
        int i17 = 0;
        while (i17 < childCount3) {
            View childAt5 = getChildAt(i17);
            if (childAt5 instanceof dg2) {
                dg2 dg2Var4 = (dg2) childAt5;
                lh7 currentMessagesGroup4 = dg2Var4.getCurrentMessagesGroup();
                if (currentMessagesGroup4 == null) {
                    i2 = i;
                    f = f9;
                    qj7Var3.h(dg2Var4.getBoundsLeft(), dg2Var4.getY(), dg2Var4.getBoundsRight(), dg2Var4.getY() + dg2Var4.getHeight(), canvas);
                } else if (currentMessagesGroup4 != lh7Var5) {
                    i2 = i;
                    f = f9;
                }
                lh7Var5 = currentMessagesGroup4;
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
            if (i19 != 2 || mj7Var4.Z1) {
                int i20 = 0;
                while (i20 < childCount3) {
                    View childAt6 = mj7Var4.getChildAt(i20);
                    if (childAt6 instanceof dg2) {
                        dg2 dg2Var5 = (dg2) childAt6;
                        if (childAt6.getY() <= mj7Var4.getHeight() && childAt6.getY() + childAt6.getHeight() >= f10 && (currentMessagesGroup = dg2Var5.getCurrentMessagesGroup()) != null) {
                            kh7 kh7Var3 = currentMessagesGroup.m;
                            int i21 = i19 == 0 ? 1 : 1;
                            if ((i19 != i21 || kh7Var3.i) && ((i19 != 0 || !dg2Var5.getMessageObject().Z) && (i19 != 1 || dg2Var5.getMessageObject().Z))) {
                                boolean z5 = dg2Var5.Ya;
                                if (i19 != 2 ? !z5 : z5) {
                                    arrayList3 = arrayList7;
                                    if (!arrayList3.contains(currentMessagesGroup)) {
                                        kh7Var3.a = 0;
                                        kh7Var3.b = 0;
                                        kh7Var3.c = 0;
                                        kh7Var3.d = 0;
                                        kh7Var3.l = false;
                                        kh7Var3.k = false;
                                        kh7Var3.m = dg2Var5;
                                        arrayList3.add(currentMessagesGroup);
                                    }
                                    kh7Var3.k = dg2Var5.V2();
                                    kh7Var3.l = dg2Var5.U2();
                                    int x3 = (int) (dg2Var5.getX() + dg2Var5.getBackgroundDrawableLeft());
                                    int x4 = (int) (dg2Var5.getX() + dg2Var5.getBackgroundDrawableRight());
                                    int y3 = (int) (dg2Var5.getY() + dg2Var5.getPaddingTop() + dg2Var5.getBackgroundDrawableTop());
                                    int y4 = (int) (dg2Var5.getY() + dg2Var5.getPaddingTop() + dg2Var5.getBackgroundDrawableBottom());
                                    if ((dg2Var5.getCurrentPosition().l & 4) == 0) {
                                        y3 -= cn.M(10.0f);
                                    }
                                    if ((dg2Var5.getCurrentPosition().l & 8) == 0) {
                                        y4 += cn.M(10.0f);
                                    }
                                    if (dg2Var5.Ya) {
                                        kh7Var3.m = dg2Var5;
                                    }
                                    int i22 = kh7Var3.b;
                                    if (i22 == 0 || y3 < i22) {
                                        kh7Var3.b = y3;
                                    }
                                    int i23 = kh7Var3.d;
                                    if (i23 == 0 || y4 > i23) {
                                        kh7Var3.d = y4;
                                    }
                                    int i24 = kh7Var3.a;
                                    if (i24 == 0 || x3 < i24) {
                                        kh7Var3.a = x3;
                                    }
                                    int i25 = kh7Var3.c;
                                    if (i25 == 0 || x4 > i25) {
                                        kh7Var3.c = x4;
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
                    kh7 kh7Var4 = ((lh7) arrayList2.get(i26)).m;
                    float X12 = kh7Var4.m.X1(true);
                    float f11 = kh7Var4.a + X12 + kh7Var4.e;
                    float f12 = kh7Var4.b + kh7Var4.f;
                    float f13 = kh7Var4.c + X12 + kh7Var4.g;
                    float f14 = kh7Var4.d + kh7Var4.h;
                    if (f12 < (-cn.M(20.0f))) {
                        f12 = -cn.M(20.0f);
                    }
                    if (f14 > cn.M(20.0f) + mj7Var4.getMeasuredHeight()) {
                        f14 = cn.M(20.0f) + mj7Var4.getMeasuredHeight();
                    }
                    float f15 = f14;
                    qj7 qj7Var4 = qj7Var3;
                    qj7Var4.h(f11, f12, f13, f15, canvas);
                    qj7Var3 = qj7Var4;
                    kh7Var4.m = null;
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
        z63 z63Var = this.l3;
        z63Var.l(canvas, rectF2, 1, e);
        rectF2.set(f10, (getHeight() + getScrollY()) - cn.M(14.0f), getWidth(), getHeight() + getScrollY());
        z63Var.l(canvas, rectF2, i18, e2);
        canvas.restore();
        canvas.restore();
        canvas.restore();
    }

    @Override // un9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        dg2 dg2Var;
        qj7 qj7Var = this.m3;
        if (qj7Var.w && ((view == (dg2Var = qj7Var.T) && dg2Var != null && dg2Var.getCurrentPosition() == null) || view == qj7Var.a0)) {
            return false;
        }
        if (!(view instanceof dg2)) {
            return true;
        }
        dg2 dg2Var2 = (dg2) view;
        dg2Var2.setInvalidatesParent(true);
        dg2Var2.T0(canvas);
        canvas.save();
        canvas.translate(dg2Var2.getX(), dg2Var2.getY());
        canvas.scale(dg2Var2.getScaleX(), dg2Var2.getScaleY(), dg2Var2.getPivotX(), dg2Var2.getPivotY());
        if (dg2Var2.M0() && dg2Var2.getCurrentPosition() == null) {
            canvas.save();
            canvas.translate(0.0f, dg2Var2.getPaddingTop());
            dg2Var2.N0(canvas, true, false);
            canvas.restore();
        }
        canvas.restore();
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.save();
        canvas.translate(dg2Var2.getX(), dg2Var2.getY() + dg2Var2.getPaddingTop());
        canvas.scale(dg2Var2.getScaleX(), dg2Var2.getScaleY(), dg2Var2.getPivotX(), dg2Var2.getPivotY());
        if (dg2Var2.getCurrentPosition() != null && (((dg2Var2.getCurrentPosition().l & dg2Var2.z()) != 0 && (dg2Var2.getCurrentPosition().l & 1) != 0) || (dg2Var2.getCurrentMessagesGroup() != null && dg2Var2.getCurrentMessagesGroup().i))) {
            dg2Var2.R0(dg2Var2.getAlpha(), canvas, false);
        }
        if (dg2Var2.getCurrentPosition() != null && (((dg2Var2.getCurrentPosition().l & 8) != 0 && (dg2Var2.getCurrentPosition().l & 1) != 0) || (dg2Var2.getCurrentMessagesGroup() != null && dg2Var2.getCurrentMessagesGroup().i))) {
            dg2Var2.r1(canvas, dg2Var2.getAlpha(), null);
            dg2Var2.W0(canvas, dg2Var2.getAlpha());
        }
        if (dg2Var2.getCurrentPosition() != null) {
            dg2Var2.i1(canvas, dg2Var2.getAlpha());
        }
        if (dg2Var2.getCurrentPosition() == null || dg2Var2.getCurrentPosition().h) {
            dg2Var2.B1(dg2Var2.getAlpha(), canvas, true);
        }
        dg2Var2.j1(canvas);
        dg2Var2.getTransitionParams().d();
        canvas.restore();
        dg2Var2.setInvalidatesParent(false);
        return drawChild;
    }

    @Override // un9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getTop() != 0 && (childAt instanceof pj7)) {
                pj7 pj7Var = (pj7) childAt;
                pj7Var.Ke = childAt.getTop();
                pj7Var.Le = childAt.getBottom();
                pj7Var.Me = pj7Var.getMessageObject().i1();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // un9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        qj7 qj7Var = this.m3;
        int M = cn.M(qj7Var.Q.isEmpty() ? -6.0f : 48.0f);
        ViewGroup viewGroup = qj7Var.c0;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, ((cn.q.y - (M + (viewGroup == null ? 0 : viewGroup.getMeasuredHeight()))) - cn.M(8.0f)) - qj7Var.d.b), TLObject.FLAG_31));
        int max = Math.max(cn.M(12.0f) + (qj7Var.s0 ? qj7Var.b0 : qj7Var.Z.l()), -((cn.M(7.0f) + qj7Var.u0[0]) - getMeasuredWidth()));
        float max2 = Math.max(1, getMeasuredWidth() - max) / Math.max(1, ((getMeasuredWidth() - max) - cn.M(8.0f)) + Math.max(0, qj7Var.R - ((getMeasuredWidth() - max) - cn.M((qj7Var.S.i() ? 0 : 40) + 8))));
        setPivotX(getMeasuredWidth());
        setPivotY(getMeasuredHeight());
        setScaleX(max2);
        setScaleY(max2);
    }
}
