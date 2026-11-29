// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class n87 extends u99 {
    public final ArrayList f3;
    public final mn g3;
    public final mn h3;
    public final wn3 i3;
    public final /* synthetic */ r87 j3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n87(r87 r87Var, Context context, wqb wqbVar) {
        super(context, wqbVar);
        this.j3 = r87Var;
        this.f3 = new ArrayList(10);
        r53 r53Var = r53.h;
        this.g3 = new mn(this, 0L, 360L, r53Var);
        this.h3 = new mn(this, 0L, 360L, r53Var);
        this.i3 = new wn3((byte) 8);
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
    @Override // u99, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList;
        int i;
        ArrayList arrayList2;
        ArrayList arrayList3;
        n67 currentMessagesGroup;
        int i2;
        float f;
        ArrayList arrayList4;
        n67 n67Var;
        n87 n87Var;
        n87 n87Var2;
        ArrayList arrayList5;
        r87 r87Var;
        int i3;
        n67 currentMessagesGroup2;
        int x;
        int x2;
        int y;
        int y2;
        int i4;
        int i5;
        int i6;
        int i7;
        n67 currentMessagesGroup3;
        r87 r87Var2 = this.j3;
        m87 m87Var = r87Var2.G;
        int measuredHeight = m87Var.getMeasuredHeight();
        n87 n87Var3 = r87Var2.K;
        int childCount = n87Var3.getChildCount();
        boolean z = false;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = n87Var3.getChildAt(i8);
            if (childAt instanceof bd2) {
                bd2 bd2Var = (bd2) childAt;
                RectF rectF = amc.h;
                amc.c(bd2Var, m87Var, rectF);
                float f2 = rectF.top;
                int i9 = (int) f2;
                childAt.getMeasuredHeight();
                int i10 = i9 >= 0 ? 0 : -i9;
                int measuredHeight2 = childAt.getMeasuredHeight();
                if (measuredHeight2 > measuredHeight) {
                    measuredHeight2 = i10 + measuredHeight;
                }
                bd2Var.D3(i10, measuredHeight2 - i10, measuredHeight, f2, f2, m87Var.getMeasuredWidth(), m87Var.getMeasuredHeight(), 0, 0, 0);
            }
        }
        boolean z2 = true;
        canvas.saveLayerAlpha(0.0f, getScrollY() + 1, getWidth(), (getHeight() + getScrollY()) - 1, op7.d4, 31);
        Canvas canvas2 = canvas;
        canvas2.save();
        int childCount2 = getChildCount();
        n67 n67Var2 = null;
        for (int i11 = 0; i11 < childCount2; i11++) {
            View childAt2 = getChildAt(i11);
            if ((childAt2 instanceof bd2) && ((currentMessagesGroup3 = ((bd2) childAt2).getCurrentMessagesGroup()) == null || currentMessagesGroup3 != n67Var2)) {
                n67Var2 = currentMessagesGroup3;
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
            if (i12 != 2 || n87Var3.W1) {
                int i14 = z ? 1 : 0;
                ?? r9 = z;
                while (i14 < childCount2) {
                    View childAt3 = n87Var3.getChildAt(i14);
                    if (childAt3 instanceof bd2) {
                        bd2 bd2Var2 = (bd2) childAt3;
                        if (childAt3.getY() <= n87Var3.getHeight() && childAt3.getY() + childAt3.getHeight() >= 0.0f && (currentMessagesGroup2 = bd2Var2.getCurrentMessagesGroup()) != null) {
                            m67 m67Var = currentMessagesGroup2.m;
                            if ((i12 != 0 || currentMessagesGroup2.d.size() != z2) && ((i12 != z2 || m67Var.i) && ((i12 != 0 || !bd2Var2.getMessageObject().Z) && (i12 != z2 || bd2Var2.getMessageObject().Z)))) {
                                boolean z3 = bd2Var2.Ma;
                                if (i12 == i13) {
                                    if (!z3) {
                                    }
                                    if (!arrayList.contains(currentMessagesGroup2)) {
                                        m67Var.a = r9;
                                        m67Var.b = r9;
                                        m67Var.c = r9;
                                        m67Var.d = r9;
                                        m67Var.l = r9;
                                        m67Var.k = r9;
                                        m67Var.m = bd2Var2;
                                        arrayList.add(currentMessagesGroup2);
                                    }
                                    m67Var.k = bd2Var2.L2();
                                    m67Var.l = bd2Var2.K2();
                                    x = (int) (bd2Var2.getX() + bd2Var2.getBackgroundDrawableLeft());
                                    x2 = (int) (bd2Var2.getX() + bd2Var2.getBackgroundDrawableRight());
                                    y = (int) (bd2Var2.getY() + bd2Var2.getPaddingTop() + bd2Var2.getBackgroundDrawableTop());
                                    y2 = (int) (bd2Var2.getY() + bd2Var2.getPaddingTop() + bd2Var2.getBackgroundDrawableBottom());
                                    if ((bd2Var2.getCurrentPosition().l & 4) == 0) {
                                        y -= hm.L(10.0f);
                                    }
                                    if ((bd2Var2.getCurrentPosition().l & 8) == 0) {
                                        y2 += hm.L(10.0f);
                                    }
                                    if (bd2Var2.Ma) {
                                        m67Var.m = bd2Var2;
                                    }
                                    i4 = m67Var.b;
                                    if (i4 != 0 || y < i4) {
                                        m67Var.b = y;
                                    }
                                    i5 = m67Var.d;
                                    if (i5 != 0 || y2 > i5) {
                                        m67Var.d = y2;
                                    }
                                    i6 = m67Var.a;
                                    if (i6 != 0 || x < i6) {
                                        m67Var.a = x;
                                    }
                                    i7 = m67Var.c;
                                    if (i7 != 0 || x2 > i7) {
                                        m67Var.c = x2;
                                    }
                                } else {
                                    if (z3) {
                                    }
                                    if (!arrayList.contains(currentMessagesGroup2)) {
                                    }
                                    m67Var.k = bd2Var2.L2();
                                    m67Var.l = bd2Var2.K2();
                                    x = (int) (bd2Var2.getX() + bd2Var2.getBackgroundDrawableLeft());
                                    x2 = (int) (bd2Var2.getX() + bd2Var2.getBackgroundDrawableRight());
                                    y = (int) (bd2Var2.getY() + bd2Var2.getPaddingTop() + bd2Var2.getBackgroundDrawableTop());
                                    y2 = (int) (bd2Var2.getY() + bd2Var2.getPaddingTop() + bd2Var2.getBackgroundDrawableBottom());
                                    if ((bd2Var2.getCurrentPosition().l & 4) == 0) {
                                    }
                                    if ((bd2Var2.getCurrentPosition().l & 8) == 0) {
                                    }
                                    if (bd2Var2.Ma) {
                                    }
                                    i4 = m67Var.b;
                                    if (i4 != 0) {
                                    }
                                    m67Var.b = y;
                                    i5 = m67Var.d;
                                    if (i5 != 0) {
                                    }
                                    m67Var.d = y2;
                                    i6 = m67Var.a;
                                    if (i6 != 0) {
                                    }
                                    m67Var.a = x;
                                    i7 = m67Var.c;
                                    if (i7 != 0) {
                                    }
                                    m67Var.c = x2;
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
                    n67 n67Var3 = (n67) arrayList6.get(i15);
                    if (n67Var3 == null) {
                        arrayList5 = arrayList6;
                        n87Var2 = n87Var3;
                        r87Var = r87Var2;
                        i3 = i15;
                    } else {
                        m67 m67Var2 = n67Var3.m;
                        float U1 = m67Var2.m.U1(z2);
                        float f3 = m67Var2.a + U1 + m67Var2.e;
                        float f4 = m67Var2.b + m67Var2.f;
                        float f5 = m67Var2.g + m67Var2.c + U1;
                        float f6 = m67Var2.d + m67Var2.h;
                        if (f4 < (-hm.L(20.0f))) {
                            f4 = -hm.L(20.0f);
                        }
                        if (f6 > hm.L(20.0f) + n87Var3.getMeasuredHeight()) {
                            f6 = hm.L(20.0f) + n87Var3.getMeasuredHeight();
                        }
                        boolean z4 = (m67Var2.m.getScaleX() == 1.0f && m67Var2.m.getScaleY() == 1.0f) ? false : z2;
                        if (z4) {
                            canvas2.save();
                            arrayList4 = arrayList6;
                            n67Var = n67Var3;
                            n87Var = n87Var3;
                            canvas2.scale(m67Var2.m.getScaleX(), m67Var2.m.getScaleY(), bq1.z(f5, f3, 2.0f, f3), bq1.z(f6, f4, 2.0f, f4));
                        } else {
                            arrayList4 = arrayList6;
                            n67Var = n67Var3;
                            n87Var = n87Var3;
                        }
                        float f7 = f4;
                        float f8 = f6;
                        n87Var2 = n87Var;
                        arrayList5 = arrayList4;
                        r87Var = r87Var2;
                        n67 n67Var4 = n67Var;
                        i3 = i15;
                        m67Var2.m.K0(canvas, (int) f3, (int) f4, (int) f5, (int) f6, m67Var2.k, m67Var2.l, false, 0);
                        m67Var2.m = null;
                        m67Var2.o = n67Var4.c;
                        if (z4) {
                            canvas.restore();
                            for (int i16 = 0; i16 < childCount2; i16++) {
                                View childAt4 = n87Var2.getChildAt(i16);
                                if (childAt4 instanceof bd2) {
                                    bd2 bd2Var3 = (bd2) childAt4;
                                    if (bd2Var3.getCurrentMessagesGroup() == n67Var4) {
                                        int left = bd2Var3.getLeft();
                                        int top = bd2Var3.getTop();
                                        childAt4.setPivotX(((f5 - f3) / 2.0f) + (f3 - left));
                                        childAt4.setPivotY(((f8 - f7) / 2.0f) + (f7 - top));
                                    }
                                }
                            }
                        }
                    }
                    i15 = i3 + 1;
                    canvas2 = canvas;
                    n87Var3 = n87Var2;
                    r87Var2 = r87Var;
                    arrayList6 = arrayList5;
                    z2 = true;
                }
            }
            i12++;
            canvas2 = canvas;
            n87Var3 = n87Var3;
            r87Var2 = r87Var2;
            z = false;
            z2 = true;
        }
        ArrayList arrayList7 = arrayList;
        n87 n87Var4 = n87Var3;
        r87 r87Var3 = r87Var2;
        float f9 = 0.0f;
        super.dispatchDraw(canvas);
        int childCount3 = getChildCount();
        n67 n67Var5 = null;
        int i17 = 0;
        while (i17 < childCount3) {
            View childAt5 = getChildAt(i17);
            if (childAt5 instanceof bd2) {
                bd2 bd2Var4 = (bd2) childAt5;
                n67 currentMessagesGroup4 = bd2Var4.getCurrentMessagesGroup();
                if (currentMessagesGroup4 == null) {
                    i2 = i;
                    f = f9;
                    r87Var3.h(bd2Var4.getBoundsLeft(), bd2Var4.getY(), bd2Var4.getBoundsRight(), bd2Var4.getY() + bd2Var4.getHeight(), canvas);
                } else if (currentMessagesGroup4 != n67Var5) {
                    i2 = i;
                    f = f9;
                }
                n67Var5 = currentMessagesGroup4;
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
            if (i19 != 2 || n87Var4.W1) {
                int i20 = 0;
                while (i20 < childCount3) {
                    View childAt6 = n87Var4.getChildAt(i20);
                    if (childAt6 instanceof bd2) {
                        bd2 bd2Var5 = (bd2) childAt6;
                        if (childAt6.getY() <= n87Var4.getHeight() && childAt6.getY() + childAt6.getHeight() >= f10 && (currentMessagesGroup = bd2Var5.getCurrentMessagesGroup()) != null) {
                            m67 m67Var3 = currentMessagesGroup.m;
                            int i21 = i19 == 0 ? 1 : 1;
                            if ((i19 != i21 || m67Var3.i) && ((i19 != 0 || !bd2Var5.getMessageObject().Z) && (i19 != 1 || bd2Var5.getMessageObject().Z))) {
                                boolean z5 = bd2Var5.Ma;
                                if (i19 != 2 ? !z5 : z5) {
                                    arrayList3 = arrayList7;
                                    if (!arrayList3.contains(currentMessagesGroup)) {
                                        m67Var3.a = 0;
                                        m67Var3.b = 0;
                                        m67Var3.c = 0;
                                        m67Var3.d = 0;
                                        m67Var3.l = false;
                                        m67Var3.k = false;
                                        m67Var3.m = bd2Var5;
                                        arrayList3.add(currentMessagesGroup);
                                    }
                                    m67Var3.k = bd2Var5.L2();
                                    m67Var3.l = bd2Var5.K2();
                                    int x3 = (int) (bd2Var5.getX() + bd2Var5.getBackgroundDrawableLeft());
                                    int x4 = (int) (bd2Var5.getX() + bd2Var5.getBackgroundDrawableRight());
                                    int y3 = (int) (bd2Var5.getY() + bd2Var5.getPaddingTop() + bd2Var5.getBackgroundDrawableTop());
                                    int y4 = (int) (bd2Var5.getY() + bd2Var5.getPaddingTop() + bd2Var5.getBackgroundDrawableBottom());
                                    if ((bd2Var5.getCurrentPosition().l & 4) == 0) {
                                        y3 -= hm.L(10.0f);
                                    }
                                    if ((bd2Var5.getCurrentPosition().l & 8) == 0) {
                                        y4 += hm.L(10.0f);
                                    }
                                    if (bd2Var5.Ma) {
                                        m67Var3.m = bd2Var5;
                                    }
                                    int i22 = m67Var3.b;
                                    if (i22 == 0 || y3 < i22) {
                                        m67Var3.b = y3;
                                    }
                                    int i23 = m67Var3.d;
                                    if (i23 == 0 || y4 > i23) {
                                        m67Var3.d = y4;
                                    }
                                    int i24 = m67Var3.a;
                                    if (i24 == 0 || x3 < i24) {
                                        m67Var3.a = x3;
                                    }
                                    int i25 = m67Var3.c;
                                    if (i25 == 0 || x4 > i25) {
                                        m67Var3.c = x4;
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
                    m67 m67Var4 = ((n67) arrayList2.get(i26)).m;
                    float U12 = m67Var4.m.U1(true);
                    float f11 = m67Var4.a + U12 + m67Var4.e;
                    float f12 = m67Var4.b + m67Var4.f;
                    float f13 = m67Var4.c + U12 + m67Var4.g;
                    float f14 = m67Var4.d + m67Var4.h;
                    if (f12 < (-hm.L(20.0f))) {
                        f12 = -hm.L(20.0f);
                    }
                    if (f14 > hm.L(20.0f) + n87Var4.getMeasuredHeight()) {
                        f14 = hm.L(20.0f) + n87Var4.getMeasuredHeight();
                    }
                    float f15 = f14;
                    r87 r87Var4 = r87Var3;
                    r87Var4.h(f11, f12, f13, f15, canvas);
                    r87Var3 = r87Var4;
                    m67Var4.m = null;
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
        RectF rectF2 = hm.P;
        rectF2.set(f10, getScrollY(), getWidth(), hm.L(14.0f) + getScrollY());
        wn3 wn3Var = this.i3;
        wn3Var.r(canvas, rectF2, 1, d);
        rectF2.set(f10, (getHeight() + getScrollY()) - hm.L(14.0f), getWidth(), getHeight() + getScrollY());
        wn3Var.r(canvas, rectF2, i18, d2);
        canvas.restore();
        canvas.restore();
        canvas.restore();
    }

    @Override // u99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        bd2 bd2Var;
        r87 r87Var = this.j3;
        if (r87Var.w && ((view == (bd2Var = r87Var.Q) && bd2Var != null && bd2Var.getCurrentPosition() == null) || view == r87Var.X)) {
            return false;
        }
        if (!(view instanceof bd2)) {
            return true;
        }
        bd2 bd2Var2 = (bd2) view;
        bd2Var2.setInvalidatesParent(true);
        bd2Var2.S0(canvas);
        canvas.save();
        canvas.translate(bd2Var2.getX(), bd2Var2.getY());
        canvas.scale(bd2Var2.getScaleX(), bd2Var2.getScaleY(), bd2Var2.getPivotX(), bd2Var2.getPivotY());
        if (bd2Var2.L0() && bd2Var2.getCurrentPosition() == null) {
            canvas.save();
            canvas.translate(0.0f, bd2Var2.getPaddingTop());
            bd2Var2.M0(canvas, true, false);
            canvas.restore();
        }
        canvas.restore();
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.save();
        canvas.translate(bd2Var2.getX(), bd2Var2.getY() + bd2Var2.getPaddingTop());
        canvas.scale(bd2Var2.getScaleX(), bd2Var2.getScaleY(), bd2Var2.getPivotX(), bd2Var2.getPivotY());
        if (bd2Var2.getCurrentPosition() != null && (((bd2Var2.getCurrentPosition().l & bd2Var2.F()) != 0 && (bd2Var2.getCurrentPosition().l & 1) != 0) || (bd2Var2.getCurrentMessagesGroup() != null && bd2Var2.getCurrentMessagesGroup().i))) {
            bd2Var2.Q0(bd2Var2.getAlpha(), canvas, false);
        }
        if (bd2Var2.getCurrentPosition() != null && (((bd2Var2.getCurrentPosition().l & 8) != 0 && (bd2Var2.getCurrentPosition().l & 1) != 0) || (bd2Var2.getCurrentMessagesGroup() != null && bd2Var2.getCurrentMessagesGroup().i))) {
            bd2Var2.q1(canvas, bd2Var2.getAlpha(), null);
            bd2Var2.V0(canvas, bd2Var2.getAlpha());
        }
        if (bd2Var2.getCurrentPosition() != null) {
            bd2Var2.h1(canvas, bd2Var2.getAlpha());
        }
        if (bd2Var2.getCurrentPosition() == null || bd2Var2.getCurrentPosition().h) {
            bd2Var2.A1(bd2Var2.getAlpha(), canvas, true);
        }
        bd2Var2.i1(canvas);
        bd2Var2.getTransitionParams().d();
        canvas.restore();
        bd2Var2.setInvalidatesParent(false);
        return drawChild;
    }

    @Override // u99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getTop() != 0 && (childAt instanceof q87)) {
                q87 q87Var = (q87) childAt;
                q87Var.Md = childAt.getTop();
                q87Var.Nd = childAt.getBottom();
                q87Var.Od = q87Var.getMessageObject().e1();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // u99, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        r87 r87Var = this.j3;
        int L = hm.L(r87Var.N.isEmpty() ? -6.0f : 48.0f);
        ViewGroup viewGroup = r87Var.Z;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, ((hm.q.y - (L + (viewGroup == null ? 0 : viewGroup.getMeasuredHeight()))) - hm.L(8.0f)) - r87Var.d.b), TLObject.FLAG_31));
        int max = Math.max(hm.L(12.0f) + (r87Var.p0 ? r87Var.Y : r87Var.W.l()), -((hm.L(7.0f) + r87Var.r0[0]) - getMeasuredWidth()));
        float max2 = Math.max(1, getMeasuredWidth() - max) / Math.max(1, ((getMeasuredWidth() - max) - hm.L(8.0f)) + Math.max(0, r87Var.O - ((getMeasuredWidth() - max) - hm.L((r87Var.P.i() ? 0 : 40) + 8))));
        setPivotX(getMeasuredWidth());
        setPivotY(getMeasuredHeight());
        setScaleX(max2);
        setScaleY(max2);
    }
}
