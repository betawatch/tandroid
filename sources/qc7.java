// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class qc7 extends kf9 {
    public final ArrayList i3;
    public final sn j3;
    public final sn k3;
    public final bl2 l3;
    public final /* synthetic */ vc7 m3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qc7(vc7 vc7Var, Context context, wie wieVar) {
        super(context, wieVar);
        this.m3 = vc7Var;
        this.i3 = new ArrayList(10);
        h63 h63Var = h63.h;
        this.j3 = new sn(this, 0L, 360L, h63Var);
        this.k3 = new sn(this, 0L, 360L, h63Var);
        this.l3 = new bl2((byte) 17);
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
    @Override // kf9, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList;
        int i;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ra7 currentMessagesGroup;
        int i2;
        float f;
        ArrayList arrayList4;
        ra7 ra7Var;
        qc7 qc7Var;
        qc7 qc7Var2;
        ArrayList arrayList5;
        vc7 vc7Var;
        int i3;
        ra7 currentMessagesGroup2;
        int x;
        int x2;
        int y;
        int y2;
        int i4;
        int i5;
        int i6;
        int i7;
        ra7 currentMessagesGroup3;
        vc7 vc7Var2 = this.m3;
        pc7 pc7Var = vc7Var2.J;
        int measuredHeight = pc7Var.getMeasuredHeight();
        qc7 qc7Var3 = vc7Var2.N;
        int childCount = qc7Var3.getChildCount();
        boolean z = false;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = qc7Var3.getChildAt(i8);
            if (childAt instanceof od2) {
                od2 od2Var = (od2) childAt;
                RectF rectF = wff.h;
                wff.c(od2Var, pc7Var, rectF);
                float f2 = rectF.top;
                int i9 = (int) f2;
                childAt.getMeasuredHeight();
                int i10 = i9 >= 0 ? 0 : -i9;
                int measuredHeight2 = childAt.getMeasuredHeight();
                if (measuredHeight2 > measuredHeight) {
                    measuredHeight2 = i10 + measuredHeight;
                }
                od2Var.U3(i10, measuredHeight2 - i10, measuredHeight, f2, f2, pc7Var.getMeasuredWidth(), pc7Var.getMeasuredHeight(), 0, 0, 0);
            }
        }
        boolean z2 = true;
        canvas.saveLayerAlpha(0.0f, getScrollY() + 1, getWidth(), (getHeight() + getScrollY()) - 1, yv7.d4, 31);
        Canvas canvas2 = canvas;
        canvas2.save();
        int childCount2 = getChildCount();
        ra7 ra7Var2 = null;
        for (int i11 = 0; i11 < childCount2; i11++) {
            View childAt2 = getChildAt(i11);
            if ((childAt2 instanceof od2) && ((currentMessagesGroup3 = ((od2) childAt2).getCurrentMessagesGroup()) == null || currentMessagesGroup3 != ra7Var2)) {
                ra7Var2 = currentMessagesGroup3;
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
            if (i12 != 2 || qc7Var3.Z1) {
                int i14 = z ? 1 : 0;
                ?? r9 = z;
                while (i14 < childCount2) {
                    View childAt3 = qc7Var3.getChildAt(i14);
                    if (childAt3 instanceof od2) {
                        od2 od2Var2 = (od2) childAt3;
                        if (childAt3.getY() <= qc7Var3.getHeight() && childAt3.getY() + childAt3.getHeight() >= 0.0f && (currentMessagesGroup2 = od2Var2.getCurrentMessagesGroup()) != null) {
                            qa7 qa7Var = currentMessagesGroup2.m;
                            if ((i12 != 0 || currentMessagesGroup2.d.size() != z2) && ((i12 != z2 || qa7Var.i) && ((i12 != 0 || !od2Var2.getMessageObject().Z) && (i12 != z2 || od2Var2.getMessageObject().Z)))) {
                                boolean z3 = od2Var2.Ya;
                                if (i12 == i13) {
                                    if (!z3) {
                                    }
                                    if (!arrayList.contains(currentMessagesGroup2)) {
                                        qa7Var.a = r9;
                                        qa7Var.b = r9;
                                        qa7Var.c = r9;
                                        qa7Var.d = r9;
                                        qa7Var.l = r9;
                                        qa7Var.k = r9;
                                        qa7Var.m = od2Var2;
                                        arrayList.add(currentMessagesGroup2);
                                    }
                                    qa7Var.k = od2Var2.W2();
                                    qa7Var.l = od2Var2.V2();
                                    x = (int) (od2Var2.getX() + od2Var2.getBackgroundDrawableLeft());
                                    x2 = (int) (od2Var2.getX() + od2Var2.getBackgroundDrawableRight());
                                    y = (int) (od2Var2.getY() + od2Var2.getPaddingTop() + od2Var2.getBackgroundDrawableTop());
                                    y2 = (int) (od2Var2.getY() + od2Var2.getPaddingTop() + od2Var2.getBackgroundDrawableBottom());
                                    if ((od2Var2.getCurrentPosition().l & 4) == 0) {
                                        y -= nm.M(10.0f);
                                    }
                                    if ((od2Var2.getCurrentPosition().l & 8) == 0) {
                                        y2 += nm.M(10.0f);
                                    }
                                    if (od2Var2.Ya) {
                                        qa7Var.m = od2Var2;
                                    }
                                    i4 = qa7Var.b;
                                    if (i4 != 0 || y < i4) {
                                        qa7Var.b = y;
                                    }
                                    i5 = qa7Var.d;
                                    if (i5 != 0 || y2 > i5) {
                                        qa7Var.d = y2;
                                    }
                                    i6 = qa7Var.a;
                                    if (i6 != 0 || x < i6) {
                                        qa7Var.a = x;
                                    }
                                    i7 = qa7Var.c;
                                    if (i7 != 0 || x2 > i7) {
                                        qa7Var.c = x2;
                                    }
                                } else {
                                    if (z3) {
                                    }
                                    if (!arrayList.contains(currentMessagesGroup2)) {
                                    }
                                    qa7Var.k = od2Var2.W2();
                                    qa7Var.l = od2Var2.V2();
                                    x = (int) (od2Var2.getX() + od2Var2.getBackgroundDrawableLeft());
                                    x2 = (int) (od2Var2.getX() + od2Var2.getBackgroundDrawableRight());
                                    y = (int) (od2Var2.getY() + od2Var2.getPaddingTop() + od2Var2.getBackgroundDrawableTop());
                                    y2 = (int) (od2Var2.getY() + od2Var2.getPaddingTop() + od2Var2.getBackgroundDrawableBottom());
                                    if ((od2Var2.getCurrentPosition().l & 4) == 0) {
                                    }
                                    if ((od2Var2.getCurrentPosition().l & 8) == 0) {
                                    }
                                    if (od2Var2.Ya) {
                                    }
                                    i4 = qa7Var.b;
                                    if (i4 != 0) {
                                    }
                                    qa7Var.b = y;
                                    i5 = qa7Var.d;
                                    if (i5 != 0) {
                                    }
                                    qa7Var.d = y2;
                                    i6 = qa7Var.a;
                                    if (i6 != 0) {
                                    }
                                    qa7Var.a = x;
                                    i7 = qa7Var.c;
                                    if (i7 != 0) {
                                    }
                                    qa7Var.c = x2;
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
                    ra7 ra7Var3 = (ra7) arrayList6.get(i15);
                    if (ra7Var3 == null) {
                        arrayList5 = arrayList6;
                        qc7Var2 = qc7Var3;
                        vc7Var = vc7Var2;
                        i3 = i15;
                    } else {
                        qa7 qa7Var2 = ra7Var3.m;
                        float Y1 = qa7Var2.m.Y1(z2);
                        float f3 = qa7Var2.a + Y1 + qa7Var2.e;
                        float f4 = qa7Var2.b + qa7Var2.f;
                        float f5 = qa7Var2.g + qa7Var2.c + Y1;
                        float f6 = qa7Var2.d + qa7Var2.h;
                        if (f4 < (-nm.M(20.0f))) {
                            f4 = -nm.M(20.0f);
                        }
                        if (f6 > nm.M(20.0f) + qc7Var3.getMeasuredHeight()) {
                            f6 = nm.M(20.0f) + qc7Var3.getMeasuredHeight();
                        }
                        boolean z4 = (qa7Var2.m.getScaleX() == 1.0f && qa7Var2.m.getScaleY() == 1.0f) ? false : z2;
                        if (z4) {
                            canvas2.save();
                            arrayList4 = arrayList6;
                            ra7Var = ra7Var3;
                            qc7Var = qc7Var3;
                            canvas2.scale(qa7Var2.m.getScaleX(), qa7Var2.m.getScaleY(), mq1.x(f5, f3, 2.0f, f3), mq1.x(f6, f4, 2.0f, f4));
                        } else {
                            arrayList4 = arrayList6;
                            ra7Var = ra7Var3;
                            qc7Var = qc7Var3;
                        }
                        float f7 = f4;
                        float f8 = f6;
                        qc7Var2 = qc7Var;
                        arrayList5 = arrayList4;
                        vc7Var = vc7Var2;
                        ra7 ra7Var4 = ra7Var;
                        i3 = i15;
                        qa7Var2.m.L0(canvas, (int) f3, (int) f4, (int) f5, (int) f6, qa7Var2.k, qa7Var2.l, false, 0);
                        qa7Var2.m = null;
                        qa7Var2.o = ra7Var4.c;
                        if (z4) {
                            canvas.restore();
                            for (int i16 = 0; i16 < childCount2; i16++) {
                                View childAt4 = qc7Var2.getChildAt(i16);
                                if (childAt4 instanceof od2) {
                                    od2 od2Var3 = (od2) childAt4;
                                    if (od2Var3.getCurrentMessagesGroup() == ra7Var4) {
                                        int left = od2Var3.getLeft();
                                        int top = od2Var3.getTop();
                                        childAt4.setPivotX(((f5 - f3) / 2.0f) + (f3 - left));
                                        childAt4.setPivotY(((f8 - f7) / 2.0f) + (f7 - top));
                                    }
                                }
                            }
                        }
                    }
                    i15 = i3 + 1;
                    canvas2 = canvas;
                    qc7Var3 = qc7Var2;
                    vc7Var2 = vc7Var;
                    arrayList6 = arrayList5;
                    z2 = true;
                }
            }
            i12++;
            canvas2 = canvas;
            qc7Var3 = qc7Var3;
            vc7Var2 = vc7Var2;
            z = false;
            z2 = true;
        }
        ArrayList arrayList7 = arrayList;
        qc7 qc7Var4 = qc7Var3;
        vc7 vc7Var3 = vc7Var2;
        float f9 = 0.0f;
        super.dispatchDraw(canvas);
        int childCount3 = getChildCount();
        ra7 ra7Var5 = null;
        int i17 = 0;
        while (i17 < childCount3) {
            View childAt5 = getChildAt(i17);
            if (childAt5 instanceof od2) {
                od2 od2Var4 = (od2) childAt5;
                ra7 currentMessagesGroup4 = od2Var4.getCurrentMessagesGroup();
                if (currentMessagesGroup4 == null) {
                    i2 = i;
                    f = f9;
                    vc7Var3.h(od2Var4.getBoundsLeft(), od2Var4.getY(), od2Var4.getBoundsRight(), od2Var4.getY() + od2Var4.getHeight(), canvas);
                } else if (currentMessagesGroup4 != ra7Var5) {
                    i2 = i;
                    f = f9;
                }
                ra7Var5 = currentMessagesGroup4;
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
            if (i19 != 2 || qc7Var4.Z1) {
                int i20 = 0;
                while (i20 < childCount3) {
                    View childAt6 = qc7Var4.getChildAt(i20);
                    if (childAt6 instanceof od2) {
                        od2 od2Var5 = (od2) childAt6;
                        if (childAt6.getY() <= qc7Var4.getHeight() && childAt6.getY() + childAt6.getHeight() >= f10 && (currentMessagesGroup = od2Var5.getCurrentMessagesGroup()) != null) {
                            qa7 qa7Var3 = currentMessagesGroup.m;
                            int i21 = i19 == 0 ? 1 : 1;
                            if ((i19 != i21 || qa7Var3.i) && ((i19 != 0 || !od2Var5.getMessageObject().Z) && (i19 != 1 || od2Var5.getMessageObject().Z))) {
                                boolean z5 = od2Var5.Ya;
                                if (i19 != 2 ? !z5 : z5) {
                                    arrayList3 = arrayList7;
                                    if (!arrayList3.contains(currentMessagesGroup)) {
                                        qa7Var3.a = 0;
                                        qa7Var3.b = 0;
                                        qa7Var3.c = 0;
                                        qa7Var3.d = 0;
                                        qa7Var3.l = false;
                                        qa7Var3.k = false;
                                        qa7Var3.m = od2Var5;
                                        arrayList3.add(currentMessagesGroup);
                                    }
                                    qa7Var3.k = od2Var5.W2();
                                    qa7Var3.l = od2Var5.V2();
                                    int x3 = (int) (od2Var5.getX() + od2Var5.getBackgroundDrawableLeft());
                                    int x4 = (int) (od2Var5.getX() + od2Var5.getBackgroundDrawableRight());
                                    int y3 = (int) (od2Var5.getY() + od2Var5.getPaddingTop() + od2Var5.getBackgroundDrawableTop());
                                    int y4 = (int) (od2Var5.getY() + od2Var5.getPaddingTop() + od2Var5.getBackgroundDrawableBottom());
                                    if ((od2Var5.getCurrentPosition().l & 4) == 0) {
                                        y3 -= nm.M(10.0f);
                                    }
                                    if ((od2Var5.getCurrentPosition().l & 8) == 0) {
                                        y4 += nm.M(10.0f);
                                    }
                                    if (od2Var5.Ya) {
                                        qa7Var3.m = od2Var5;
                                    }
                                    int i22 = qa7Var3.b;
                                    if (i22 == 0 || y3 < i22) {
                                        qa7Var3.b = y3;
                                    }
                                    int i23 = qa7Var3.d;
                                    if (i23 == 0 || y4 > i23) {
                                        qa7Var3.d = y4;
                                    }
                                    int i24 = qa7Var3.a;
                                    if (i24 == 0 || x3 < i24) {
                                        qa7Var3.a = x3;
                                    }
                                    int i25 = qa7Var3.c;
                                    if (i25 == 0 || x4 > i25) {
                                        qa7Var3.c = x4;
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
                    qa7 qa7Var4 = ((ra7) arrayList2.get(i26)).m;
                    float Y12 = qa7Var4.m.Y1(true);
                    float f11 = qa7Var4.a + Y12 + qa7Var4.e;
                    float f12 = qa7Var4.b + qa7Var4.f;
                    float f13 = qa7Var4.c + Y12 + qa7Var4.g;
                    float f14 = qa7Var4.d + qa7Var4.h;
                    if (f12 < (-nm.M(20.0f))) {
                        f12 = -nm.M(20.0f);
                    }
                    if (f14 > nm.M(20.0f) + qc7Var4.getMeasuredHeight()) {
                        f14 = nm.M(20.0f) + qc7Var4.getMeasuredHeight();
                    }
                    float f15 = f14;
                    vc7 vc7Var4 = vc7Var3;
                    vc7Var4.h(f11, f12, f13, f15, canvas);
                    vc7Var3 = vc7Var4;
                    qa7Var4.m = null;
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
        RectF rectF2 = nm.P;
        rectF2.set(f10, getScrollY(), getWidth(), nm.M(14.0f) + getScrollY());
        bl2 bl2Var = this.l3;
        bl2Var.l(canvas, rectF2, 1, e);
        rectF2.set(f10, (getHeight() + getScrollY()) - nm.M(14.0f), getWidth(), getHeight() + getScrollY());
        bl2Var.l(canvas, rectF2, i18, e2);
        canvas.restore();
        canvas.restore();
        canvas.restore();
    }

    @Override // kf9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        od2 od2Var;
        vc7 vc7Var = this.m3;
        if (vc7Var.w && ((view == (od2Var = vc7Var.T) && od2Var != null && od2Var.getCurrentPosition() == null) || view == vc7Var.a0)) {
            return false;
        }
        if (!(view instanceof od2)) {
            return true;
        }
        od2 od2Var2 = (od2) view;
        od2Var2.setInvalidatesParent(true);
        od2Var2.T0(canvas);
        canvas.save();
        canvas.translate(od2Var2.getX(), od2Var2.getY());
        canvas.scale(od2Var2.getScaleX(), od2Var2.getScaleY(), od2Var2.getPivotX(), od2Var2.getPivotY());
        if (od2Var2.M0() && od2Var2.getCurrentPosition() == null) {
            canvas.save();
            canvas.translate(0.0f, od2Var2.getPaddingTop());
            od2Var2.N0(canvas, true, false);
            canvas.restore();
        }
        canvas.restore();
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.save();
        canvas.translate(od2Var2.getX(), od2Var2.getY() + od2Var2.getPaddingTop());
        canvas.scale(od2Var2.getScaleX(), od2Var2.getScaleY(), od2Var2.getPivotX(), od2Var2.getPivotY());
        if (od2Var2.getCurrentPosition() != null && (((od2Var2.getCurrentPosition().l & od2Var2.z()) != 0 && (od2Var2.getCurrentPosition().l & 1) != 0) || (od2Var2.getCurrentMessagesGroup() != null && od2Var2.getCurrentMessagesGroup().i))) {
            od2Var2.R0(od2Var2.getAlpha(), canvas, false);
        }
        if (od2Var2.getCurrentPosition() != null && (((od2Var2.getCurrentPosition().l & 8) != 0 && (od2Var2.getCurrentPosition().l & 1) != 0) || (od2Var2.getCurrentMessagesGroup() != null && od2Var2.getCurrentMessagesGroup().i))) {
            od2Var2.s1(canvas, od2Var2.getAlpha(), null);
            od2Var2.W0(canvas, od2Var2.getAlpha());
        }
        if (od2Var2.getCurrentPosition() != null) {
            od2Var2.j1(canvas, od2Var2.getAlpha());
        }
        if (od2Var2.getCurrentPosition() == null || od2Var2.getCurrentPosition().h) {
            od2Var2.C1(od2Var2.getAlpha(), canvas, true);
        }
        od2Var2.k1(canvas);
        od2Var2.getTransitionParams().d();
        canvas.restore();
        od2Var2.setInvalidatesParent(false);
        return drawChild;
    }

    @Override // kf9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getTop() != 0 && (childAt instanceof uc7)) {
                uc7 uc7Var = (uc7) childAt;
                uc7Var.Ke = childAt.getTop();
                uc7Var.Le = childAt.getBottom();
                uc7Var.Me = uc7Var.getMessageObject().j1();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // kf9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        vc7 vc7Var = this.m3;
        int M = nm.M(vc7Var.Q.isEmpty() ? -6.0f : 48.0f);
        ViewGroup viewGroup = vc7Var.c0;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, ((nm.q.y - (M + (viewGroup == null ? 0 : viewGroup.getMeasuredHeight()))) - nm.M(8.0f)) - vc7Var.d.b), TLObject.FLAG_31));
        int max = Math.max(nm.M(12.0f) + (vc7Var.s0 ? vc7Var.b0 : vc7Var.Z.l()), -((nm.M(7.0f) + vc7Var.u0[0]) - getMeasuredWidth()));
        float max2 = Math.max(1, getMeasuredWidth() - max) / Math.max(1, ((getMeasuredWidth() - max) - nm.M(8.0f)) + Math.max(0, vc7Var.R - ((getMeasuredWidth() - max) - nm.M((vc7Var.S.i() ? 0 : 40) + 8))));
        setPivotX(getMeasuredWidth());
        setPivotY(getMeasuredHeight());
        setScaleX(max2);
        setScaleY(max2);
    }
}
