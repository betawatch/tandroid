// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class qa7 extends mc9 {
    public final ArrayList f3;
    public final um g3;
    public final um h3;
    public final oo3 i3;
    public final /* synthetic */ ua7 j3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qa7(ua7 ua7Var, Context context, stb stbVar) {
        super(context, stbVar);
        this.j3 = ua7Var;
        this.f3 = new ArrayList(10);
        k63 k63Var = k63.h;
        this.g3 = new um(this, 0L, 360L, k63Var);
        this.h3 = new um(this, 0L, 360L, k63Var);
        this.i3 = new oo3((byte) 8);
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
        p87 currentMessagesGroup;
        int i2;
        float f;
        ArrayList arrayList4;
        p87 p87Var;
        qa7 qa7Var;
        qa7 qa7Var2;
        ArrayList arrayList5;
        ua7 ua7Var;
        int i3;
        p87 currentMessagesGroup2;
        int x;
        int x2;
        int y;
        int y2;
        int i4;
        int i5;
        int i6;
        int i7;
        p87 currentMessagesGroup3;
        ua7 ua7Var2 = this.j3;
        pa7 pa7Var = ua7Var2.G;
        int measuredHeight = pa7Var.getMeasuredHeight();
        qa7 qa7Var3 = ua7Var2.K;
        int childCount = qa7Var3.getChildCount();
        boolean z = false;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = qa7Var3.getChildAt(i8);
            if (childAt instanceof md2) {
                md2 md2Var = (md2) childAt;
                RectF rectF = zoc.h;
                zoc.c(md2Var, pa7Var, rectF);
                float f2 = rectF.top;
                int i9 = (int) f2;
                childAt.getMeasuredHeight();
                int i10 = i9 >= 0 ? 0 : -i9;
                int measuredHeight2 = childAt.getMeasuredHeight();
                if (measuredHeight2 > measuredHeight) {
                    measuredHeight2 = i10 + measuredHeight;
                }
                md2Var.E3(i10, measuredHeight2 - i10, measuredHeight, f2, f2, pa7Var.getMeasuredWidth(), pa7Var.getMeasuredHeight(), 0, 0, 0);
            }
        }
        boolean z2 = true;
        canvas.saveLayerAlpha(0.0f, getScrollY() + 1, getWidth(), (getHeight() + getScrollY()) - 1, es7.d4, 31);
        Canvas canvas2 = canvas;
        canvas2.save();
        int childCount2 = getChildCount();
        p87 p87Var2 = null;
        for (int i11 = 0; i11 < childCount2; i11++) {
            View childAt2 = getChildAt(i11);
            if ((childAt2 instanceof md2) && ((currentMessagesGroup3 = ((md2) childAt2).getCurrentMessagesGroup()) == null || currentMessagesGroup3 != p87Var2)) {
                p87Var2 = currentMessagesGroup3;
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
            if (i12 != 2 || qa7Var3.W1) {
                int i14 = z ? 1 : 0;
                ?? r9 = z;
                while (i14 < childCount2) {
                    View childAt3 = qa7Var3.getChildAt(i14);
                    if (childAt3 instanceof md2) {
                        md2 md2Var2 = (md2) childAt3;
                        if (childAt3.getY() <= qa7Var3.getHeight() && childAt3.getY() + childAt3.getHeight() >= 0.0f && (currentMessagesGroup2 = md2Var2.getCurrentMessagesGroup()) != null) {
                            o87 o87Var = currentMessagesGroup2.m;
                            if ((i12 != 0 || currentMessagesGroup2.d.size() != z2) && ((i12 != z2 || o87Var.i) && ((i12 != 0 || !md2Var2.getMessageObject().Z) && (i12 != z2 || md2Var2.getMessageObject().Z)))) {
                                boolean z3 = md2Var2.Pa;
                                if (i12 == i13) {
                                    if (!z3) {
                                    }
                                    if (!arrayList.contains(currentMessagesGroup2)) {
                                        o87Var.a = r9;
                                        o87Var.b = r9;
                                        o87Var.c = r9;
                                        o87Var.d = r9;
                                        o87Var.l = r9;
                                        o87Var.k = r9;
                                        o87Var.m = md2Var2;
                                        arrayList.add(currentMessagesGroup2);
                                    }
                                    o87Var.k = md2Var2.L2();
                                    o87Var.l = md2Var2.K2();
                                    x = (int) (md2Var2.getX() + md2Var2.getBackgroundDrawableLeft());
                                    x2 = (int) (md2Var2.getX() + md2Var2.getBackgroundDrawableRight());
                                    y = (int) (md2Var2.getY() + md2Var2.getPaddingTop() + md2Var2.getBackgroundDrawableTop());
                                    y2 = (int) (md2Var2.getY() + md2Var2.getPaddingTop() + md2Var2.getBackgroundDrawableBottom());
                                    if ((md2Var2.getCurrentPosition().l & 4) == 0) {
                                        y -= pl.M(10.0f);
                                    }
                                    if ((md2Var2.getCurrentPosition().l & 8) == 0) {
                                        y2 += pl.M(10.0f);
                                    }
                                    if (md2Var2.Pa) {
                                        o87Var.m = md2Var2;
                                    }
                                    i4 = o87Var.b;
                                    if (i4 != 0 || y < i4) {
                                        o87Var.b = y;
                                    }
                                    i5 = o87Var.d;
                                    if (i5 != 0 || y2 > i5) {
                                        o87Var.d = y2;
                                    }
                                    i6 = o87Var.a;
                                    if (i6 != 0 || x < i6) {
                                        o87Var.a = x;
                                    }
                                    i7 = o87Var.c;
                                    if (i7 != 0 || x2 > i7) {
                                        o87Var.c = x2;
                                    }
                                } else {
                                    if (z3) {
                                    }
                                    if (!arrayList.contains(currentMessagesGroup2)) {
                                    }
                                    o87Var.k = md2Var2.L2();
                                    o87Var.l = md2Var2.K2();
                                    x = (int) (md2Var2.getX() + md2Var2.getBackgroundDrawableLeft());
                                    x2 = (int) (md2Var2.getX() + md2Var2.getBackgroundDrawableRight());
                                    y = (int) (md2Var2.getY() + md2Var2.getPaddingTop() + md2Var2.getBackgroundDrawableTop());
                                    y2 = (int) (md2Var2.getY() + md2Var2.getPaddingTop() + md2Var2.getBackgroundDrawableBottom());
                                    if ((md2Var2.getCurrentPosition().l & 4) == 0) {
                                    }
                                    if ((md2Var2.getCurrentPosition().l & 8) == 0) {
                                    }
                                    if (md2Var2.Pa) {
                                    }
                                    i4 = o87Var.b;
                                    if (i4 != 0) {
                                    }
                                    o87Var.b = y;
                                    i5 = o87Var.d;
                                    if (i5 != 0) {
                                    }
                                    o87Var.d = y2;
                                    i6 = o87Var.a;
                                    if (i6 != 0) {
                                    }
                                    o87Var.a = x;
                                    i7 = o87Var.c;
                                    if (i7 != 0) {
                                    }
                                    o87Var.c = x2;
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
                    p87 p87Var3 = (p87) arrayList6.get(i15);
                    if (p87Var3 == null) {
                        arrayList5 = arrayList6;
                        qa7Var2 = qa7Var3;
                        ua7Var = ua7Var2;
                        i3 = i15;
                    } else {
                        o87 o87Var2 = p87Var3.m;
                        float U1 = o87Var2.m.U1(z2);
                        float f3 = o87Var2.a + U1 + o87Var2.e;
                        float f4 = o87Var2.b + o87Var2.f;
                        float f5 = o87Var2.g + o87Var2.c + U1;
                        float f6 = o87Var2.d + o87Var2.h;
                        if (f4 < (-pl.M(20.0f))) {
                            f4 = -pl.M(20.0f);
                        }
                        if (f6 > pl.M(20.0f) + qa7Var3.getMeasuredHeight()) {
                            f6 = pl.M(20.0f) + qa7Var3.getMeasuredHeight();
                        }
                        boolean z4 = (o87Var2.m.getScaleX() == 1.0f && o87Var2.m.getScaleY() == 1.0f) ? false : z2;
                        if (z4) {
                            canvas2.save();
                            arrayList4 = arrayList6;
                            p87Var = p87Var3;
                            qa7Var = qa7Var3;
                            canvas2.scale(o87Var2.m.getScaleX(), o87Var2.m.getScaleY(), dq1.z(f5, f3, 2.0f, f3), dq1.z(f6, f4, 2.0f, f4));
                        } else {
                            arrayList4 = arrayList6;
                            p87Var = p87Var3;
                            qa7Var = qa7Var3;
                        }
                        float f7 = f4;
                        float f8 = f6;
                        qa7Var2 = qa7Var;
                        arrayList5 = arrayList4;
                        ua7Var = ua7Var2;
                        p87 p87Var4 = p87Var;
                        i3 = i15;
                        o87Var2.m.K0(canvas, (int) f3, (int) f4, (int) f5, (int) f6, o87Var2.k, o87Var2.l, false, 0);
                        o87Var2.m = null;
                        o87Var2.o = p87Var4.c;
                        if (z4) {
                            canvas.restore();
                            for (int i16 = 0; i16 < childCount2; i16++) {
                                View childAt4 = qa7Var2.getChildAt(i16);
                                if (childAt4 instanceof md2) {
                                    md2 md2Var3 = (md2) childAt4;
                                    if (md2Var3.getCurrentMessagesGroup() == p87Var4) {
                                        int left = md2Var3.getLeft();
                                        int top = md2Var3.getTop();
                                        childAt4.setPivotX(((f5 - f3) / 2.0f) + (f3 - left));
                                        childAt4.setPivotY(((f8 - f7) / 2.0f) + (f7 - top));
                                    }
                                }
                            }
                        }
                    }
                    i15 = i3 + 1;
                    canvas2 = canvas;
                    qa7Var3 = qa7Var2;
                    ua7Var2 = ua7Var;
                    arrayList6 = arrayList5;
                    z2 = true;
                }
            }
            i12++;
            canvas2 = canvas;
            qa7Var3 = qa7Var3;
            ua7Var2 = ua7Var2;
            z = false;
            z2 = true;
        }
        ArrayList arrayList7 = arrayList;
        qa7 qa7Var4 = qa7Var3;
        ua7 ua7Var3 = ua7Var2;
        float f9 = 0.0f;
        super.dispatchDraw(canvas);
        int childCount3 = getChildCount();
        p87 p87Var5 = null;
        int i17 = 0;
        while (i17 < childCount3) {
            View childAt5 = getChildAt(i17);
            if (childAt5 instanceof md2) {
                md2 md2Var4 = (md2) childAt5;
                p87 currentMessagesGroup4 = md2Var4.getCurrentMessagesGroup();
                if (currentMessagesGroup4 == null) {
                    i2 = i;
                    f = f9;
                    ua7Var3.h(md2Var4.getBoundsLeft(), md2Var4.getY(), md2Var4.getBoundsRight(), md2Var4.getY() + md2Var4.getHeight(), canvas);
                } else if (currentMessagesGroup4 != p87Var5) {
                    i2 = i;
                    f = f9;
                }
                p87Var5 = currentMessagesGroup4;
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
            if (i19 != 2 || qa7Var4.W1) {
                int i20 = 0;
                while (i20 < childCount3) {
                    View childAt6 = qa7Var4.getChildAt(i20);
                    if (childAt6 instanceof md2) {
                        md2 md2Var5 = (md2) childAt6;
                        if (childAt6.getY() <= qa7Var4.getHeight() && childAt6.getY() + childAt6.getHeight() >= f10 && (currentMessagesGroup = md2Var5.getCurrentMessagesGroup()) != null) {
                            o87 o87Var3 = currentMessagesGroup.m;
                            int i21 = i19 == 0 ? 1 : 1;
                            if ((i19 != i21 || o87Var3.i) && ((i19 != 0 || !md2Var5.getMessageObject().Z) && (i19 != 1 || md2Var5.getMessageObject().Z))) {
                                boolean z5 = md2Var5.Pa;
                                if (i19 != 2 ? !z5 : z5) {
                                    arrayList3 = arrayList7;
                                    if (!arrayList3.contains(currentMessagesGroup)) {
                                        o87Var3.a = 0;
                                        o87Var3.b = 0;
                                        o87Var3.c = 0;
                                        o87Var3.d = 0;
                                        o87Var3.l = false;
                                        o87Var3.k = false;
                                        o87Var3.m = md2Var5;
                                        arrayList3.add(currentMessagesGroup);
                                    }
                                    o87Var3.k = md2Var5.L2();
                                    o87Var3.l = md2Var5.K2();
                                    int x3 = (int) (md2Var5.getX() + md2Var5.getBackgroundDrawableLeft());
                                    int x4 = (int) (md2Var5.getX() + md2Var5.getBackgroundDrawableRight());
                                    int y3 = (int) (md2Var5.getY() + md2Var5.getPaddingTop() + md2Var5.getBackgroundDrawableTop());
                                    int y4 = (int) (md2Var5.getY() + md2Var5.getPaddingTop() + md2Var5.getBackgroundDrawableBottom());
                                    if ((md2Var5.getCurrentPosition().l & 4) == 0) {
                                        y3 -= pl.M(10.0f);
                                    }
                                    if ((md2Var5.getCurrentPosition().l & 8) == 0) {
                                        y4 += pl.M(10.0f);
                                    }
                                    if (md2Var5.Pa) {
                                        o87Var3.m = md2Var5;
                                    }
                                    int i22 = o87Var3.b;
                                    if (i22 == 0 || y3 < i22) {
                                        o87Var3.b = y3;
                                    }
                                    int i23 = o87Var3.d;
                                    if (i23 == 0 || y4 > i23) {
                                        o87Var3.d = y4;
                                    }
                                    int i24 = o87Var3.a;
                                    if (i24 == 0 || x3 < i24) {
                                        o87Var3.a = x3;
                                    }
                                    int i25 = o87Var3.c;
                                    if (i25 == 0 || x4 > i25) {
                                        o87Var3.c = x4;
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
                    o87 o87Var4 = ((p87) arrayList2.get(i26)).m;
                    float U12 = o87Var4.m.U1(true);
                    float f11 = o87Var4.a + U12 + o87Var4.e;
                    float f12 = o87Var4.b + o87Var4.f;
                    float f13 = o87Var4.c + U12 + o87Var4.g;
                    float f14 = o87Var4.d + o87Var4.h;
                    if (f12 < (-pl.M(20.0f))) {
                        f12 = -pl.M(20.0f);
                    }
                    if (f14 > pl.M(20.0f) + qa7Var4.getMeasuredHeight()) {
                        f14 = pl.M(20.0f) + qa7Var4.getMeasuredHeight();
                    }
                    float f15 = f14;
                    ua7 ua7Var4 = ua7Var3;
                    ua7Var4.h(f11, f12, f13, f15, canvas);
                    ua7Var3 = ua7Var4;
                    o87Var4.m = null;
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
        RectF rectF2 = pl.P;
        rectF2.set(f10, getScrollY(), getWidth(), pl.M(14.0f) + getScrollY());
        oo3 oo3Var = this.i3;
        oo3Var.r(canvas, rectF2, 1, d);
        rectF2.set(f10, (getHeight() + getScrollY()) - pl.M(14.0f), getWidth(), getHeight() + getScrollY());
        oo3Var.r(canvas, rectF2, i18, d2);
        canvas.restore();
        canvas.restore();
        canvas.restore();
    }

    @Override // mc9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        md2 md2Var;
        ua7 ua7Var = this.j3;
        if (ua7Var.w && ((view == (md2Var = ua7Var.Q) && md2Var != null && md2Var.getCurrentPosition() == null) || view == ua7Var.X)) {
            return false;
        }
        if (!(view instanceof md2)) {
            return true;
        }
        md2 md2Var2 = (md2) view;
        md2Var2.setInvalidatesParent(true);
        md2Var2.S0(canvas);
        canvas.save();
        canvas.translate(md2Var2.getX(), md2Var2.getY());
        canvas.scale(md2Var2.getScaleX(), md2Var2.getScaleY(), md2Var2.getPivotX(), md2Var2.getPivotY());
        if (md2Var2.L0() && md2Var2.getCurrentPosition() == null) {
            canvas.save();
            canvas.translate(0.0f, md2Var2.getPaddingTop());
            md2Var2.M0(canvas, true, false);
            canvas.restore();
        }
        canvas.restore();
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.save();
        canvas.translate(md2Var2.getX(), md2Var2.getY() + md2Var2.getPaddingTop());
        canvas.scale(md2Var2.getScaleX(), md2Var2.getScaleY(), md2Var2.getPivotX(), md2Var2.getPivotY());
        if (md2Var2.getCurrentPosition() != null && (((md2Var2.getCurrentPosition().l & md2Var2.F()) != 0 && (md2Var2.getCurrentPosition().l & 1) != 0) || (md2Var2.getCurrentMessagesGroup() != null && md2Var2.getCurrentMessagesGroup().i))) {
            md2Var2.Q0(md2Var2.getAlpha(), canvas, false);
        }
        if (md2Var2.getCurrentPosition() != null && (((md2Var2.getCurrentPosition().l & 8) != 0 && (md2Var2.getCurrentPosition().l & 1) != 0) || (md2Var2.getCurrentMessagesGroup() != null && md2Var2.getCurrentMessagesGroup().i))) {
            md2Var2.q1(canvas, md2Var2.getAlpha(), null);
            md2Var2.V0(canvas, md2Var2.getAlpha());
        }
        if (md2Var2.getCurrentPosition() != null) {
            md2Var2.h1(canvas, md2Var2.getAlpha());
        }
        if (md2Var2.getCurrentPosition() == null || md2Var2.getCurrentPosition().h) {
            md2Var2.A1(md2Var2.getAlpha(), canvas, true);
        }
        md2Var2.i1(canvas);
        md2Var2.getTransitionParams().d();
        canvas.restore();
        md2Var2.setInvalidatesParent(false);
        return drawChild;
    }

    @Override // mc9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getTop() != 0 && (childAt instanceof ta7)) {
                ta7 ta7Var = (ta7) childAt;
                ta7Var.Pd = childAt.getTop();
                ta7Var.Qd = childAt.getBottom();
                ta7Var.Rd = ta7Var.getMessageObject().f1();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // mc9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        ua7 ua7Var = this.j3;
        int M = pl.M(ua7Var.N.isEmpty() ? -6.0f : 48.0f);
        ViewGroup viewGroup = ua7Var.Z;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, ((pl.q.y - (M + (viewGroup == null ? 0 : viewGroup.getMeasuredHeight()))) - pl.M(8.0f)) - ua7Var.d.b), TLObject.FLAG_31));
        int max = Math.max(pl.M(12.0f) + (ua7Var.p0 ? ua7Var.Y : ua7Var.W.l()), -((pl.M(7.0f) + ua7Var.r0[0]) - getMeasuredWidth()));
        float max2 = Math.max(1, getMeasuredWidth() - max) / Math.max(1, ((getMeasuredWidth() - max) - pl.M(8.0f)) + Math.max(0, ua7Var.O - ((getMeasuredWidth() - max) - pl.M((ua7Var.P.i() ? 0 : 40) + 8))));
        setPivotX(getMeasuredWidth());
        setPivotY(getMeasuredHeight());
        setScaleX(max2);
        setScaleY(max2);
    }
}
