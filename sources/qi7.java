// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class qi7 extends bn9 {
    public final ArrayList j3;
    public final hn k3;
    public final hn l3;
    public final re3 m3;
    public final /* synthetic */ ui7 n3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qi7(ui7 ui7Var, Context context, f6c f6cVar) {
        super(context, f6cVar);
        this.n3 = ui7Var;
        this.j3 = new ArrayList(10);
        i83 i83Var = i83.h;
        this.k3 = new hn(this, 0L, 360L, i83Var);
        this.l3 = new hn(this, 0L, 360L, i83Var);
        this.m3 = new re3((byte) 12);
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
    @Override // bn9, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList;
        int i;
        ArrayList arrayList2;
        ArrayList arrayList3;
        pg7 currentMessagesGroup;
        int i2;
        float f;
        ArrayList arrayList4;
        pg7 pg7Var;
        qi7 qi7Var;
        qi7 qi7Var2;
        ArrayList arrayList5;
        ui7 ui7Var;
        int i3;
        pg7 currentMessagesGroup2;
        int x;
        int x2;
        int y;
        int y2;
        int i4;
        int i5;
        int i6;
        int i7;
        pg7 currentMessagesGroup3;
        ui7 ui7Var2 = this.n3;
        pi7 pi7Var = ui7Var2.J;
        int measuredHeight = pi7Var.getMeasuredHeight();
        qi7 qi7Var3 = ui7Var2.N;
        int childCount = qi7Var3.getChildCount();
        boolean z = false;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = qi7Var3.getChildAt(i8);
            if (childAt instanceof bf2) {
                bf2 bf2Var = (bf2) childAt;
                RectF rectF = s3d.h;
                s3d.c(bf2Var, pi7Var, rectF);
                float f2 = rectF.top;
                int i9 = (int) f2;
                childAt.getMeasuredHeight();
                int i10 = i9 >= 0 ? 0 : -i9;
                int measuredHeight2 = childAt.getMeasuredHeight();
                if (measuredHeight2 > measuredHeight) {
                    measuredHeight2 = i10 + measuredHeight;
                }
                bf2Var.K3(i10, measuredHeight2 - i10, measuredHeight, f2, f2, pi7Var.getMeasuredWidth(), pi7Var.getMeasuredHeight(), 0, 0, 0);
            }
        }
        boolean z2 = true;
        canvas.saveLayerAlpha(0.0f, getScrollY() + 1, getWidth(), (getHeight() + getScrollY()) - 1, v18.d4, 31);
        Canvas canvas2 = canvas;
        canvas2.save();
        int childCount2 = getChildCount();
        pg7 pg7Var2 = null;
        for (int i11 = 0; i11 < childCount2; i11++) {
            View childAt2 = getChildAt(i11);
            if ((childAt2 instanceof bf2) && ((currentMessagesGroup3 = ((bf2) childAt2).getCurrentMessagesGroup()) == null || currentMessagesGroup3 != pg7Var2)) {
                pg7Var2 = currentMessagesGroup3;
            }
        }
        int i12 = 0;
        while (true) {
            arrayList = this.j3;
            int i13 = 2;
            i = 3;
            if (i12 >= 3) {
                break;
            }
            arrayList.clear();
            if (i12 != 2 || qi7Var3.Z1) {
                int i14 = z ? 1 : 0;
                ?? r9 = z;
                while (i14 < childCount2) {
                    View childAt3 = qi7Var3.getChildAt(i14);
                    if (childAt3 instanceof bf2) {
                        bf2 bf2Var2 = (bf2) childAt3;
                        if (childAt3.getY() <= qi7Var3.getHeight() && childAt3.getY() + childAt3.getHeight() >= 0.0f && (currentMessagesGroup2 = bf2Var2.getCurrentMessagesGroup()) != null) {
                            og7 og7Var = currentMessagesGroup2.m;
                            if ((i12 != 0 || currentMessagesGroup2.d.size() != z2) && ((i12 != z2 || og7Var.i) && ((i12 != 0 || !bf2Var2.getMessageObject().Z) && (i12 != z2 || bf2Var2.getMessageObject().Z)))) {
                                boolean z3 = bf2Var2.Ya;
                                if (i12 == i13) {
                                    if (!z3) {
                                    }
                                    if (!arrayList.contains(currentMessagesGroup2)) {
                                        og7Var.a = r9;
                                        og7Var.b = r9;
                                        og7Var.c = r9;
                                        og7Var.d = r9;
                                        og7Var.l = r9;
                                        og7Var.k = r9;
                                        og7Var.m = bf2Var2;
                                        arrayList.add(currentMessagesGroup2);
                                    }
                                    og7Var.k = bf2Var2.N2();
                                    og7Var.l = bf2Var2.M2();
                                    x = (int) (bf2Var2.getX() + bf2Var2.getBackgroundDrawableLeft());
                                    x2 = (int) (bf2Var2.getX() + bf2Var2.getBackgroundDrawableRight());
                                    y = (int) (bf2Var2.getY() + bf2Var2.getPaddingTop() + bf2Var2.getBackgroundDrawableTop());
                                    y2 = (int) (bf2Var2.getY() + bf2Var2.getPaddingTop() + bf2Var2.getBackgroundDrawableBottom());
                                    if ((bf2Var2.getCurrentPosition().l & 4) == 0) {
                                        y -= cm.M(10.0f);
                                    }
                                    if ((bf2Var2.getCurrentPosition().l & 8) == 0) {
                                        y2 += cm.M(10.0f);
                                    }
                                    if (bf2Var2.Ya) {
                                        og7Var.m = bf2Var2;
                                    }
                                    i4 = og7Var.b;
                                    if (i4 != 0 || y < i4) {
                                        og7Var.b = y;
                                    }
                                    i5 = og7Var.d;
                                    if (i5 != 0 || y2 > i5) {
                                        og7Var.d = y2;
                                    }
                                    i6 = og7Var.a;
                                    if (i6 != 0 || x < i6) {
                                        og7Var.a = x;
                                    }
                                    i7 = og7Var.c;
                                    if (i7 != 0 || x2 > i7) {
                                        og7Var.c = x2;
                                    }
                                } else {
                                    if (z3) {
                                    }
                                    if (!arrayList.contains(currentMessagesGroup2)) {
                                    }
                                    og7Var.k = bf2Var2.N2();
                                    og7Var.l = bf2Var2.M2();
                                    x = (int) (bf2Var2.getX() + bf2Var2.getBackgroundDrawableLeft());
                                    x2 = (int) (bf2Var2.getX() + bf2Var2.getBackgroundDrawableRight());
                                    y = (int) (bf2Var2.getY() + bf2Var2.getPaddingTop() + bf2Var2.getBackgroundDrawableTop());
                                    y2 = (int) (bf2Var2.getY() + bf2Var2.getPaddingTop() + bf2Var2.getBackgroundDrawableBottom());
                                    if ((bf2Var2.getCurrentPosition().l & 4) == 0) {
                                    }
                                    if ((bf2Var2.getCurrentPosition().l & 8) == 0) {
                                    }
                                    if (bf2Var2.Ya) {
                                    }
                                    i4 = og7Var.b;
                                    if (i4 != 0) {
                                    }
                                    og7Var.b = y;
                                    i5 = og7Var.d;
                                    if (i5 != 0) {
                                    }
                                    og7Var.d = y2;
                                    i6 = og7Var.a;
                                    if (i6 != 0) {
                                    }
                                    og7Var.a = x;
                                    i7 = og7Var.c;
                                    if (i7 != 0) {
                                    }
                                    og7Var.c = x2;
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
                    pg7 pg7Var3 = (pg7) arrayList6.get(i15);
                    if (pg7Var3 == null) {
                        arrayList5 = arrayList6;
                        qi7Var2 = qi7Var3;
                        ui7Var = ui7Var2;
                        i3 = i15;
                    } else {
                        og7 og7Var2 = pg7Var3.m;
                        float U1 = og7Var2.m.U1(z2);
                        float f3 = og7Var2.a + U1 + og7Var2.e;
                        float f4 = og7Var2.b + og7Var2.f;
                        float f5 = og7Var2.g + og7Var2.c + U1;
                        float f6 = og7Var2.d + og7Var2.h;
                        if (f4 < (-cm.M(20.0f))) {
                            f4 = -cm.M(20.0f);
                        }
                        if (f6 > cm.M(20.0f) + qi7Var3.getMeasuredHeight()) {
                            f6 = cm.M(20.0f) + qi7Var3.getMeasuredHeight();
                        }
                        boolean z4 = (og7Var2.m.getScaleX() == 1.0f && og7Var2.m.getScaleY() == 1.0f) ? false : z2;
                        if (z4) {
                            canvas2.save();
                            arrayList4 = arrayList6;
                            pg7Var = pg7Var3;
                            qi7Var = qi7Var3;
                            canvas2.scale(og7Var2.m.getScaleX(), og7Var2.m.getScaleY(), fr1.x(f5, f3, 2.0f, f3), fr1.x(f6, f4, 2.0f, f4));
                        } else {
                            arrayList4 = arrayList6;
                            pg7Var = pg7Var3;
                            qi7Var = qi7Var3;
                        }
                        float f7 = f4;
                        float f8 = f6;
                        qi7Var2 = qi7Var;
                        arrayList5 = arrayList4;
                        ui7Var = ui7Var2;
                        pg7 pg7Var4 = pg7Var;
                        i3 = i15;
                        og7Var2.m.J0(canvas, (int) f3, (int) f4, (int) f5, (int) f6, og7Var2.k, og7Var2.l, false, 0);
                        og7Var2.m = null;
                        og7Var2.o = pg7Var4.c;
                        if (z4) {
                            canvas.restore();
                            for (int i16 = 0; i16 < childCount2; i16++) {
                                View childAt4 = qi7Var2.getChildAt(i16);
                                if (childAt4 instanceof bf2) {
                                    bf2 bf2Var3 = (bf2) childAt4;
                                    if (bf2Var3.getCurrentMessagesGroup() == pg7Var4) {
                                        int left = bf2Var3.getLeft();
                                        int top = bf2Var3.getTop();
                                        childAt4.setPivotX(((f5 - f3) / 2.0f) + (f3 - left));
                                        childAt4.setPivotY(((f8 - f7) / 2.0f) + (f7 - top));
                                    }
                                }
                            }
                        }
                    }
                    i15 = i3 + 1;
                    canvas2 = canvas;
                    qi7Var3 = qi7Var2;
                    ui7Var2 = ui7Var;
                    arrayList6 = arrayList5;
                    z2 = true;
                }
            }
            i12++;
            canvas2 = canvas;
            qi7Var3 = qi7Var3;
            ui7Var2 = ui7Var2;
            z = false;
            z2 = true;
        }
        ArrayList arrayList7 = arrayList;
        qi7 qi7Var4 = qi7Var3;
        ui7 ui7Var3 = ui7Var2;
        float f9 = 0.0f;
        super.dispatchDraw(canvas);
        int childCount3 = getChildCount();
        pg7 pg7Var5 = null;
        int i17 = 0;
        while (i17 < childCount3) {
            View childAt5 = getChildAt(i17);
            if (childAt5 instanceof bf2) {
                bf2 bf2Var4 = (bf2) childAt5;
                pg7 currentMessagesGroup4 = bf2Var4.getCurrentMessagesGroup();
                if (currentMessagesGroup4 == null) {
                    i2 = i;
                    f = f9;
                    ui7Var3.h(bf2Var4.getBoundsLeft(), bf2Var4.getY(), bf2Var4.getBoundsRight(), bf2Var4.getY() + bf2Var4.getHeight(), canvas);
                } else if (currentMessagesGroup4 != pg7Var5) {
                    i2 = i;
                    f = f9;
                }
                pg7Var5 = currentMessagesGroup4;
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
            if (i19 != 2 || qi7Var4.Z1) {
                int i20 = 0;
                while (i20 < childCount3) {
                    View childAt6 = qi7Var4.getChildAt(i20);
                    if (childAt6 instanceof bf2) {
                        bf2 bf2Var5 = (bf2) childAt6;
                        if (childAt6.getY() <= qi7Var4.getHeight() && childAt6.getY() + childAt6.getHeight() >= f10 && (currentMessagesGroup = bf2Var5.getCurrentMessagesGroup()) != null) {
                            og7 og7Var3 = currentMessagesGroup.m;
                            int i21 = i19 == 0 ? 1 : 1;
                            if ((i19 != i21 || og7Var3.i) && ((i19 != 0 || !bf2Var5.getMessageObject().Z) && (i19 != 1 || bf2Var5.getMessageObject().Z))) {
                                boolean z5 = bf2Var5.Ya;
                                if (i19 != 2 ? !z5 : z5) {
                                    arrayList3 = arrayList7;
                                    if (!arrayList3.contains(currentMessagesGroup)) {
                                        og7Var3.a = 0;
                                        og7Var3.b = 0;
                                        og7Var3.c = 0;
                                        og7Var3.d = 0;
                                        og7Var3.l = false;
                                        og7Var3.k = false;
                                        og7Var3.m = bf2Var5;
                                        arrayList3.add(currentMessagesGroup);
                                    }
                                    og7Var3.k = bf2Var5.N2();
                                    og7Var3.l = bf2Var5.M2();
                                    int x3 = (int) (bf2Var5.getX() + bf2Var5.getBackgroundDrawableLeft());
                                    int x4 = (int) (bf2Var5.getX() + bf2Var5.getBackgroundDrawableRight());
                                    int y3 = (int) (bf2Var5.getY() + bf2Var5.getPaddingTop() + bf2Var5.getBackgroundDrawableTop());
                                    int y4 = (int) (bf2Var5.getY() + bf2Var5.getPaddingTop() + bf2Var5.getBackgroundDrawableBottom());
                                    if ((bf2Var5.getCurrentPosition().l & 4) == 0) {
                                        y3 -= cm.M(10.0f);
                                    }
                                    if ((bf2Var5.getCurrentPosition().l & 8) == 0) {
                                        y4 += cm.M(10.0f);
                                    }
                                    if (bf2Var5.Ya) {
                                        og7Var3.m = bf2Var5;
                                    }
                                    int i22 = og7Var3.b;
                                    if (i22 == 0 || y3 < i22) {
                                        og7Var3.b = y3;
                                    }
                                    int i23 = og7Var3.d;
                                    if (i23 == 0 || y4 > i23) {
                                        og7Var3.d = y4;
                                    }
                                    int i24 = og7Var3.a;
                                    if (i24 == 0 || x3 < i24) {
                                        og7Var3.a = x3;
                                    }
                                    int i25 = og7Var3.c;
                                    if (i25 == 0 || x4 > i25) {
                                        og7Var3.c = x4;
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
                    og7 og7Var4 = ((pg7) arrayList2.get(i26)).m;
                    float U12 = og7Var4.m.U1(true);
                    float f11 = og7Var4.a + U12 + og7Var4.e;
                    float f12 = og7Var4.b + og7Var4.f;
                    float f13 = og7Var4.c + U12 + og7Var4.g;
                    float f14 = og7Var4.d + og7Var4.h;
                    if (f12 < (-cm.M(20.0f))) {
                        f12 = -cm.M(20.0f);
                    }
                    if (f14 > cm.M(20.0f) + qi7Var4.getMeasuredHeight()) {
                        f14 = cm.M(20.0f) + qi7Var4.getMeasuredHeight();
                    }
                    float f15 = f14;
                    ui7 ui7Var4 = ui7Var3;
                    ui7Var4.h(f11, f12, f13, f15, canvas);
                    ui7Var3 = ui7Var4;
                    og7Var4.m = null;
                }
            } else {
                arrayList2 = arrayList7;
            }
            i19++;
            arrayList7 = arrayList2;
        }
        canvas.save();
        float d = this.k3.d(canScrollVertically(-1));
        float d2 = this.l3.d(canScrollVertically(1));
        RectF rectF2 = cm.P;
        rectF2.set(f10, getScrollY(), getWidth(), cm.M(14.0f) + getScrollY());
        re3 re3Var = this.m3;
        re3Var.n(canvas, rectF2, 1, d);
        rectF2.set(f10, (getHeight() + getScrollY()) - cm.M(14.0f), getWidth(), getHeight() + getScrollY());
        re3Var.n(canvas, rectF2, i18, d2);
        canvas.restore();
        canvas.restore();
        canvas.restore();
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        bf2 bf2Var;
        ui7 ui7Var = this.n3;
        if (ui7Var.w && ((view == (bf2Var = ui7Var.T) && bf2Var != null && bf2Var.getCurrentPosition() == null) || view == ui7Var.a0)) {
            return false;
        }
        if (!(view instanceof bf2)) {
            return true;
        }
        bf2 bf2Var2 = (bf2) view;
        bf2Var2.setInvalidatesParent(true);
        bf2Var2.R0(canvas);
        canvas.save();
        canvas.translate(bf2Var2.getX(), bf2Var2.getY());
        canvas.scale(bf2Var2.getScaleX(), bf2Var2.getScaleY(), bf2Var2.getPivotX(), bf2Var2.getPivotY());
        if (bf2Var2.K0() && bf2Var2.getCurrentPosition() == null) {
            canvas.save();
            canvas.translate(0.0f, bf2Var2.getPaddingTop());
            bf2Var2.L0(canvas, true, false);
            canvas.restore();
        }
        canvas.restore();
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.save();
        canvas.translate(bf2Var2.getX(), bf2Var2.getY() + bf2Var2.getPaddingTop());
        canvas.scale(bf2Var2.getScaleX(), bf2Var2.getScaleY(), bf2Var2.getPivotX(), bf2Var2.getPivotY());
        if (bf2Var2.getCurrentPosition() != null && (((bf2Var2.getCurrentPosition().l & bf2Var2.z()) != 0 && (bf2Var2.getCurrentPosition().l & 1) != 0) || (bf2Var2.getCurrentMessagesGroup() != null && bf2Var2.getCurrentMessagesGroup().i))) {
            bf2Var2.P0(bf2Var2.getAlpha(), canvas, false);
        }
        if (bf2Var2.getCurrentPosition() != null && (((bf2Var2.getCurrentPosition().l & 8) != 0 && (bf2Var2.getCurrentPosition().l & 1) != 0) || (bf2Var2.getCurrentMessagesGroup() != null && bf2Var2.getCurrentMessagesGroup().i))) {
            bf2Var2.p1(canvas, bf2Var2.getAlpha(), null);
            bf2Var2.U0(canvas, bf2Var2.getAlpha());
        }
        if (bf2Var2.getCurrentPosition() != null) {
            bf2Var2.g1(canvas, bf2Var2.getAlpha());
        }
        if (bf2Var2.getCurrentPosition() == null || bf2Var2.getCurrentPosition().h) {
            bf2Var2.z1(bf2Var2.getAlpha(), canvas, true);
        }
        bf2Var2.h1(canvas);
        bf2Var2.getTransitionParams().d();
        canvas.restore();
        bf2Var2.setInvalidatesParent(false);
        return drawChild;
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getTop() != 0 && (childAt instanceof ti7)) {
                ti7 ti7Var = (ti7) childAt;
                ti7Var.qe = childAt.getTop();
                ti7Var.re = childAt.getBottom();
                ti7Var.se = ti7Var.getMessageObject().f1();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        ui7 ui7Var = this.n3;
        int M = cm.M(ui7Var.Q.isEmpty() ? -6.0f : 48.0f);
        ViewGroup viewGroup = ui7Var.c0;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, ((cm.q.y - (M + (viewGroup == null ? 0 : viewGroup.getMeasuredHeight()))) - cm.M(8.0f)) - ui7Var.d.b), TLObject.FLAG_31));
        int max = Math.max(cm.M(12.0f) + (ui7Var.s0 ? ui7Var.b0 : ui7Var.Z.l()), -((cm.M(7.0f) + ui7Var.u0[0]) - getMeasuredWidth()));
        float max2 = Math.max(1, getMeasuredWidth() - max) / Math.max(1, ((getMeasuredWidth() - max) - cm.M(8.0f)) + Math.max(0, ui7Var.R - ((getMeasuredWidth() - max) - cm.M((ui7Var.S.i() ? 0 : 40) + 8))));
        setPivotX(getMeasuredWidth());
        setPivotY(getMeasuredHeight());
        setScaleX(max2);
        setScaleY(max2);
    }
}
