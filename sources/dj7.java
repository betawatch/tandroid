// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class dj7 extends pn9 {
    public final ArrayList i3;
    public final go j3;
    public final go k3;
    public final s63 l3;
    public final /* synthetic */ hj7 m3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dj7(hj7 hj7Var, Context context, bqd bqdVar) {
        super(context, bqdVar);
        this.m3 = hj7Var;
        this.i3 = new ArrayList(10);
        c93 c93Var = c93.h;
        this.j3 = new go(this, 0L, 360L, c93Var);
        this.k3 = new go(this, 0L, 360L, c93Var);
        this.l3 = new s63((byte) 13);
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
    @Override // pn9, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList;
        int i;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ch7 currentMessagesGroup;
        int i2;
        float f;
        ArrayList arrayList4;
        ch7 ch7Var;
        dj7 dj7Var;
        dj7 dj7Var2;
        ArrayList arrayList5;
        hj7 hj7Var;
        int i3;
        ch7 currentMessagesGroup2;
        int x;
        int x2;
        int y;
        int y2;
        int i4;
        int i5;
        int i6;
        int i7;
        ch7 currentMessagesGroup3;
        hj7 hj7Var2 = this.m3;
        cj7 cj7Var = hj7Var2.J;
        int measuredHeight = cj7Var.getMeasuredHeight();
        dj7 dj7Var3 = hj7Var2.N;
        int childCount = dj7Var3.getChildCount();
        boolean z = false;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = dj7Var3.getChildAt(i8);
            if (childAt instanceof vf2) {
                vf2 vf2Var = (vf2) childAt;
                RectF rectF = tne.h;
                tne.c(vf2Var, cj7Var, rectF);
                float f2 = rectF.top;
                int i9 = (int) f2;
                childAt.getMeasuredHeight();
                int i10 = i9 >= 0 ? 0 : -i9;
                int measuredHeight2 = childAt.getMeasuredHeight();
                if (measuredHeight2 > measuredHeight) {
                    measuredHeight2 = i10 + measuredHeight;
                }
                vf2Var.U3(i10, measuredHeight2 - i10, measuredHeight, f2, f2, cj7Var.getMeasuredWidth(), cj7Var.getMeasuredHeight(), 0, 0, 0);
            }
        }
        boolean z2 = true;
        canvas.saveLayerAlpha(0.0f, getScrollY() + 1, getWidth(), (getHeight() + getScrollY()) - 1, q28.d4, 31);
        Canvas canvas2 = canvas;
        canvas2.save();
        int childCount2 = getChildCount();
        ch7 ch7Var2 = null;
        for (int i11 = 0; i11 < childCount2; i11++) {
            View childAt2 = getChildAt(i11);
            if ((childAt2 instanceof vf2) && ((currentMessagesGroup3 = ((vf2) childAt2).getCurrentMessagesGroup()) == null || currentMessagesGroup3 != ch7Var2)) {
                ch7Var2 = currentMessagesGroup3;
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
            if (i12 != 2 || dj7Var3.Z1) {
                int i14 = z ? 1 : 0;
                ?? r9 = z;
                while (i14 < childCount2) {
                    View childAt3 = dj7Var3.getChildAt(i14);
                    if (childAt3 instanceof vf2) {
                        vf2 vf2Var2 = (vf2) childAt3;
                        if (childAt3.getY() <= dj7Var3.getHeight() && childAt3.getY() + childAt3.getHeight() >= 0.0f && (currentMessagesGroup2 = vf2Var2.getCurrentMessagesGroup()) != null) {
                            bh7 bh7Var = currentMessagesGroup2.m;
                            if ((i12 != 0 || currentMessagesGroup2.d.size() != z2) && ((i12 != z2 || bh7Var.i) && ((i12 != 0 || !vf2Var2.getMessageObject().Z) && (i12 != z2 || vf2Var2.getMessageObject().Z)))) {
                                boolean z3 = vf2Var2.Ya;
                                if (i12 == i13) {
                                    if (!z3) {
                                    }
                                    if (!arrayList.contains(currentMessagesGroup2)) {
                                        bh7Var.a = r9;
                                        bh7Var.b = r9;
                                        bh7Var.c = r9;
                                        bh7Var.d = r9;
                                        bh7Var.l = r9;
                                        bh7Var.k = r9;
                                        bh7Var.m = vf2Var2;
                                        arrayList.add(currentMessagesGroup2);
                                    }
                                    bh7Var.k = vf2Var2.W2();
                                    bh7Var.l = vf2Var2.V2();
                                    x = (int) (vf2Var2.getX() + vf2Var2.getBackgroundDrawableLeft());
                                    x2 = (int) (vf2Var2.getX() + vf2Var2.getBackgroundDrawableRight());
                                    y = (int) (vf2Var2.getY() + vf2Var2.getPaddingTop() + vf2Var2.getBackgroundDrawableTop());
                                    y2 = (int) (vf2Var2.getY() + vf2Var2.getPaddingTop() + vf2Var2.getBackgroundDrawableBottom());
                                    if ((vf2Var2.getCurrentPosition().l & 4) == 0) {
                                        y -= an.M(10.0f);
                                    }
                                    if ((vf2Var2.getCurrentPosition().l & 8) == 0) {
                                        y2 += an.M(10.0f);
                                    }
                                    if (vf2Var2.Ya) {
                                        bh7Var.m = vf2Var2;
                                    }
                                    i4 = bh7Var.b;
                                    if (i4 != 0 || y < i4) {
                                        bh7Var.b = y;
                                    }
                                    i5 = bh7Var.d;
                                    if (i5 != 0 || y2 > i5) {
                                        bh7Var.d = y2;
                                    }
                                    i6 = bh7Var.a;
                                    if (i6 != 0 || x < i6) {
                                        bh7Var.a = x;
                                    }
                                    i7 = bh7Var.c;
                                    if (i7 != 0 || x2 > i7) {
                                        bh7Var.c = x2;
                                    }
                                } else {
                                    if (z3) {
                                    }
                                    if (!arrayList.contains(currentMessagesGroup2)) {
                                    }
                                    bh7Var.k = vf2Var2.W2();
                                    bh7Var.l = vf2Var2.V2();
                                    x = (int) (vf2Var2.getX() + vf2Var2.getBackgroundDrawableLeft());
                                    x2 = (int) (vf2Var2.getX() + vf2Var2.getBackgroundDrawableRight());
                                    y = (int) (vf2Var2.getY() + vf2Var2.getPaddingTop() + vf2Var2.getBackgroundDrawableTop());
                                    y2 = (int) (vf2Var2.getY() + vf2Var2.getPaddingTop() + vf2Var2.getBackgroundDrawableBottom());
                                    if ((vf2Var2.getCurrentPosition().l & 4) == 0) {
                                    }
                                    if ((vf2Var2.getCurrentPosition().l & 8) == 0) {
                                    }
                                    if (vf2Var2.Ya) {
                                    }
                                    i4 = bh7Var.b;
                                    if (i4 != 0) {
                                    }
                                    bh7Var.b = y;
                                    i5 = bh7Var.d;
                                    if (i5 != 0) {
                                    }
                                    bh7Var.d = y2;
                                    i6 = bh7Var.a;
                                    if (i6 != 0) {
                                    }
                                    bh7Var.a = x;
                                    i7 = bh7Var.c;
                                    if (i7 != 0) {
                                    }
                                    bh7Var.c = x2;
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
                    ch7 ch7Var3 = (ch7) arrayList6.get(i15);
                    if (ch7Var3 == null) {
                        arrayList5 = arrayList6;
                        dj7Var2 = dj7Var3;
                        hj7Var = hj7Var2;
                        i3 = i15;
                    } else {
                        bh7 bh7Var2 = ch7Var3.m;
                        float Y1 = bh7Var2.m.Y1(z2);
                        float f3 = bh7Var2.a + Y1 + bh7Var2.e;
                        float f4 = bh7Var2.b + bh7Var2.f;
                        float f5 = bh7Var2.g + bh7Var2.c + Y1;
                        float f6 = bh7Var2.d + bh7Var2.h;
                        if (f4 < (-an.M(20.0f))) {
                            f4 = -an.M(20.0f);
                        }
                        if (f6 > an.M(20.0f) + dj7Var3.getMeasuredHeight()) {
                            f6 = an.M(20.0f) + dj7Var3.getMeasuredHeight();
                        }
                        boolean z4 = (bh7Var2.m.getScaleX() == 1.0f && bh7Var2.m.getScaleY() == 1.0f) ? false : z2;
                        if (z4) {
                            canvas2.save();
                            arrayList4 = arrayList6;
                            ch7Var = ch7Var3;
                            dj7Var = dj7Var3;
                            canvas2.scale(bh7Var2.m.getScaleX(), bh7Var2.m.getScaleY(), wr1.x(f5, f3, 2.0f, f3), wr1.x(f6, f4, 2.0f, f4));
                        } else {
                            arrayList4 = arrayList6;
                            ch7Var = ch7Var3;
                            dj7Var = dj7Var3;
                        }
                        float f7 = f4;
                        float f8 = f6;
                        dj7Var2 = dj7Var;
                        arrayList5 = arrayList4;
                        hj7Var = hj7Var2;
                        ch7 ch7Var4 = ch7Var;
                        i3 = i15;
                        bh7Var2.m.L0(canvas, (int) f3, (int) f4, (int) f5, (int) f6, bh7Var2.k, bh7Var2.l, false, 0);
                        bh7Var2.m = null;
                        bh7Var2.o = ch7Var4.c;
                        if (z4) {
                            canvas.restore();
                            for (int i16 = 0; i16 < childCount2; i16++) {
                                View childAt4 = dj7Var2.getChildAt(i16);
                                if (childAt4 instanceof vf2) {
                                    vf2 vf2Var3 = (vf2) childAt4;
                                    if (vf2Var3.getCurrentMessagesGroup() == ch7Var4) {
                                        int left = vf2Var3.getLeft();
                                        int top = vf2Var3.getTop();
                                        childAt4.setPivotX(((f5 - f3) / 2.0f) + (f3 - left));
                                        childAt4.setPivotY(((f8 - f7) / 2.0f) + (f7 - top));
                                    }
                                }
                            }
                        }
                    }
                    i15 = i3 + 1;
                    canvas2 = canvas;
                    dj7Var3 = dj7Var2;
                    hj7Var2 = hj7Var;
                    arrayList6 = arrayList5;
                    z2 = true;
                }
            }
            i12++;
            canvas2 = canvas;
            dj7Var3 = dj7Var3;
            hj7Var2 = hj7Var2;
            z = false;
            z2 = true;
        }
        ArrayList arrayList7 = arrayList;
        dj7 dj7Var4 = dj7Var3;
        hj7 hj7Var3 = hj7Var2;
        float f9 = 0.0f;
        super.dispatchDraw(canvas);
        int childCount3 = getChildCount();
        ch7 ch7Var5 = null;
        int i17 = 0;
        while (i17 < childCount3) {
            View childAt5 = getChildAt(i17);
            if (childAt5 instanceof vf2) {
                vf2 vf2Var4 = (vf2) childAt5;
                ch7 currentMessagesGroup4 = vf2Var4.getCurrentMessagesGroup();
                if (currentMessagesGroup4 == null) {
                    i2 = i;
                    f = f9;
                    hj7Var3.h(vf2Var4.getBoundsLeft(), vf2Var4.getY(), vf2Var4.getBoundsRight(), vf2Var4.getY() + vf2Var4.getHeight(), canvas);
                } else if (currentMessagesGroup4 != ch7Var5) {
                    i2 = i;
                    f = f9;
                }
                ch7Var5 = currentMessagesGroup4;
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
            if (i19 != 2 || dj7Var4.Z1) {
                int i20 = 0;
                while (i20 < childCount3) {
                    View childAt6 = dj7Var4.getChildAt(i20);
                    if (childAt6 instanceof vf2) {
                        vf2 vf2Var5 = (vf2) childAt6;
                        if (childAt6.getY() <= dj7Var4.getHeight() && childAt6.getY() + childAt6.getHeight() >= f10 && (currentMessagesGroup = vf2Var5.getCurrentMessagesGroup()) != null) {
                            bh7 bh7Var3 = currentMessagesGroup.m;
                            int i21 = i19 == 0 ? 1 : 1;
                            if ((i19 != i21 || bh7Var3.i) && ((i19 != 0 || !vf2Var5.getMessageObject().Z) && (i19 != 1 || vf2Var5.getMessageObject().Z))) {
                                boolean z5 = vf2Var5.Ya;
                                if (i19 != 2 ? !z5 : z5) {
                                    arrayList3 = arrayList7;
                                    if (!arrayList3.contains(currentMessagesGroup)) {
                                        bh7Var3.a = 0;
                                        bh7Var3.b = 0;
                                        bh7Var3.c = 0;
                                        bh7Var3.d = 0;
                                        bh7Var3.l = false;
                                        bh7Var3.k = false;
                                        bh7Var3.m = vf2Var5;
                                        arrayList3.add(currentMessagesGroup);
                                    }
                                    bh7Var3.k = vf2Var5.W2();
                                    bh7Var3.l = vf2Var5.V2();
                                    int x3 = (int) (vf2Var5.getX() + vf2Var5.getBackgroundDrawableLeft());
                                    int x4 = (int) (vf2Var5.getX() + vf2Var5.getBackgroundDrawableRight());
                                    int y3 = (int) (vf2Var5.getY() + vf2Var5.getPaddingTop() + vf2Var5.getBackgroundDrawableTop());
                                    int y4 = (int) (vf2Var5.getY() + vf2Var5.getPaddingTop() + vf2Var5.getBackgroundDrawableBottom());
                                    if ((vf2Var5.getCurrentPosition().l & 4) == 0) {
                                        y3 -= an.M(10.0f);
                                    }
                                    if ((vf2Var5.getCurrentPosition().l & 8) == 0) {
                                        y4 += an.M(10.0f);
                                    }
                                    if (vf2Var5.Ya) {
                                        bh7Var3.m = vf2Var5;
                                    }
                                    int i22 = bh7Var3.b;
                                    if (i22 == 0 || y3 < i22) {
                                        bh7Var3.b = y3;
                                    }
                                    int i23 = bh7Var3.d;
                                    if (i23 == 0 || y4 > i23) {
                                        bh7Var3.d = y4;
                                    }
                                    int i24 = bh7Var3.a;
                                    if (i24 == 0 || x3 < i24) {
                                        bh7Var3.a = x3;
                                    }
                                    int i25 = bh7Var3.c;
                                    if (i25 == 0 || x4 > i25) {
                                        bh7Var3.c = x4;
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
                    bh7 bh7Var4 = ((ch7) arrayList2.get(i26)).m;
                    float Y12 = bh7Var4.m.Y1(true);
                    float f11 = bh7Var4.a + Y12 + bh7Var4.e;
                    float f12 = bh7Var4.b + bh7Var4.f;
                    float f13 = bh7Var4.c + Y12 + bh7Var4.g;
                    float f14 = bh7Var4.d + bh7Var4.h;
                    if (f12 < (-an.M(20.0f))) {
                        f12 = -an.M(20.0f);
                    }
                    if (f14 > an.M(20.0f) + dj7Var4.getMeasuredHeight()) {
                        f14 = an.M(20.0f) + dj7Var4.getMeasuredHeight();
                    }
                    float f15 = f14;
                    hj7 hj7Var4 = hj7Var3;
                    hj7Var4.h(f11, f12, f13, f15, canvas);
                    hj7Var3 = hj7Var4;
                    bh7Var4.m = null;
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
        RectF rectF2 = an.P;
        rectF2.set(f10, getScrollY(), getWidth(), an.M(14.0f) + getScrollY());
        s63 s63Var = this.l3;
        s63Var.l(canvas, rectF2, 1, e);
        rectF2.set(f10, (getHeight() + getScrollY()) - an.M(14.0f), getWidth(), getHeight() + getScrollY());
        s63Var.l(canvas, rectF2, i18, e2);
        canvas.restore();
        canvas.restore();
        canvas.restore();
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        vf2 vf2Var;
        hj7 hj7Var = this.m3;
        if (hj7Var.w && ((view == (vf2Var = hj7Var.T) && vf2Var != null && vf2Var.getCurrentPosition() == null) || view == hj7Var.a0)) {
            return false;
        }
        if (!(view instanceof vf2)) {
            return true;
        }
        vf2 vf2Var2 = (vf2) view;
        vf2Var2.setInvalidatesParent(true);
        vf2Var2.T0(canvas);
        canvas.save();
        canvas.translate(vf2Var2.getX(), vf2Var2.getY());
        canvas.scale(vf2Var2.getScaleX(), vf2Var2.getScaleY(), vf2Var2.getPivotX(), vf2Var2.getPivotY());
        if (vf2Var2.M0() && vf2Var2.getCurrentPosition() == null) {
            canvas.save();
            canvas.translate(0.0f, vf2Var2.getPaddingTop());
            vf2Var2.N0(canvas, true, false);
            canvas.restore();
        }
        canvas.restore();
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.save();
        canvas.translate(vf2Var2.getX(), vf2Var2.getY() + vf2Var2.getPaddingTop());
        canvas.scale(vf2Var2.getScaleX(), vf2Var2.getScaleY(), vf2Var2.getPivotX(), vf2Var2.getPivotY());
        if (vf2Var2.getCurrentPosition() != null && (((vf2Var2.getCurrentPosition().l & vf2Var2.x()) != 0 && (vf2Var2.getCurrentPosition().l & 1) != 0) || (vf2Var2.getCurrentMessagesGroup() != null && vf2Var2.getCurrentMessagesGroup().i))) {
            vf2Var2.R0(vf2Var2.getAlpha(), canvas, false);
        }
        if (vf2Var2.getCurrentPosition() != null && (((vf2Var2.getCurrentPosition().l & 8) != 0 && (vf2Var2.getCurrentPosition().l & 1) != 0) || (vf2Var2.getCurrentMessagesGroup() != null && vf2Var2.getCurrentMessagesGroup().i))) {
            vf2Var2.s1(canvas, vf2Var2.getAlpha(), null);
            vf2Var2.W0(canvas, vf2Var2.getAlpha());
        }
        if (vf2Var2.getCurrentPosition() != null) {
            vf2Var2.j1(canvas, vf2Var2.getAlpha());
        }
        if (vf2Var2.getCurrentPosition() == null || vf2Var2.getCurrentPosition().h) {
            vf2Var2.C1(vf2Var2.getAlpha(), canvas, true);
        }
        vf2Var2.k1(canvas);
        vf2Var2.getTransitionParams().d();
        canvas.restore();
        vf2Var2.setInvalidatesParent(false);
        return drawChild;
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getTop() != 0 && (childAt instanceof gj7)) {
                gj7 gj7Var = (gj7) childAt;
                gj7Var.Ke = childAt.getTop();
                gj7Var.Le = childAt.getBottom();
                gj7Var.Me = gj7Var.getMessageObject().i1();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        hj7 hj7Var = this.m3;
        int M = an.M(hj7Var.Q.isEmpty() ? -6.0f : 48.0f);
        ViewGroup viewGroup = hj7Var.c0;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, ((an.q.y - (M + (viewGroup == null ? 0 : viewGroup.getMeasuredHeight()))) - an.M(8.0f)) - hj7Var.d.b), TLObject.FLAG_31));
        int max = Math.max(an.M(12.0f) + (hj7Var.s0 ? hj7Var.b0 : hj7Var.Z.l()), -((an.M(7.0f) + hj7Var.u0[0]) - getMeasuredWidth()));
        float max2 = Math.max(1, getMeasuredWidth() - max) / Math.max(1, ((getMeasuredWidth() - max) - an.M(8.0f)) + Math.max(0, hj7Var.R - ((getMeasuredWidth() - max) - an.M((hj7Var.S.i() ? 0 : 40) + 8))));
        setPivotX(getMeasuredWidth());
        setPivotY(getMeasuredHeight());
        setScaleX(max2);
        setScaleY(max2);
    }
}
