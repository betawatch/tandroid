// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class gb7 extends ce9 {
    public final ArrayList g3;
    public final zm h3;
    public final zm i3;
    public final uo3 j3;
    public final /* synthetic */ kb7 k3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gb7(kb7 kb7Var, Context context, nvb nvbVar) {
        super(context, nvbVar);
        this.k3 = kb7Var;
        this.g3 = new ArrayList(10);
        n63 n63Var = n63.h;
        this.h3 = new zm(this, 0L, 360L, n63Var);
        this.i3 = new zm(this, 0L, 360L, n63Var);
        this.j3 = new uo3((byte) 8);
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
    @Override // ce9, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList;
        int i;
        ArrayList arrayList2;
        ArrayList arrayList3;
        f97 currentMessagesGroup;
        int i2;
        float f;
        ArrayList arrayList4;
        f97 f97Var;
        gb7 gb7Var;
        gb7 gb7Var2;
        ArrayList arrayList5;
        kb7 kb7Var;
        int i3;
        f97 currentMessagesGroup2;
        int x;
        int x2;
        int y;
        int y2;
        int i4;
        int i5;
        int i6;
        int i7;
        f97 currentMessagesGroup3;
        kb7 kb7Var2 = this.k3;
        fb7 fb7Var = kb7Var2.G;
        int measuredHeight = fb7Var.getMeasuredHeight();
        gb7 gb7Var3 = kb7Var2.K;
        int childCount = gb7Var3.getChildCount();
        boolean z = false;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = gb7Var3.getChildAt(i8);
            if (childAt instanceof qd2) {
                qd2 qd2Var = (qd2) childAt;
                RectF rectF = wqc.h;
                wqc.c(qd2Var, fb7Var, rectF);
                float f2 = rectF.top;
                int i9 = (int) f2;
                childAt.getMeasuredHeight();
                int i10 = i9 >= 0 ? 0 : -i9;
                int measuredHeight2 = childAt.getMeasuredHeight();
                if (measuredHeight2 > measuredHeight) {
                    measuredHeight2 = i10 + measuredHeight;
                }
                qd2Var.B3(i10, measuredHeight2 - i10, measuredHeight, f2, f2, fb7Var.getMeasuredWidth(), fb7Var.getMeasuredHeight(), 0, 0, 0);
            }
        }
        boolean z2 = true;
        canvas.saveLayerAlpha(0.0f, getScrollY() + 1, getWidth(), (getHeight() + getScrollY()) - 1, yt7.d4, 31);
        Canvas canvas2 = canvas;
        canvas2.save();
        int childCount2 = getChildCount();
        f97 f97Var2 = null;
        for (int i11 = 0; i11 < childCount2; i11++) {
            View childAt2 = getChildAt(i11);
            if ((childAt2 instanceof qd2) && ((currentMessagesGroup3 = ((qd2) childAt2).getCurrentMessagesGroup()) == null || currentMessagesGroup3 != f97Var2)) {
                f97Var2 = currentMessagesGroup3;
            }
        }
        int i12 = 0;
        while (true) {
            arrayList = this.g3;
            int i13 = 2;
            i = 3;
            if (i12 >= 3) {
                break;
            }
            arrayList.clear();
            if (i12 != 2 || gb7Var3.W1) {
                int i14 = z ? 1 : 0;
                ?? r9 = z;
                while (i14 < childCount2) {
                    View childAt3 = gb7Var3.getChildAt(i14);
                    if (childAt3 instanceof qd2) {
                        qd2 qd2Var2 = (qd2) childAt3;
                        if (childAt3.getY() <= gb7Var3.getHeight() && childAt3.getY() + childAt3.getHeight() >= 0.0f && (currentMessagesGroup2 = qd2Var2.getCurrentMessagesGroup()) != null) {
                            e97 e97Var = currentMessagesGroup2.m;
                            if ((i12 != 0 || currentMessagesGroup2.d.size() != z2) && ((i12 != z2 || e97Var.i) && ((i12 != 0 || !qd2Var2.getMessageObject().Z) && (i12 != z2 || qd2Var2.getMessageObject().Z)))) {
                                boolean z3 = qd2Var2.Oa;
                                if (i12 == i13) {
                                    if (!z3) {
                                    }
                                    if (!arrayList.contains(currentMessagesGroup2)) {
                                        e97Var.a = r9;
                                        e97Var.b = r9;
                                        e97Var.c = r9;
                                        e97Var.d = r9;
                                        e97Var.l = r9;
                                        e97Var.k = r9;
                                        e97Var.m = qd2Var2;
                                        arrayList.add(currentMessagesGroup2);
                                    }
                                    e97Var.k = qd2Var2.J2();
                                    e97Var.l = qd2Var2.I2();
                                    x = (int) (qd2Var2.getX() + qd2Var2.getBackgroundDrawableLeft());
                                    x2 = (int) (qd2Var2.getX() + qd2Var2.getBackgroundDrawableRight());
                                    y = (int) (qd2Var2.getY() + qd2Var2.getPaddingTop() + qd2Var2.getBackgroundDrawableTop());
                                    y2 = (int) (qd2Var2.getY() + qd2Var2.getPaddingTop() + qd2Var2.getBackgroundDrawableBottom());
                                    if ((qd2Var2.getCurrentPosition().l & 4) == 0) {
                                        y -= ul.M(10.0f);
                                    }
                                    if ((qd2Var2.getCurrentPosition().l & 8) == 0) {
                                        y2 += ul.M(10.0f);
                                    }
                                    if (qd2Var2.Oa) {
                                        e97Var.m = qd2Var2;
                                    }
                                    i4 = e97Var.b;
                                    if (i4 != 0 || y < i4) {
                                        e97Var.b = y;
                                    }
                                    i5 = e97Var.d;
                                    if (i5 != 0 || y2 > i5) {
                                        e97Var.d = y2;
                                    }
                                    i6 = e97Var.a;
                                    if (i6 != 0 || x < i6) {
                                        e97Var.a = x;
                                    }
                                    i7 = e97Var.c;
                                    if (i7 != 0 || x2 > i7) {
                                        e97Var.c = x2;
                                    }
                                } else {
                                    if (z3) {
                                    }
                                    if (!arrayList.contains(currentMessagesGroup2)) {
                                    }
                                    e97Var.k = qd2Var2.J2();
                                    e97Var.l = qd2Var2.I2();
                                    x = (int) (qd2Var2.getX() + qd2Var2.getBackgroundDrawableLeft());
                                    x2 = (int) (qd2Var2.getX() + qd2Var2.getBackgroundDrawableRight());
                                    y = (int) (qd2Var2.getY() + qd2Var2.getPaddingTop() + qd2Var2.getBackgroundDrawableTop());
                                    y2 = (int) (qd2Var2.getY() + qd2Var2.getPaddingTop() + qd2Var2.getBackgroundDrawableBottom());
                                    if ((qd2Var2.getCurrentPosition().l & 4) == 0) {
                                    }
                                    if ((qd2Var2.getCurrentPosition().l & 8) == 0) {
                                    }
                                    if (qd2Var2.Oa) {
                                    }
                                    i4 = e97Var.b;
                                    if (i4 != 0) {
                                    }
                                    e97Var.b = y;
                                    i5 = e97Var.d;
                                    if (i5 != 0) {
                                    }
                                    e97Var.d = y2;
                                    i6 = e97Var.a;
                                    if (i6 != 0) {
                                    }
                                    e97Var.a = x;
                                    i7 = e97Var.c;
                                    if (i7 != 0) {
                                    }
                                    e97Var.c = x2;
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
                    f97 f97Var3 = (f97) arrayList6.get(i15);
                    if (f97Var3 == null) {
                        arrayList5 = arrayList6;
                        gb7Var2 = gb7Var3;
                        kb7Var = kb7Var2;
                        i3 = i15;
                    } else {
                        e97 e97Var2 = f97Var3.m;
                        float T1 = e97Var2.m.T1(z2);
                        float f3 = e97Var2.a + T1 + e97Var2.e;
                        float f4 = e97Var2.b + e97Var2.f;
                        float f5 = e97Var2.g + e97Var2.c + T1;
                        float f6 = e97Var2.d + e97Var2.h;
                        if (f4 < (-ul.M(20.0f))) {
                            f4 = -ul.M(20.0f);
                        }
                        if (f6 > ul.M(20.0f) + gb7Var3.getMeasuredHeight()) {
                            f6 = ul.M(20.0f) + gb7Var3.getMeasuredHeight();
                        }
                        boolean z4 = (e97Var2.m.getScaleX() == 1.0f && e97Var2.m.getScaleY() == 1.0f) ? false : z2;
                        if (z4) {
                            canvas2.save();
                            arrayList4 = arrayList6;
                            f97Var = f97Var3;
                            gb7Var = gb7Var3;
                            canvas2.scale(e97Var2.m.getScaleX(), e97Var2.m.getScaleY(), iq1.y(f5, f3, 2.0f, f3), iq1.y(f6, f4, 2.0f, f4));
                        } else {
                            arrayList4 = arrayList6;
                            f97Var = f97Var3;
                            gb7Var = gb7Var3;
                        }
                        float f7 = f4;
                        float f8 = f6;
                        gb7Var2 = gb7Var;
                        arrayList5 = arrayList4;
                        kb7Var = kb7Var2;
                        f97 f97Var4 = f97Var;
                        i3 = i15;
                        e97Var2.m.J0(canvas, (int) f3, (int) f4, (int) f5, (int) f6, e97Var2.k, e97Var2.l, false, 0);
                        e97Var2.m = null;
                        e97Var2.o = f97Var4.c;
                        if (z4) {
                            canvas.restore();
                            for (int i16 = 0; i16 < childCount2; i16++) {
                                View childAt4 = gb7Var2.getChildAt(i16);
                                if (childAt4 instanceof qd2) {
                                    qd2 qd2Var3 = (qd2) childAt4;
                                    if (qd2Var3.getCurrentMessagesGroup() == f97Var4) {
                                        int left = qd2Var3.getLeft();
                                        int top = qd2Var3.getTop();
                                        childAt4.setPivotX(((f5 - f3) / 2.0f) + (f3 - left));
                                        childAt4.setPivotY(((f8 - f7) / 2.0f) + (f7 - top));
                                    }
                                }
                            }
                        }
                    }
                    i15 = i3 + 1;
                    canvas2 = canvas;
                    gb7Var3 = gb7Var2;
                    kb7Var2 = kb7Var;
                    arrayList6 = arrayList5;
                    z2 = true;
                }
            }
            i12++;
            canvas2 = canvas;
            gb7Var3 = gb7Var3;
            kb7Var2 = kb7Var2;
            z = false;
            z2 = true;
        }
        ArrayList arrayList7 = arrayList;
        gb7 gb7Var4 = gb7Var3;
        kb7 kb7Var3 = kb7Var2;
        float f9 = 0.0f;
        super.dispatchDraw(canvas);
        int childCount3 = getChildCount();
        f97 f97Var5 = null;
        int i17 = 0;
        while (i17 < childCount3) {
            View childAt5 = getChildAt(i17);
            if (childAt5 instanceof qd2) {
                qd2 qd2Var4 = (qd2) childAt5;
                f97 currentMessagesGroup4 = qd2Var4.getCurrentMessagesGroup();
                if (currentMessagesGroup4 == null) {
                    i2 = i;
                    f = f9;
                    kb7Var3.h(qd2Var4.getBoundsLeft(), qd2Var4.getY(), qd2Var4.getBoundsRight(), qd2Var4.getY() + qd2Var4.getHeight(), canvas);
                } else if (currentMessagesGroup4 != f97Var5) {
                    i2 = i;
                    f = f9;
                }
                f97Var5 = currentMessagesGroup4;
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
            if (i19 != 2 || gb7Var4.W1) {
                int i20 = 0;
                while (i20 < childCount3) {
                    View childAt6 = gb7Var4.getChildAt(i20);
                    if (childAt6 instanceof qd2) {
                        qd2 qd2Var5 = (qd2) childAt6;
                        if (childAt6.getY() <= gb7Var4.getHeight() && childAt6.getY() + childAt6.getHeight() >= f10 && (currentMessagesGroup = qd2Var5.getCurrentMessagesGroup()) != null) {
                            e97 e97Var3 = currentMessagesGroup.m;
                            int i21 = i19 == 0 ? 1 : 1;
                            if ((i19 != i21 || e97Var3.i) && ((i19 != 0 || !qd2Var5.getMessageObject().Z) && (i19 != 1 || qd2Var5.getMessageObject().Z))) {
                                boolean z5 = qd2Var5.Oa;
                                if (i19 != 2 ? !z5 : z5) {
                                    arrayList3 = arrayList7;
                                    if (!arrayList3.contains(currentMessagesGroup)) {
                                        e97Var3.a = 0;
                                        e97Var3.b = 0;
                                        e97Var3.c = 0;
                                        e97Var3.d = 0;
                                        e97Var3.l = false;
                                        e97Var3.k = false;
                                        e97Var3.m = qd2Var5;
                                        arrayList3.add(currentMessagesGroup);
                                    }
                                    e97Var3.k = qd2Var5.J2();
                                    e97Var3.l = qd2Var5.I2();
                                    int x3 = (int) (qd2Var5.getX() + qd2Var5.getBackgroundDrawableLeft());
                                    int x4 = (int) (qd2Var5.getX() + qd2Var5.getBackgroundDrawableRight());
                                    int y3 = (int) (qd2Var5.getY() + qd2Var5.getPaddingTop() + qd2Var5.getBackgroundDrawableTop());
                                    int y4 = (int) (qd2Var5.getY() + qd2Var5.getPaddingTop() + qd2Var5.getBackgroundDrawableBottom());
                                    if ((qd2Var5.getCurrentPosition().l & 4) == 0) {
                                        y3 -= ul.M(10.0f);
                                    }
                                    if ((qd2Var5.getCurrentPosition().l & 8) == 0) {
                                        y4 += ul.M(10.0f);
                                    }
                                    if (qd2Var5.Oa) {
                                        e97Var3.m = qd2Var5;
                                    }
                                    int i22 = e97Var3.b;
                                    if (i22 == 0 || y3 < i22) {
                                        e97Var3.b = y3;
                                    }
                                    int i23 = e97Var3.d;
                                    if (i23 == 0 || y4 > i23) {
                                        e97Var3.d = y4;
                                    }
                                    int i24 = e97Var3.a;
                                    if (i24 == 0 || x3 < i24) {
                                        e97Var3.a = x3;
                                    }
                                    int i25 = e97Var3.c;
                                    if (i25 == 0 || x4 > i25) {
                                        e97Var3.c = x4;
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
                    e97 e97Var4 = ((f97) arrayList2.get(i26)).m;
                    float T12 = e97Var4.m.T1(true);
                    float f11 = e97Var4.a + T12 + e97Var4.e;
                    float f12 = e97Var4.b + e97Var4.f;
                    float f13 = e97Var4.c + T12 + e97Var4.g;
                    float f14 = e97Var4.d + e97Var4.h;
                    if (f12 < (-ul.M(20.0f))) {
                        f12 = -ul.M(20.0f);
                    }
                    if (f14 > ul.M(20.0f) + gb7Var4.getMeasuredHeight()) {
                        f14 = ul.M(20.0f) + gb7Var4.getMeasuredHeight();
                    }
                    float f15 = f14;
                    kb7 kb7Var4 = kb7Var3;
                    kb7Var4.h(f11, f12, f13, f15, canvas);
                    kb7Var3 = kb7Var4;
                    e97Var4.m = null;
                }
            } else {
                arrayList2 = arrayList7;
            }
            i19++;
            arrayList7 = arrayList2;
        }
        canvas.save();
        float d = this.h3.d(canScrollVertically(-1));
        float d2 = this.i3.d(canScrollVertically(1));
        RectF rectF2 = ul.P;
        rectF2.set(f10, getScrollY(), getWidth(), ul.M(14.0f) + getScrollY());
        uo3 uo3Var = this.j3;
        uo3Var.r(canvas, rectF2, 1, d);
        rectF2.set(f10, (getHeight() + getScrollY()) - ul.M(14.0f), getWidth(), getHeight() + getScrollY());
        uo3Var.r(canvas, rectF2, i18, d2);
        canvas.restore();
        canvas.restore();
        canvas.restore();
    }

    @Override // ce9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        qd2 qd2Var;
        kb7 kb7Var = this.k3;
        if (kb7Var.w && ((view == (qd2Var = kb7Var.Q) && qd2Var != null && qd2Var.getCurrentPosition() == null) || view == kb7Var.X)) {
            return false;
        }
        if (!(view instanceof qd2)) {
            return true;
        }
        qd2 qd2Var2 = (qd2) view;
        qd2Var2.setInvalidatesParent(true);
        qd2Var2.R0(canvas);
        canvas.save();
        canvas.translate(qd2Var2.getX(), qd2Var2.getY());
        canvas.scale(qd2Var2.getScaleX(), qd2Var2.getScaleY(), qd2Var2.getPivotX(), qd2Var2.getPivotY());
        if (qd2Var2.K0() && qd2Var2.getCurrentPosition() == null) {
            canvas.save();
            canvas.translate(0.0f, qd2Var2.getPaddingTop());
            qd2Var2.L0(canvas, true, false);
            canvas.restore();
        }
        canvas.restore();
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.save();
        canvas.translate(qd2Var2.getX(), qd2Var2.getY() + qd2Var2.getPaddingTop());
        canvas.scale(qd2Var2.getScaleX(), qd2Var2.getScaleY(), qd2Var2.getPivotX(), qd2Var2.getPivotY());
        if (qd2Var2.getCurrentPosition() != null && (((qd2Var2.getCurrentPosition().l & qd2Var2.F()) != 0 && (qd2Var2.getCurrentPosition().l & 1) != 0) || (qd2Var2.getCurrentMessagesGroup() != null && qd2Var2.getCurrentMessagesGroup().i))) {
            qd2Var2.P0(qd2Var2.getAlpha(), canvas, false);
        }
        if (qd2Var2.getCurrentPosition() != null && (((qd2Var2.getCurrentPosition().l & 8) != 0 && (qd2Var2.getCurrentPosition().l & 1) != 0) || (qd2Var2.getCurrentMessagesGroup() != null && qd2Var2.getCurrentMessagesGroup().i))) {
            qd2Var2.p1(canvas, qd2Var2.getAlpha(), null);
            qd2Var2.U0(canvas, qd2Var2.getAlpha());
        }
        if (qd2Var2.getCurrentPosition() != null) {
            qd2Var2.g1(canvas, qd2Var2.getAlpha());
        }
        if (qd2Var2.getCurrentPosition() == null || qd2Var2.getCurrentPosition().h) {
            qd2Var2.z1(qd2Var2.getAlpha(), canvas, true);
        }
        qd2Var2.h1(canvas);
        qd2Var2.getTransitionParams().d();
        canvas.restore();
        qd2Var2.setInvalidatesParent(false);
        return drawChild;
    }

    @Override // ce9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getTop() != 0 && (childAt instanceof jb7)) {
                jb7 jb7Var = (jb7) childAt;
                jb7Var.Nd = childAt.getTop();
                jb7Var.Od = childAt.getBottom();
                jb7Var.Pd = jb7Var.getMessageObject().f1();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // ce9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        kb7 kb7Var = this.k3;
        int M = ul.M(kb7Var.N.isEmpty() ? -6.0f : 48.0f);
        ViewGroup viewGroup = kb7Var.Z;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, ((ul.q.y - (M + (viewGroup == null ? 0 : viewGroup.getMeasuredHeight()))) - ul.M(8.0f)) - kb7Var.d.b), TLObject.FLAG_31));
        int max = Math.max(ul.M(12.0f) + (kb7Var.p0 ? kb7Var.Y : kb7Var.W.l()), -((ul.M(7.0f) + kb7Var.r0[0]) - getMeasuredWidth()));
        float max2 = Math.max(1, getMeasuredWidth() - max) / Math.max(1, ((getMeasuredWidth() - max) - ul.M(8.0f)) + Math.max(0, kb7Var.O - ((getMeasuredWidth() - max) - ul.M((kb7Var.P.i() ? 0 : 40) + 8))));
        setPivotX(getMeasuredWidth());
        setPivotY(getMeasuredHeight());
        setScaleX(max2);
        setScaleY(max2);
    }
}
