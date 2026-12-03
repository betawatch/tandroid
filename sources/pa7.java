// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class pa7 extends mc9 {
    public final ArrayList f3;
    public final tm g3;
    public final tm h3;
    public final no3 i3;
    public final /* synthetic */ ta7 j3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pa7(ta7 ta7Var, Context context, stb stbVar) {
        super(context, stbVar);
        this.j3 = ta7Var;
        this.f3 = new ArrayList(10);
        j63 j63Var = j63.h;
        this.g3 = new tm(this, 0L, 360L, j63Var);
        this.h3 = new tm(this, 0L, 360L, j63Var);
        this.i3 = new no3((byte) 8);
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
    @Override // mc9, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList;
        int i;
        ArrayList arrayList2;
        ArrayList arrayList3;
        o87 currentMessagesGroup;
        int i2;
        float f;
        ArrayList arrayList4;
        o87 o87Var;
        pa7 pa7Var;
        pa7 pa7Var2;
        ArrayList arrayList5;
        ta7 ta7Var;
        int i3;
        o87 currentMessagesGroup2;
        int x;
        int x2;
        int y;
        int y2;
        int i4;
        int i5;
        int i6;
        int i7;
        o87 currentMessagesGroup3;
        ta7 ta7Var2 = this.j3;
        oa7 oa7Var = ta7Var2.G;
        int measuredHeight = oa7Var.getMeasuredHeight();
        pa7 pa7Var3 = ta7Var2.K;
        int childCount = pa7Var3.getChildCount();
        boolean z = false;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = pa7Var3.getChildAt(i8);
            if (childAt instanceof ld2) {
                ld2 ld2Var = (ld2) childAt;
                RectF rectF = zoc.h;
                zoc.c(ld2Var, oa7Var, rectF);
                float f2 = rectF.top;
                int i9 = (int) f2;
                childAt.getMeasuredHeight();
                int i10 = i9 >= 0 ? 0 : -i9;
                int measuredHeight2 = childAt.getMeasuredHeight();
                if (measuredHeight2 > measuredHeight) {
                    measuredHeight2 = i10 + measuredHeight;
                }
                ld2Var.E3(i10, measuredHeight2 - i10, measuredHeight, f2, f2, oa7Var.getMeasuredWidth(), oa7Var.getMeasuredHeight(), 0, 0, 0);
            }
        }
        boolean z2 = true;
        canvas.saveLayerAlpha(0.0f, getScrollY() + 1, getWidth(), (getHeight() + getScrollY()) - 1, es7.d4, 31);
        Canvas canvas2 = canvas;
        canvas2.save();
        int childCount2 = getChildCount();
        o87 o87Var2 = null;
        for (int i11 = 0; i11 < childCount2; i11++) {
            View childAt2 = getChildAt(i11);
            if ((childAt2 instanceof ld2) && ((currentMessagesGroup3 = ((ld2) childAt2).getCurrentMessagesGroup()) == null || currentMessagesGroup3 != o87Var2)) {
                o87Var2 = currentMessagesGroup3;
            }
        }
        int i12 = 0;
        while (true) {
            arrayList = this.f3;
            int i13 = 2;
            i = 3;
            if (i12 >= 3) {
                break;
            }
            arrayList.clear();
            if (i12 != 2 || pa7Var3.W1) {
                int i14 = z ? 1 : 0;
                ?? r9 = z;
                while (i14 < childCount2) {
                    View childAt3 = pa7Var3.getChildAt(i14);
                    if (childAt3 instanceof ld2) {
                        ld2 ld2Var2 = (ld2) childAt3;
                        if (childAt3.getY() <= pa7Var3.getHeight() && childAt3.getY() + childAt3.getHeight() >= 0.0f && (currentMessagesGroup2 = ld2Var2.getCurrentMessagesGroup()) != null) {
                            n87 n87Var = currentMessagesGroup2.m;
                            if ((i12 != 0 || currentMessagesGroup2.d.size() != z2) && ((i12 != z2 || n87Var.i) && ((i12 != 0 || !ld2Var2.getMessageObject().Z) && (i12 != z2 || ld2Var2.getMessageObject().Z)))) {
                                boolean z3 = ld2Var2.Pa;
                                if (i12 == i13) {
                                    if (!z3) {
                                    }
                                    if (!arrayList.contains(currentMessagesGroup2)) {
                                        n87Var.a = r9;
                                        n87Var.b = r9;
                                        n87Var.c = r9;
                                        n87Var.d = r9;
                                        n87Var.l = r9;
                                        n87Var.k = r9;
                                        n87Var.m = ld2Var2;
                                        arrayList.add(currentMessagesGroup2);
                                    }
                                    n87Var.k = ld2Var2.L2();
                                    n87Var.l = ld2Var2.K2();
                                    x = (int) (ld2Var2.getX() + ld2Var2.getBackgroundDrawableLeft());
                                    x2 = (int) (ld2Var2.getX() + ld2Var2.getBackgroundDrawableRight());
                                    y = (int) (ld2Var2.getY() + ld2Var2.getPaddingTop() + ld2Var2.getBackgroundDrawableTop());
                                    y2 = (int) (ld2Var2.getY() + ld2Var2.getPaddingTop() + ld2Var2.getBackgroundDrawableBottom());
                                    if ((ld2Var2.getCurrentPosition().l & 4) == 0) {
                                        y -= ol.M(10.0f);
                                    }
                                    if ((ld2Var2.getCurrentPosition().l & 8) == 0) {
                                        y2 += ol.M(10.0f);
                                    }
                                    if (ld2Var2.Pa) {
                                        n87Var.m = ld2Var2;
                                    }
                                    i4 = n87Var.b;
                                    if (i4 != 0 || y < i4) {
                                        n87Var.b = y;
                                    }
                                    i5 = n87Var.d;
                                    if (i5 != 0 || y2 > i5) {
                                        n87Var.d = y2;
                                    }
                                    i6 = n87Var.a;
                                    if (i6 != 0 || x < i6) {
                                        n87Var.a = x;
                                    }
                                    i7 = n87Var.c;
                                    if (i7 != 0 || x2 > i7) {
                                        n87Var.c = x2;
                                    }
                                } else {
                                    if (z3) {
                                    }
                                    if (!arrayList.contains(currentMessagesGroup2)) {
                                    }
                                    n87Var.k = ld2Var2.L2();
                                    n87Var.l = ld2Var2.K2();
                                    x = (int) (ld2Var2.getX() + ld2Var2.getBackgroundDrawableLeft());
                                    x2 = (int) (ld2Var2.getX() + ld2Var2.getBackgroundDrawableRight());
                                    y = (int) (ld2Var2.getY() + ld2Var2.getPaddingTop() + ld2Var2.getBackgroundDrawableTop());
                                    y2 = (int) (ld2Var2.getY() + ld2Var2.getPaddingTop() + ld2Var2.getBackgroundDrawableBottom());
                                    if ((ld2Var2.getCurrentPosition().l & 4) == 0) {
                                    }
                                    if ((ld2Var2.getCurrentPosition().l & 8) == 0) {
                                    }
                                    if (ld2Var2.Pa) {
                                    }
                                    i4 = n87Var.b;
                                    if (i4 != 0) {
                                    }
                                    n87Var.b = y;
                                    i5 = n87Var.d;
                                    if (i5 != 0) {
                                    }
                                    n87Var.d = y2;
                                    i6 = n87Var.a;
                                    if (i6 != 0) {
                                    }
                                    n87Var.a = x;
                                    i7 = n87Var.c;
                                    if (i7 != 0) {
                                    }
                                    n87Var.c = x2;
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
                    o87 o87Var3 = (o87) arrayList6.get(i15);
                    if (o87Var3 == null) {
                        arrayList5 = arrayList6;
                        pa7Var2 = pa7Var3;
                        ta7Var = ta7Var2;
                        i3 = i15;
                    } else {
                        n87 n87Var2 = o87Var3.m;
                        float U1 = n87Var2.m.U1(z2);
                        float f3 = n87Var2.a + U1 + n87Var2.e;
                        float f4 = n87Var2.b + n87Var2.f;
                        float f5 = n87Var2.g + n87Var2.c + U1;
                        float f6 = n87Var2.d + n87Var2.h;
                        if (f4 < (-ol.M(20.0f))) {
                            f4 = -ol.M(20.0f);
                        }
                        if (f6 > ol.M(20.0f) + pa7Var3.getMeasuredHeight()) {
                            f6 = ol.M(20.0f) + pa7Var3.getMeasuredHeight();
                        }
                        boolean z4 = (n87Var2.m.getScaleX() == 1.0f && n87Var2.m.getScaleY() == 1.0f) ? false : z2;
                        if (z4) {
                            canvas2.save();
                            arrayList4 = arrayList6;
                            o87Var = o87Var3;
                            pa7Var = pa7Var3;
                            canvas2.scale(n87Var2.m.getScaleX(), n87Var2.m.getScaleY(), cq1.z(f5, f3, 2.0f, f3), cq1.z(f6, f4, 2.0f, f4));
                        } else {
                            arrayList4 = arrayList6;
                            o87Var = o87Var3;
                            pa7Var = pa7Var3;
                        }
                        float f7 = f4;
                        float f8 = f6;
                        pa7Var2 = pa7Var;
                        arrayList5 = arrayList4;
                        ta7Var = ta7Var2;
                        o87 o87Var4 = o87Var;
                        i3 = i15;
                        n87Var2.m.K0(canvas, (int) f3, (int) f4, (int) f5, (int) f6, n87Var2.k, n87Var2.l, false, 0);
                        n87Var2.m = null;
                        n87Var2.o = o87Var4.c;
                        if (z4) {
                            canvas.restore();
                            for (int i16 = 0; i16 < childCount2; i16++) {
                                View childAt4 = pa7Var2.getChildAt(i16);
                                if (childAt4 instanceof ld2) {
                                    ld2 ld2Var3 = (ld2) childAt4;
                                    if (ld2Var3.getCurrentMessagesGroup() == o87Var4) {
                                        int left = ld2Var3.getLeft();
                                        int top = ld2Var3.getTop();
                                        childAt4.setPivotX(((f5 - f3) / 2.0f) + (f3 - left));
                                        childAt4.setPivotY(((f8 - f7) / 2.0f) + (f7 - top));
                                    }
                                }
                            }
                        }
                    }
                    i15 = i3 + 1;
                    canvas2 = canvas;
                    pa7Var3 = pa7Var2;
                    ta7Var2 = ta7Var;
                    arrayList6 = arrayList5;
                    z2 = true;
                }
            }
            i12++;
            canvas2 = canvas;
            pa7Var3 = pa7Var3;
            ta7Var2 = ta7Var2;
            z = false;
            z2 = true;
        }
        ArrayList arrayList7 = arrayList;
        pa7 pa7Var4 = pa7Var3;
        ta7 ta7Var3 = ta7Var2;
        float f9 = 0.0f;
        super.dispatchDraw(canvas);
        int childCount3 = getChildCount();
        o87 o87Var5 = null;
        int i17 = 0;
        while (i17 < childCount3) {
            View childAt5 = getChildAt(i17);
            if (childAt5 instanceof ld2) {
                ld2 ld2Var4 = (ld2) childAt5;
                o87 currentMessagesGroup4 = ld2Var4.getCurrentMessagesGroup();
                if (currentMessagesGroup4 == null) {
                    i2 = i;
                    f = f9;
                    ta7Var3.h(ld2Var4.getBoundsLeft(), ld2Var4.getY(), ld2Var4.getBoundsRight(), ld2Var4.getY() + ld2Var4.getHeight(), canvas);
                } else if (currentMessagesGroup4 != o87Var5) {
                    i2 = i;
                    f = f9;
                }
                o87Var5 = currentMessagesGroup4;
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
            if (i19 != 2 || pa7Var4.W1) {
                int i20 = 0;
                while (i20 < childCount3) {
                    View childAt6 = pa7Var4.getChildAt(i20);
                    if (childAt6 instanceof ld2) {
                        ld2 ld2Var5 = (ld2) childAt6;
                        if (childAt6.getY() <= pa7Var4.getHeight() && childAt6.getY() + childAt6.getHeight() >= f10 && (currentMessagesGroup = ld2Var5.getCurrentMessagesGroup()) != null) {
                            n87 n87Var3 = currentMessagesGroup.m;
                            int i21 = i19 == 0 ? 1 : 1;
                            if ((i19 != i21 || n87Var3.i) && ((i19 != 0 || !ld2Var5.getMessageObject().Z) && (i19 != 1 || ld2Var5.getMessageObject().Z))) {
                                boolean z5 = ld2Var5.Pa;
                                if (i19 != 2 ? !z5 : z5) {
                                    arrayList3 = arrayList7;
                                    if (!arrayList3.contains(currentMessagesGroup)) {
                                        n87Var3.a = 0;
                                        n87Var3.b = 0;
                                        n87Var3.c = 0;
                                        n87Var3.d = 0;
                                        n87Var3.l = false;
                                        n87Var3.k = false;
                                        n87Var3.m = ld2Var5;
                                        arrayList3.add(currentMessagesGroup);
                                    }
                                    n87Var3.k = ld2Var5.L2();
                                    n87Var3.l = ld2Var5.K2();
                                    int x3 = (int) (ld2Var5.getX() + ld2Var5.getBackgroundDrawableLeft());
                                    int x4 = (int) (ld2Var5.getX() + ld2Var5.getBackgroundDrawableRight());
                                    int y3 = (int) (ld2Var5.getY() + ld2Var5.getPaddingTop() + ld2Var5.getBackgroundDrawableTop());
                                    int y4 = (int) (ld2Var5.getY() + ld2Var5.getPaddingTop() + ld2Var5.getBackgroundDrawableBottom());
                                    if ((ld2Var5.getCurrentPosition().l & 4) == 0) {
                                        y3 -= ol.M(10.0f);
                                    }
                                    if ((ld2Var5.getCurrentPosition().l & 8) == 0) {
                                        y4 += ol.M(10.0f);
                                    }
                                    if (ld2Var5.Pa) {
                                        n87Var3.m = ld2Var5;
                                    }
                                    int i22 = n87Var3.b;
                                    if (i22 == 0 || y3 < i22) {
                                        n87Var3.b = y3;
                                    }
                                    int i23 = n87Var3.d;
                                    if (i23 == 0 || y4 > i23) {
                                        n87Var3.d = y4;
                                    }
                                    int i24 = n87Var3.a;
                                    if (i24 == 0 || x3 < i24) {
                                        n87Var3.a = x3;
                                    }
                                    int i25 = n87Var3.c;
                                    if (i25 == 0 || x4 > i25) {
                                        n87Var3.c = x4;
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
                    n87 n87Var4 = ((o87) arrayList2.get(i26)).m;
                    float U12 = n87Var4.m.U1(true);
                    float f11 = n87Var4.a + U12 + n87Var4.e;
                    float f12 = n87Var4.b + n87Var4.f;
                    float f13 = n87Var4.c + U12 + n87Var4.g;
                    float f14 = n87Var4.d + n87Var4.h;
                    if (f12 < (-ol.M(20.0f))) {
                        f12 = -ol.M(20.0f);
                    }
                    if (f14 > ol.M(20.0f) + pa7Var4.getMeasuredHeight()) {
                        f14 = ol.M(20.0f) + pa7Var4.getMeasuredHeight();
                    }
                    float f15 = f14;
                    ta7 ta7Var4 = ta7Var3;
                    ta7Var4.h(f11, f12, f13, f15, canvas);
                    ta7Var3 = ta7Var4;
                    n87Var4.m = null;
                }
            } else {
                arrayList2 = arrayList7;
            }
            i19++;
            arrayList7 = arrayList2;
        }
        canvas.save();
        float d = this.g3.d(canScrollVertically(-1));
        float d2 = this.h3.d(canScrollVertically(1));
        RectF rectF2 = ol.P;
        rectF2.set(f10, getScrollY(), getWidth(), ol.M(14.0f) + getScrollY());
        no3 no3Var = this.i3;
        no3Var.r(canvas, rectF2, 1, d);
        rectF2.set(f10, (getHeight() + getScrollY()) - ol.M(14.0f), getWidth(), getHeight() + getScrollY());
        no3Var.r(canvas, rectF2, i18, d2);
        canvas.restore();
        canvas.restore();
        canvas.restore();
    }

    @Override // mc9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ld2 ld2Var;
        ta7 ta7Var = this.j3;
        if (ta7Var.w && ((view == (ld2Var = ta7Var.Q) && ld2Var != null && ld2Var.getCurrentPosition() == null) || view == ta7Var.X)) {
            return false;
        }
        if (!(view instanceof ld2)) {
            return true;
        }
        ld2 ld2Var2 = (ld2) view;
        ld2Var2.setInvalidatesParent(true);
        ld2Var2.S0(canvas);
        canvas.save();
        canvas.translate(ld2Var2.getX(), ld2Var2.getY());
        canvas.scale(ld2Var2.getScaleX(), ld2Var2.getScaleY(), ld2Var2.getPivotX(), ld2Var2.getPivotY());
        if (ld2Var2.L0() && ld2Var2.getCurrentPosition() == null) {
            canvas.save();
            canvas.translate(0.0f, ld2Var2.getPaddingTop());
            ld2Var2.M0(canvas, true, false);
            canvas.restore();
        }
        canvas.restore();
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.save();
        canvas.translate(ld2Var2.getX(), ld2Var2.getY() + ld2Var2.getPaddingTop());
        canvas.scale(ld2Var2.getScaleX(), ld2Var2.getScaleY(), ld2Var2.getPivotX(), ld2Var2.getPivotY());
        if (ld2Var2.getCurrentPosition() != null && (((ld2Var2.getCurrentPosition().l & ld2Var2.F()) != 0 && (ld2Var2.getCurrentPosition().l & 1) != 0) || (ld2Var2.getCurrentMessagesGroup() != null && ld2Var2.getCurrentMessagesGroup().i))) {
            ld2Var2.Q0(ld2Var2.getAlpha(), canvas, false);
        }
        if (ld2Var2.getCurrentPosition() != null && (((ld2Var2.getCurrentPosition().l & 8) != 0 && (ld2Var2.getCurrentPosition().l & 1) != 0) || (ld2Var2.getCurrentMessagesGroup() != null && ld2Var2.getCurrentMessagesGroup().i))) {
            ld2Var2.q1(canvas, ld2Var2.getAlpha(), null);
            ld2Var2.V0(canvas, ld2Var2.getAlpha());
        }
        if (ld2Var2.getCurrentPosition() != null) {
            ld2Var2.h1(canvas, ld2Var2.getAlpha());
        }
        if (ld2Var2.getCurrentPosition() == null || ld2Var2.getCurrentPosition().h) {
            ld2Var2.A1(ld2Var2.getAlpha(), canvas, true);
        }
        ld2Var2.i1(canvas);
        ld2Var2.getTransitionParams().d();
        canvas.restore();
        ld2Var2.setInvalidatesParent(false);
        return drawChild;
    }

    @Override // mc9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getTop() != 0 && (childAt instanceof sa7)) {
                sa7 sa7Var = (sa7) childAt;
                sa7Var.Pd = childAt.getTop();
                sa7Var.Qd = childAt.getBottom();
                sa7Var.Rd = sa7Var.getMessageObject().e1();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // mc9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        ta7 ta7Var = this.j3;
        int M = ol.M(ta7Var.N.isEmpty() ? -6.0f : 48.0f);
        ViewGroup viewGroup = ta7Var.Z;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, ((ol.q.y - (M + (viewGroup == null ? 0 : viewGroup.getMeasuredHeight()))) - ol.M(8.0f)) - ta7Var.d.b), TLObject.FLAG_31));
        int max = Math.max(ol.M(12.0f) + (ta7Var.p0 ? ta7Var.Y : ta7Var.W.l()), -((ol.M(7.0f) + ta7Var.r0[0]) - getMeasuredWidth()));
        float max2 = Math.max(1, getMeasuredWidth() - max) / Math.max(1, ((getMeasuredWidth() - max) - ol.M(8.0f)) + Math.max(0, ta7Var.O - ((getMeasuredWidth() - max) - ol.M((ta7Var.P.i() ? 0 : 40) + 8))));
        setPivotX(getMeasuredWidth());
        setPivotY(getMeasuredHeight());
        setScaleX(max2);
        setScaleY(max2);
    }
}
