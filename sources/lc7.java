// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class lc7 extends hf9 {
    public final ArrayList g3;
    public final gn h3;
    public final gn i3;
    public final xo3 j3;
    public final /* synthetic */ pc7 k3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lc7(pc7 pc7Var, Context context, iwb iwbVar) {
        super(context, iwbVar);
        this.k3 = pc7Var;
        this.g3 = new ArrayList(10);
        t63 t63Var = t63.h;
        this.h3 = new gn(this, 0L, 360L, t63Var);
        this.i3 = new gn(this, 0L, 360L, t63Var);
        this.j3 = new xo3((byte) 8);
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
    @Override // hf9, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList;
        int i;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ka7 currentMessagesGroup;
        int i2;
        float f;
        ArrayList arrayList4;
        ka7 ka7Var;
        lc7 lc7Var;
        lc7 lc7Var2;
        ArrayList arrayList5;
        pc7 pc7Var;
        int i3;
        ka7 currentMessagesGroup2;
        int x;
        int x2;
        int y;
        int y2;
        int i4;
        int i5;
        int i6;
        int i7;
        ka7 currentMessagesGroup3;
        pc7 pc7Var2 = this.k3;
        kc7 kc7Var = pc7Var2.G;
        int measuredHeight = kc7Var.getMeasuredHeight();
        lc7 lc7Var3 = pc7Var2.K;
        int childCount = lc7Var3.getChildCount();
        boolean z = false;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = lc7Var3.getChildAt(i8);
            if (childAt instanceof vd2) {
                vd2 vd2Var = (vd2) childAt;
                RectF rectF = prc.h;
                prc.c(vd2Var, kc7Var, rectF);
                float f2 = rectF.top;
                int i9 = (int) f2;
                childAt.getMeasuredHeight();
                int i10 = i9 >= 0 ? 0 : -i9;
                int measuredHeight2 = childAt.getMeasuredHeight();
                if (measuredHeight2 > measuredHeight) {
                    measuredHeight2 = i10 + measuredHeight;
                }
                vd2Var.B3(i10, measuredHeight2 - i10, measuredHeight, f2, f2, kc7Var.getMeasuredWidth(), kc7Var.getMeasuredHeight(), 0, 0, 0);
            }
        }
        boolean z2 = true;
        canvas.saveLayerAlpha(0.0f, getScrollY() + 1, getWidth(), (getHeight() + getScrollY()) - 1, dv7.d4, 31);
        Canvas canvas2 = canvas;
        canvas2.save();
        int childCount2 = getChildCount();
        ka7 ka7Var2 = null;
        for (int i11 = 0; i11 < childCount2; i11++) {
            View childAt2 = getChildAt(i11);
            if ((childAt2 instanceof vd2) && ((currentMessagesGroup3 = ((vd2) childAt2).getCurrentMessagesGroup()) == null || currentMessagesGroup3 != ka7Var2)) {
                ka7Var2 = currentMessagesGroup3;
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
            if (i12 != 2 || lc7Var3.W1) {
                int i14 = z ? 1 : 0;
                ?? r9 = z;
                while (i14 < childCount2) {
                    View childAt3 = lc7Var3.getChildAt(i14);
                    if (childAt3 instanceof vd2) {
                        vd2 vd2Var2 = (vd2) childAt3;
                        if (childAt3.getY() <= lc7Var3.getHeight() && childAt3.getY() + childAt3.getHeight() >= 0.0f && (currentMessagesGroup2 = vd2Var2.getCurrentMessagesGroup()) != null) {
                            ja7 ja7Var = currentMessagesGroup2.m;
                            if ((i12 != 0 || currentMessagesGroup2.d.size() != z2) && ((i12 != z2 || ja7Var.i) && ((i12 != 0 || !vd2Var2.getMessageObject().Z) && (i12 != z2 || vd2Var2.getMessageObject().Z)))) {
                                boolean z3 = vd2Var2.Oa;
                                if (i12 == i13) {
                                    if (!z3) {
                                    }
                                    if (!arrayList.contains(currentMessagesGroup2)) {
                                        ja7Var.a = r9;
                                        ja7Var.b = r9;
                                        ja7Var.c = r9;
                                        ja7Var.d = r9;
                                        ja7Var.l = r9;
                                        ja7Var.k = r9;
                                        ja7Var.m = vd2Var2;
                                        arrayList.add(currentMessagesGroup2);
                                    }
                                    ja7Var.k = vd2Var2.J2();
                                    ja7Var.l = vd2Var2.I2();
                                    x = (int) (vd2Var2.getX() + vd2Var2.getBackgroundDrawableLeft());
                                    x2 = (int) (vd2Var2.getX() + vd2Var2.getBackgroundDrawableRight());
                                    y = (int) (vd2Var2.getY() + vd2Var2.getPaddingTop() + vd2Var2.getBackgroundDrawableTop());
                                    y2 = (int) (vd2Var2.getY() + vd2Var2.getPaddingTop() + vd2Var2.getBackgroundDrawableBottom());
                                    if ((vd2Var2.getCurrentPosition().l & 4) == 0) {
                                        y -= bm.M(10.0f);
                                    }
                                    if ((vd2Var2.getCurrentPosition().l & 8) == 0) {
                                        y2 += bm.M(10.0f);
                                    }
                                    if (vd2Var2.Oa) {
                                        ja7Var.m = vd2Var2;
                                    }
                                    i4 = ja7Var.b;
                                    if (i4 != 0 || y < i4) {
                                        ja7Var.b = y;
                                    }
                                    i5 = ja7Var.d;
                                    if (i5 != 0 || y2 > i5) {
                                        ja7Var.d = y2;
                                    }
                                    i6 = ja7Var.a;
                                    if (i6 != 0 || x < i6) {
                                        ja7Var.a = x;
                                    }
                                    i7 = ja7Var.c;
                                    if (i7 != 0 || x2 > i7) {
                                        ja7Var.c = x2;
                                    }
                                } else {
                                    if (z3) {
                                    }
                                    if (!arrayList.contains(currentMessagesGroup2)) {
                                    }
                                    ja7Var.k = vd2Var2.J2();
                                    ja7Var.l = vd2Var2.I2();
                                    x = (int) (vd2Var2.getX() + vd2Var2.getBackgroundDrawableLeft());
                                    x2 = (int) (vd2Var2.getX() + vd2Var2.getBackgroundDrawableRight());
                                    y = (int) (vd2Var2.getY() + vd2Var2.getPaddingTop() + vd2Var2.getBackgroundDrawableTop());
                                    y2 = (int) (vd2Var2.getY() + vd2Var2.getPaddingTop() + vd2Var2.getBackgroundDrawableBottom());
                                    if ((vd2Var2.getCurrentPosition().l & 4) == 0) {
                                    }
                                    if ((vd2Var2.getCurrentPosition().l & 8) == 0) {
                                    }
                                    if (vd2Var2.Oa) {
                                    }
                                    i4 = ja7Var.b;
                                    if (i4 != 0) {
                                    }
                                    ja7Var.b = y;
                                    i5 = ja7Var.d;
                                    if (i5 != 0) {
                                    }
                                    ja7Var.d = y2;
                                    i6 = ja7Var.a;
                                    if (i6 != 0) {
                                    }
                                    ja7Var.a = x;
                                    i7 = ja7Var.c;
                                    if (i7 != 0) {
                                    }
                                    ja7Var.c = x2;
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
                    ka7 ka7Var3 = (ka7) arrayList6.get(i15);
                    if (ka7Var3 == null) {
                        arrayList5 = arrayList6;
                        lc7Var2 = lc7Var3;
                        pc7Var = pc7Var2;
                        i3 = i15;
                    } else {
                        ja7 ja7Var2 = ka7Var3.m;
                        float T1 = ja7Var2.m.T1(z2);
                        float f3 = ja7Var2.a + T1 + ja7Var2.e;
                        float f4 = ja7Var2.b + ja7Var2.f;
                        float f5 = ja7Var2.g + ja7Var2.c + T1;
                        float f6 = ja7Var2.d + ja7Var2.h;
                        if (f4 < (-bm.M(20.0f))) {
                            f4 = -bm.M(20.0f);
                        }
                        if (f6 > bm.M(20.0f) + lc7Var3.getMeasuredHeight()) {
                            f6 = bm.M(20.0f) + lc7Var3.getMeasuredHeight();
                        }
                        boolean z4 = (ja7Var2.m.getScaleX() == 1.0f && ja7Var2.m.getScaleY() == 1.0f) ? false : z2;
                        if (z4) {
                            canvas2.save();
                            arrayList4 = arrayList6;
                            ka7Var = ka7Var3;
                            lc7Var = lc7Var3;
                            canvas2.scale(ja7Var2.m.getScaleX(), ja7Var2.m.getScaleY(), nq1.y(f5, f3, 2.0f, f3), nq1.y(f6, f4, 2.0f, f4));
                        } else {
                            arrayList4 = arrayList6;
                            ka7Var = ka7Var3;
                            lc7Var = lc7Var3;
                        }
                        float f7 = f4;
                        float f8 = f6;
                        lc7Var2 = lc7Var;
                        arrayList5 = arrayList4;
                        pc7Var = pc7Var2;
                        ka7 ka7Var4 = ka7Var;
                        i3 = i15;
                        ja7Var2.m.J0(canvas, (int) f3, (int) f4, (int) f5, (int) f6, ja7Var2.k, ja7Var2.l, false, 0);
                        ja7Var2.m = null;
                        ja7Var2.o = ka7Var4.c;
                        if (z4) {
                            canvas.restore();
                            for (int i16 = 0; i16 < childCount2; i16++) {
                                View childAt4 = lc7Var2.getChildAt(i16);
                                if (childAt4 instanceof vd2) {
                                    vd2 vd2Var3 = (vd2) childAt4;
                                    if (vd2Var3.getCurrentMessagesGroup() == ka7Var4) {
                                        int left = vd2Var3.getLeft();
                                        int top = vd2Var3.getTop();
                                        childAt4.setPivotX(((f5 - f3) / 2.0f) + (f3 - left));
                                        childAt4.setPivotY(((f8 - f7) / 2.0f) + (f7 - top));
                                    }
                                }
                            }
                        }
                    }
                    i15 = i3 + 1;
                    canvas2 = canvas;
                    lc7Var3 = lc7Var2;
                    pc7Var2 = pc7Var;
                    arrayList6 = arrayList5;
                    z2 = true;
                }
            }
            i12++;
            canvas2 = canvas;
            lc7Var3 = lc7Var3;
            pc7Var2 = pc7Var2;
            z = false;
            z2 = true;
        }
        ArrayList arrayList7 = arrayList;
        lc7 lc7Var4 = lc7Var3;
        pc7 pc7Var3 = pc7Var2;
        float f9 = 0.0f;
        super.dispatchDraw(canvas);
        int childCount3 = getChildCount();
        ka7 ka7Var5 = null;
        int i17 = 0;
        while (i17 < childCount3) {
            View childAt5 = getChildAt(i17);
            if (childAt5 instanceof vd2) {
                vd2 vd2Var4 = (vd2) childAt5;
                ka7 currentMessagesGroup4 = vd2Var4.getCurrentMessagesGroup();
                if (currentMessagesGroup4 == null) {
                    i2 = i;
                    f = f9;
                    pc7Var3.h(vd2Var4.getBoundsLeft(), vd2Var4.getY(), vd2Var4.getBoundsRight(), vd2Var4.getY() + vd2Var4.getHeight(), canvas);
                } else if (currentMessagesGroup4 != ka7Var5) {
                    i2 = i;
                    f = f9;
                }
                ka7Var5 = currentMessagesGroup4;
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
            if (i19 != 2 || lc7Var4.W1) {
                int i20 = 0;
                while (i20 < childCount3) {
                    View childAt6 = lc7Var4.getChildAt(i20);
                    if (childAt6 instanceof vd2) {
                        vd2 vd2Var5 = (vd2) childAt6;
                        if (childAt6.getY() <= lc7Var4.getHeight() && childAt6.getY() + childAt6.getHeight() >= f10 && (currentMessagesGroup = vd2Var5.getCurrentMessagesGroup()) != null) {
                            ja7 ja7Var3 = currentMessagesGroup.m;
                            int i21 = i19 == 0 ? 1 : 1;
                            if ((i19 != i21 || ja7Var3.i) && ((i19 != 0 || !vd2Var5.getMessageObject().Z) && (i19 != 1 || vd2Var5.getMessageObject().Z))) {
                                boolean z5 = vd2Var5.Oa;
                                if (i19 != 2 ? !z5 : z5) {
                                    arrayList3 = arrayList7;
                                    if (!arrayList3.contains(currentMessagesGroup)) {
                                        ja7Var3.a = 0;
                                        ja7Var3.b = 0;
                                        ja7Var3.c = 0;
                                        ja7Var3.d = 0;
                                        ja7Var3.l = false;
                                        ja7Var3.k = false;
                                        ja7Var3.m = vd2Var5;
                                        arrayList3.add(currentMessagesGroup);
                                    }
                                    ja7Var3.k = vd2Var5.J2();
                                    ja7Var3.l = vd2Var5.I2();
                                    int x3 = (int) (vd2Var5.getX() + vd2Var5.getBackgroundDrawableLeft());
                                    int x4 = (int) (vd2Var5.getX() + vd2Var5.getBackgroundDrawableRight());
                                    int y3 = (int) (vd2Var5.getY() + vd2Var5.getPaddingTop() + vd2Var5.getBackgroundDrawableTop());
                                    int y4 = (int) (vd2Var5.getY() + vd2Var5.getPaddingTop() + vd2Var5.getBackgroundDrawableBottom());
                                    if ((vd2Var5.getCurrentPosition().l & 4) == 0) {
                                        y3 -= bm.M(10.0f);
                                    }
                                    if ((vd2Var5.getCurrentPosition().l & 8) == 0) {
                                        y4 += bm.M(10.0f);
                                    }
                                    if (vd2Var5.Oa) {
                                        ja7Var3.m = vd2Var5;
                                    }
                                    int i22 = ja7Var3.b;
                                    if (i22 == 0 || y3 < i22) {
                                        ja7Var3.b = y3;
                                    }
                                    int i23 = ja7Var3.d;
                                    if (i23 == 0 || y4 > i23) {
                                        ja7Var3.d = y4;
                                    }
                                    int i24 = ja7Var3.a;
                                    if (i24 == 0 || x3 < i24) {
                                        ja7Var3.a = x3;
                                    }
                                    int i25 = ja7Var3.c;
                                    if (i25 == 0 || x4 > i25) {
                                        ja7Var3.c = x4;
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
                    ja7 ja7Var4 = ((ka7) arrayList2.get(i26)).m;
                    float T12 = ja7Var4.m.T1(true);
                    float f11 = ja7Var4.a + T12 + ja7Var4.e;
                    float f12 = ja7Var4.b + ja7Var4.f;
                    float f13 = ja7Var4.c + T12 + ja7Var4.g;
                    float f14 = ja7Var4.d + ja7Var4.h;
                    if (f12 < (-bm.M(20.0f))) {
                        f12 = -bm.M(20.0f);
                    }
                    if (f14 > bm.M(20.0f) + lc7Var4.getMeasuredHeight()) {
                        f14 = bm.M(20.0f) + lc7Var4.getMeasuredHeight();
                    }
                    float f15 = f14;
                    pc7 pc7Var4 = pc7Var3;
                    pc7Var4.h(f11, f12, f13, f15, canvas);
                    pc7Var3 = pc7Var4;
                    ja7Var4.m = null;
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
        RectF rectF2 = bm.P;
        rectF2.set(f10, getScrollY(), getWidth(), bm.M(14.0f) + getScrollY());
        xo3 xo3Var = this.j3;
        xo3Var.r(canvas, rectF2, 1, d);
        rectF2.set(f10, (getHeight() + getScrollY()) - bm.M(14.0f), getWidth(), getHeight() + getScrollY());
        xo3Var.r(canvas, rectF2, i18, d2);
        canvas.restore();
        canvas.restore();
        canvas.restore();
    }

    @Override // hf9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        vd2 vd2Var;
        pc7 pc7Var = this.k3;
        if (pc7Var.w && ((view == (vd2Var = pc7Var.Q) && vd2Var != null && vd2Var.getCurrentPosition() == null) || view == pc7Var.X)) {
            return false;
        }
        if (!(view instanceof vd2)) {
            return true;
        }
        vd2 vd2Var2 = (vd2) view;
        vd2Var2.setInvalidatesParent(true);
        vd2Var2.R0(canvas);
        canvas.save();
        canvas.translate(vd2Var2.getX(), vd2Var2.getY());
        canvas.scale(vd2Var2.getScaleX(), vd2Var2.getScaleY(), vd2Var2.getPivotX(), vd2Var2.getPivotY());
        if (vd2Var2.K0() && vd2Var2.getCurrentPosition() == null) {
            canvas.save();
            canvas.translate(0.0f, vd2Var2.getPaddingTop());
            vd2Var2.L0(canvas, true, false);
            canvas.restore();
        }
        canvas.restore();
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.save();
        canvas.translate(vd2Var2.getX(), vd2Var2.getY() + vd2Var2.getPaddingTop());
        canvas.scale(vd2Var2.getScaleX(), vd2Var2.getScaleY(), vd2Var2.getPivotX(), vd2Var2.getPivotY());
        if (vd2Var2.getCurrentPosition() != null && (((vd2Var2.getCurrentPosition().l & vd2Var2.B()) != 0 && (vd2Var2.getCurrentPosition().l & 1) != 0) || (vd2Var2.getCurrentMessagesGroup() != null && vd2Var2.getCurrentMessagesGroup().i))) {
            vd2Var2.P0(vd2Var2.getAlpha(), canvas, false);
        }
        if (vd2Var2.getCurrentPosition() != null && (((vd2Var2.getCurrentPosition().l & 8) != 0 && (vd2Var2.getCurrentPosition().l & 1) != 0) || (vd2Var2.getCurrentMessagesGroup() != null && vd2Var2.getCurrentMessagesGroup().i))) {
            vd2Var2.p1(canvas, vd2Var2.getAlpha(), null);
            vd2Var2.U0(canvas, vd2Var2.getAlpha());
        }
        if (vd2Var2.getCurrentPosition() != null) {
            vd2Var2.g1(canvas, vd2Var2.getAlpha());
        }
        if (vd2Var2.getCurrentPosition() == null || vd2Var2.getCurrentPosition().h) {
            vd2Var2.z1(vd2Var2.getAlpha(), canvas, true);
        }
        vd2Var2.h1(canvas);
        vd2Var2.getTransitionParams().d();
        canvas.restore();
        vd2Var2.setInvalidatesParent(false);
        return drawChild;
    }

    @Override // hf9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getTop() != 0 && (childAt instanceof oc7)) {
                oc7 oc7Var = (oc7) childAt;
                oc7Var.Nd = childAt.getTop();
                oc7Var.Od = childAt.getBottom();
                oc7Var.Pd = oc7Var.getMessageObject().f1();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // hf9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        pc7 pc7Var = this.k3;
        int M = bm.M(pc7Var.N.isEmpty() ? -6.0f : 48.0f);
        ViewGroup viewGroup = pc7Var.Z;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, ((bm.q.y - (M + (viewGroup == null ? 0 : viewGroup.getMeasuredHeight()))) - bm.M(8.0f)) - pc7Var.d.b), TLObject.FLAG_31));
        int max = Math.max(bm.M(12.0f) + (pc7Var.p0 ? pc7Var.Y : pc7Var.W.l()), -((bm.M(7.0f) + pc7Var.r0[0]) - getMeasuredWidth()));
        float max2 = Math.max(1, getMeasuredWidth() - max) / Math.max(1, ((getMeasuredWidth() - max) - bm.M(8.0f)) + Math.max(0, pc7Var.O - ((getMeasuredWidth() - max) - bm.M((pc7Var.P.i() ? 0 : 40) + 8))));
        setPivotX(getMeasuredWidth());
        setPivotY(getMeasuredHeight());
        setScaleX(max2);
        setScaleY(max2);
    }
}
