// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class rj7 extends oo9 {
    public final ArrayList i3;
    public final go j3;
    public final go k3;
    public final t63 l3;
    public final /* synthetic */ vj7 m3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rj7(vj7 vj7Var, Context context, krd krdVar) {
        super(context, krdVar);
        this.m3 = vj7Var;
        this.i3 = new ArrayList(10);
        d93 d93Var = d93.h;
        this.j3 = new go(this, 0L, 360L, d93Var);
        this.k3 = new go(this, 0L, 360L, d93Var);
        this.l3 = new t63((byte) 13);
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
    @Override // oo9, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList;
        int i;
        ArrayList arrayList2;
        ArrayList arrayList3;
        qh7 currentMessagesGroup;
        int i2;
        float f;
        ArrayList arrayList4;
        qh7 qh7Var;
        rj7 rj7Var;
        rj7 rj7Var2;
        ArrayList arrayList5;
        vj7 vj7Var;
        int i3;
        qh7 currentMessagesGroup2;
        int x;
        int x2;
        int y;
        int y2;
        int i4;
        int i5;
        int i6;
        int i7;
        qh7 currentMessagesGroup3;
        vj7 vj7Var2 = this.m3;
        qj7 qj7Var = vj7Var2.J;
        int measuredHeight = qj7Var.getMeasuredHeight();
        rj7 rj7Var3 = vj7Var2.N;
        int childCount = rj7Var3.getChildCount();
        boolean z = false;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = rj7Var3.getChildAt(i8);
            if (childAt instanceof wf2) {
                wf2 wf2Var = (wf2) childAt;
                RectF rectF = ipe.h;
                ipe.c(wf2Var, qj7Var, rectF);
                float f2 = rectF.top;
                int i9 = (int) f2;
                childAt.getMeasuredHeight();
                int i10 = i9 >= 0 ? 0 : -i9;
                int measuredHeight2 = childAt.getMeasuredHeight();
                if (measuredHeight2 > measuredHeight) {
                    measuredHeight2 = i10 + measuredHeight;
                }
                wf2Var.U3(i10, measuredHeight2 - i10, measuredHeight, f2, f2, qj7Var.getMeasuredWidth(), qj7Var.getMeasuredHeight(), 0, 0, 0);
            }
        }
        boolean z2 = true;
        canvas.saveLayerAlpha(0.0f, getScrollY() + 1, getWidth(), (getHeight() + getScrollY()) - 1, e38.d4, 31);
        Canvas canvas2 = canvas;
        canvas2.save();
        int childCount2 = getChildCount();
        qh7 qh7Var2 = null;
        for (int i11 = 0; i11 < childCount2; i11++) {
            View childAt2 = getChildAt(i11);
            if ((childAt2 instanceof wf2) && ((currentMessagesGroup3 = ((wf2) childAt2).getCurrentMessagesGroup()) == null || currentMessagesGroup3 != qh7Var2)) {
                qh7Var2 = currentMessagesGroup3;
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
            if (i12 != 2 || rj7Var3.Z1) {
                int i14 = z ? 1 : 0;
                ?? r9 = z;
                while (i14 < childCount2) {
                    View childAt3 = rj7Var3.getChildAt(i14);
                    if (childAt3 instanceof wf2) {
                        wf2 wf2Var2 = (wf2) childAt3;
                        if (childAt3.getY() <= rj7Var3.getHeight() && childAt3.getY() + childAt3.getHeight() >= 0.0f && (currentMessagesGroup2 = wf2Var2.getCurrentMessagesGroup()) != null) {
                            ph7 ph7Var = currentMessagesGroup2.m;
                            if ((i12 != 0 || currentMessagesGroup2.d.size() != z2) && ((i12 != z2 || ph7Var.i) && ((i12 != 0 || !wf2Var2.getMessageObject().Z) && (i12 != z2 || wf2Var2.getMessageObject().Z)))) {
                                boolean z3 = wf2Var2.Ya;
                                if (i12 == i13) {
                                    if (!z3) {
                                    }
                                    if (!arrayList.contains(currentMessagesGroup2)) {
                                        ph7Var.a = r9;
                                        ph7Var.b = r9;
                                        ph7Var.c = r9;
                                        ph7Var.d = r9;
                                        ph7Var.l = r9;
                                        ph7Var.k = r9;
                                        ph7Var.m = wf2Var2;
                                        arrayList.add(currentMessagesGroup2);
                                    }
                                    ph7Var.k = wf2Var2.W2();
                                    ph7Var.l = wf2Var2.V2();
                                    x = (int) (wf2Var2.getX() + wf2Var2.getBackgroundDrawableLeft());
                                    x2 = (int) (wf2Var2.getX() + wf2Var2.getBackgroundDrawableRight());
                                    y = (int) (wf2Var2.getY() + wf2Var2.getPaddingTop() + wf2Var2.getBackgroundDrawableTop());
                                    y2 = (int) (wf2Var2.getY() + wf2Var2.getPaddingTop() + wf2Var2.getBackgroundDrawableBottom());
                                    if ((wf2Var2.getCurrentPosition().l & 4) == 0) {
                                        y -= an.M(10.0f);
                                    }
                                    if ((wf2Var2.getCurrentPosition().l & 8) == 0) {
                                        y2 += an.M(10.0f);
                                    }
                                    if (wf2Var2.Ya) {
                                        ph7Var.m = wf2Var2;
                                    }
                                    i4 = ph7Var.b;
                                    if (i4 != 0 || y < i4) {
                                        ph7Var.b = y;
                                    }
                                    i5 = ph7Var.d;
                                    if (i5 != 0 || y2 > i5) {
                                        ph7Var.d = y2;
                                    }
                                    i6 = ph7Var.a;
                                    if (i6 != 0 || x < i6) {
                                        ph7Var.a = x;
                                    }
                                    i7 = ph7Var.c;
                                    if (i7 != 0 || x2 > i7) {
                                        ph7Var.c = x2;
                                    }
                                } else {
                                    if (z3) {
                                    }
                                    if (!arrayList.contains(currentMessagesGroup2)) {
                                    }
                                    ph7Var.k = wf2Var2.W2();
                                    ph7Var.l = wf2Var2.V2();
                                    x = (int) (wf2Var2.getX() + wf2Var2.getBackgroundDrawableLeft());
                                    x2 = (int) (wf2Var2.getX() + wf2Var2.getBackgroundDrawableRight());
                                    y = (int) (wf2Var2.getY() + wf2Var2.getPaddingTop() + wf2Var2.getBackgroundDrawableTop());
                                    y2 = (int) (wf2Var2.getY() + wf2Var2.getPaddingTop() + wf2Var2.getBackgroundDrawableBottom());
                                    if ((wf2Var2.getCurrentPosition().l & 4) == 0) {
                                    }
                                    if ((wf2Var2.getCurrentPosition().l & 8) == 0) {
                                    }
                                    if (wf2Var2.Ya) {
                                    }
                                    i4 = ph7Var.b;
                                    if (i4 != 0) {
                                    }
                                    ph7Var.b = y;
                                    i5 = ph7Var.d;
                                    if (i5 != 0) {
                                    }
                                    ph7Var.d = y2;
                                    i6 = ph7Var.a;
                                    if (i6 != 0) {
                                    }
                                    ph7Var.a = x;
                                    i7 = ph7Var.c;
                                    if (i7 != 0) {
                                    }
                                    ph7Var.c = x2;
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
                    qh7 qh7Var3 = (qh7) arrayList6.get(i15);
                    if (qh7Var3 == null) {
                        arrayList5 = arrayList6;
                        rj7Var2 = rj7Var3;
                        vj7Var = vj7Var2;
                        i3 = i15;
                    } else {
                        ph7 ph7Var2 = qh7Var3.m;
                        float Y1 = ph7Var2.m.Y1(z2);
                        float f3 = ph7Var2.a + Y1 + ph7Var2.e;
                        float f4 = ph7Var2.b + ph7Var2.f;
                        float f5 = ph7Var2.g + ph7Var2.c + Y1;
                        float f6 = ph7Var2.d + ph7Var2.h;
                        if (f4 < (-an.M(20.0f))) {
                            f4 = -an.M(20.0f);
                        }
                        if (f6 > an.M(20.0f) + rj7Var3.getMeasuredHeight()) {
                            f6 = an.M(20.0f) + rj7Var3.getMeasuredHeight();
                        }
                        boolean z4 = (ph7Var2.m.getScaleX() == 1.0f && ph7Var2.m.getScaleY() == 1.0f) ? false : z2;
                        if (z4) {
                            canvas2.save();
                            arrayList4 = arrayList6;
                            qh7Var = qh7Var3;
                            rj7Var = rj7Var3;
                            canvas2.scale(ph7Var2.m.getScaleX(), ph7Var2.m.getScaleY(), xr1.x(f5, f3, 2.0f, f3), xr1.x(f6, f4, 2.0f, f4));
                        } else {
                            arrayList4 = arrayList6;
                            qh7Var = qh7Var3;
                            rj7Var = rj7Var3;
                        }
                        float f7 = f4;
                        float f8 = f6;
                        rj7Var2 = rj7Var;
                        arrayList5 = arrayList4;
                        vj7Var = vj7Var2;
                        qh7 qh7Var4 = qh7Var;
                        i3 = i15;
                        ph7Var2.m.L0(canvas, (int) f3, (int) f4, (int) f5, (int) f6, ph7Var2.k, ph7Var2.l, false, 0);
                        ph7Var2.m = null;
                        ph7Var2.o = qh7Var4.c;
                        if (z4) {
                            canvas.restore();
                            for (int i16 = 0; i16 < childCount2; i16++) {
                                View childAt4 = rj7Var2.getChildAt(i16);
                                if (childAt4 instanceof wf2) {
                                    wf2 wf2Var3 = (wf2) childAt4;
                                    if (wf2Var3.getCurrentMessagesGroup() == qh7Var4) {
                                        int left = wf2Var3.getLeft();
                                        int top = wf2Var3.getTop();
                                        childAt4.setPivotX(((f5 - f3) / 2.0f) + (f3 - left));
                                        childAt4.setPivotY(((f8 - f7) / 2.0f) + (f7 - top));
                                    }
                                }
                            }
                        }
                    }
                    i15 = i3 + 1;
                    canvas2 = canvas;
                    rj7Var3 = rj7Var2;
                    vj7Var2 = vj7Var;
                    arrayList6 = arrayList5;
                    z2 = true;
                }
            }
            i12++;
            canvas2 = canvas;
            rj7Var3 = rj7Var3;
            vj7Var2 = vj7Var2;
            z = false;
            z2 = true;
        }
        ArrayList arrayList7 = arrayList;
        rj7 rj7Var4 = rj7Var3;
        vj7 vj7Var3 = vj7Var2;
        float f9 = 0.0f;
        super.dispatchDraw(canvas);
        int childCount3 = getChildCount();
        qh7 qh7Var5 = null;
        int i17 = 0;
        while (i17 < childCount3) {
            View childAt5 = getChildAt(i17);
            if (childAt5 instanceof wf2) {
                wf2 wf2Var4 = (wf2) childAt5;
                qh7 currentMessagesGroup4 = wf2Var4.getCurrentMessagesGroup();
                if (currentMessagesGroup4 == null) {
                    i2 = i;
                    f = f9;
                    vj7Var3.h(wf2Var4.getBoundsLeft(), wf2Var4.getY(), wf2Var4.getBoundsRight(), wf2Var4.getY() + wf2Var4.getHeight(), canvas);
                } else if (currentMessagesGroup4 != qh7Var5) {
                    i2 = i;
                    f = f9;
                }
                qh7Var5 = currentMessagesGroup4;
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
            if (i19 != 2 || rj7Var4.Z1) {
                int i20 = 0;
                while (i20 < childCount3) {
                    View childAt6 = rj7Var4.getChildAt(i20);
                    if (childAt6 instanceof wf2) {
                        wf2 wf2Var5 = (wf2) childAt6;
                        if (childAt6.getY() <= rj7Var4.getHeight() && childAt6.getY() + childAt6.getHeight() >= f10 && (currentMessagesGroup = wf2Var5.getCurrentMessagesGroup()) != null) {
                            ph7 ph7Var3 = currentMessagesGroup.m;
                            int i21 = i19 == 0 ? 1 : 1;
                            if ((i19 != i21 || ph7Var3.i) && ((i19 != 0 || !wf2Var5.getMessageObject().Z) && (i19 != 1 || wf2Var5.getMessageObject().Z))) {
                                boolean z5 = wf2Var5.Ya;
                                if (i19 != 2 ? !z5 : z5) {
                                    arrayList3 = arrayList7;
                                    if (!arrayList3.contains(currentMessagesGroup)) {
                                        ph7Var3.a = 0;
                                        ph7Var3.b = 0;
                                        ph7Var3.c = 0;
                                        ph7Var3.d = 0;
                                        ph7Var3.l = false;
                                        ph7Var3.k = false;
                                        ph7Var3.m = wf2Var5;
                                        arrayList3.add(currentMessagesGroup);
                                    }
                                    ph7Var3.k = wf2Var5.W2();
                                    ph7Var3.l = wf2Var5.V2();
                                    int x3 = (int) (wf2Var5.getX() + wf2Var5.getBackgroundDrawableLeft());
                                    int x4 = (int) (wf2Var5.getX() + wf2Var5.getBackgroundDrawableRight());
                                    int y3 = (int) (wf2Var5.getY() + wf2Var5.getPaddingTop() + wf2Var5.getBackgroundDrawableTop());
                                    int y4 = (int) (wf2Var5.getY() + wf2Var5.getPaddingTop() + wf2Var5.getBackgroundDrawableBottom());
                                    if ((wf2Var5.getCurrentPosition().l & 4) == 0) {
                                        y3 -= an.M(10.0f);
                                    }
                                    if ((wf2Var5.getCurrentPosition().l & 8) == 0) {
                                        y4 += an.M(10.0f);
                                    }
                                    if (wf2Var5.Ya) {
                                        ph7Var3.m = wf2Var5;
                                    }
                                    int i22 = ph7Var3.b;
                                    if (i22 == 0 || y3 < i22) {
                                        ph7Var3.b = y3;
                                    }
                                    int i23 = ph7Var3.d;
                                    if (i23 == 0 || y4 > i23) {
                                        ph7Var3.d = y4;
                                    }
                                    int i24 = ph7Var3.a;
                                    if (i24 == 0 || x3 < i24) {
                                        ph7Var3.a = x3;
                                    }
                                    int i25 = ph7Var3.c;
                                    if (i25 == 0 || x4 > i25) {
                                        ph7Var3.c = x4;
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
                    ph7 ph7Var4 = ((qh7) arrayList2.get(i26)).m;
                    float Y12 = ph7Var4.m.Y1(true);
                    float f11 = ph7Var4.a + Y12 + ph7Var4.e;
                    float f12 = ph7Var4.b + ph7Var4.f;
                    float f13 = ph7Var4.c + Y12 + ph7Var4.g;
                    float f14 = ph7Var4.d + ph7Var4.h;
                    if (f12 < (-an.M(20.0f))) {
                        f12 = -an.M(20.0f);
                    }
                    if (f14 > an.M(20.0f) + rj7Var4.getMeasuredHeight()) {
                        f14 = an.M(20.0f) + rj7Var4.getMeasuredHeight();
                    }
                    float f15 = f14;
                    vj7 vj7Var4 = vj7Var3;
                    vj7Var4.h(f11, f12, f13, f15, canvas);
                    vj7Var3 = vj7Var4;
                    ph7Var4.m = null;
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
        t63 t63Var = this.l3;
        t63Var.l(canvas, rectF2, 1, e);
        rectF2.set(f10, (getHeight() + getScrollY()) - an.M(14.0f), getWidth(), getHeight() + getScrollY());
        t63Var.l(canvas, rectF2, i18, e2);
        canvas.restore();
        canvas.restore();
        canvas.restore();
    }

    @Override // oo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        wf2 wf2Var;
        vj7 vj7Var = this.m3;
        if (vj7Var.w && ((view == (wf2Var = vj7Var.T) && wf2Var != null && wf2Var.getCurrentPosition() == null) || view == vj7Var.a0)) {
            return false;
        }
        if (!(view instanceof wf2)) {
            return true;
        }
        wf2 wf2Var2 = (wf2) view;
        wf2Var2.setInvalidatesParent(true);
        wf2Var2.T0(canvas);
        canvas.save();
        canvas.translate(wf2Var2.getX(), wf2Var2.getY());
        canvas.scale(wf2Var2.getScaleX(), wf2Var2.getScaleY(), wf2Var2.getPivotX(), wf2Var2.getPivotY());
        if (wf2Var2.M0() && wf2Var2.getCurrentPosition() == null) {
            canvas.save();
            canvas.translate(0.0f, wf2Var2.getPaddingTop());
            wf2Var2.N0(canvas, true, false);
            canvas.restore();
        }
        canvas.restore();
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.save();
        canvas.translate(wf2Var2.getX(), wf2Var2.getY() + wf2Var2.getPaddingTop());
        canvas.scale(wf2Var2.getScaleX(), wf2Var2.getScaleY(), wf2Var2.getPivotX(), wf2Var2.getPivotY());
        if (wf2Var2.getCurrentPosition() != null && (((wf2Var2.getCurrentPosition().l & wf2Var2.x()) != 0 && (wf2Var2.getCurrentPosition().l & 1) != 0) || (wf2Var2.getCurrentMessagesGroup() != null && wf2Var2.getCurrentMessagesGroup().i))) {
            wf2Var2.R0(wf2Var2.getAlpha(), canvas, false);
        }
        if (wf2Var2.getCurrentPosition() != null && (((wf2Var2.getCurrentPosition().l & 8) != 0 && (wf2Var2.getCurrentPosition().l & 1) != 0) || (wf2Var2.getCurrentMessagesGroup() != null && wf2Var2.getCurrentMessagesGroup().i))) {
            wf2Var2.s1(canvas, wf2Var2.getAlpha(), null);
            wf2Var2.W0(canvas, wf2Var2.getAlpha());
        }
        if (wf2Var2.getCurrentPosition() != null) {
            wf2Var2.j1(canvas, wf2Var2.getAlpha());
        }
        if (wf2Var2.getCurrentPosition() == null || wf2Var2.getCurrentPosition().h) {
            wf2Var2.C1(wf2Var2.getAlpha(), canvas, true);
        }
        wf2Var2.k1(canvas);
        wf2Var2.getTransitionParams().d();
        canvas.restore();
        wf2Var2.setInvalidatesParent(false);
        return drawChild;
    }

    @Override // oo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getTop() != 0 && (childAt instanceof uj7)) {
                uj7 uj7Var = (uj7) childAt;
                uj7Var.Ke = childAt.getTop();
                uj7Var.Le = childAt.getBottom();
                uj7Var.Me = uj7Var.getMessageObject().i1();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // oo9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        vj7 vj7Var = this.m3;
        int M = an.M(vj7Var.Q.isEmpty() ? -6.0f : 48.0f);
        ViewGroup viewGroup = vj7Var.c0;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, ((an.q.y - (M + (viewGroup == null ? 0 : viewGroup.getMeasuredHeight()))) - an.M(8.0f)) - vj7Var.d.b), TLObject.FLAG_31));
        int max = Math.max(an.M(12.0f) + (vj7Var.s0 ? vj7Var.b0 : vj7Var.Z.l()), -((an.M(7.0f) + vj7Var.u0[0]) - getMeasuredWidth()));
        float max2 = Math.max(1, getMeasuredWidth() - max) / Math.max(1, ((getMeasuredWidth() - max) - an.M(8.0f)) + Math.max(0, vj7Var.R - ((getMeasuredWidth() - max) - an.M((vj7Var.S.i() ? 0 : 40) + 8))));
        setPivotX(getMeasuredWidth());
        setPivotY(getMeasuredHeight());
        setScaleX(max2);
        setScaleY(max2);
    }
}
