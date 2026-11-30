// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class t77 extends l99 {
    public final ArrayList f3;
    public final lm g3;
    public final lm h3;
    public final zm3 i3;
    public final /* synthetic */ x77 j3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t77(x77 x77Var, Context context, kqb kqbVar) {
        super(context, kqbVar);
        this.j3 = x77Var;
        this.f3 = new ArrayList(10);
        t43 t43Var = t43.h;
        this.g3 = new lm(this, 0L, 360L, t43Var);
        this.h3 = new lm(this, 0L, 360L, t43Var);
        this.i3 = new zm3((byte) 7);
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
    @Override // l99, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList;
        int i;
        ArrayList arrayList2;
        ArrayList arrayList3;
        t57 currentMessagesGroup;
        int i2;
        float f;
        ArrayList arrayList4;
        t57 t57Var;
        t77 t77Var;
        t77 t77Var2;
        ArrayList arrayList5;
        x77 x77Var;
        int i3;
        t57 currentMessagesGroup2;
        int x;
        int x2;
        int y;
        int y2;
        int i4;
        int i5;
        int i6;
        int i7;
        t57 currentMessagesGroup3;
        x77 x77Var2 = this.j3;
        s77 s77Var = x77Var2.G;
        int measuredHeight = s77Var.getMeasuredHeight();
        t77 t77Var3 = x77Var2.K;
        int childCount = t77Var3.getChildCount();
        boolean z = false;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = t77Var3.getChildAt(i8);
            if (childAt instanceof ec2) {
                ec2 ec2Var = (ec2) childAt;
                RectF rectF = plc.h;
                plc.c(ec2Var, s77Var, rectF);
                float f2 = rectF.top;
                int i9 = (int) f2;
                childAt.getMeasuredHeight();
                int i10 = i9 >= 0 ? 0 : -i9;
                int measuredHeight2 = childAt.getMeasuredHeight();
                if (measuredHeight2 > measuredHeight) {
                    measuredHeight2 = i10 + measuredHeight;
                }
                ec2Var.D3(i10, measuredHeight2 - i10, measuredHeight, f2, f2, s77Var.getMeasuredWidth(), s77Var.getMeasuredHeight(), 0, 0, 0);
            }
        }
        boolean z2 = true;
        canvas.saveLayerAlpha(0.0f, getScrollY() + 1, getWidth(), (getHeight() + getScrollY()) - 1, ep7.d4, 31);
        Canvas canvas2 = canvas;
        canvas2.save();
        int childCount2 = getChildCount();
        t57 t57Var2 = null;
        for (int i11 = 0; i11 < childCount2; i11++) {
            View childAt2 = getChildAt(i11);
            if ((childAt2 instanceof ec2) && ((currentMessagesGroup3 = ((ec2) childAt2).getCurrentMessagesGroup()) == null || currentMessagesGroup3 != t57Var2)) {
                t57Var2 = currentMessagesGroup3;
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
            if (i12 != 2 || t77Var3.W1) {
                int i14 = z ? 1 : 0;
                ?? r9 = z;
                while (i14 < childCount2) {
                    View childAt3 = t77Var3.getChildAt(i14);
                    if (childAt3 instanceof ec2) {
                        ec2 ec2Var2 = (ec2) childAt3;
                        if (childAt3.getY() <= t77Var3.getHeight() && childAt3.getY() + childAt3.getHeight() >= 0.0f && (currentMessagesGroup2 = ec2Var2.getCurrentMessagesGroup()) != null) {
                            s57 s57Var = currentMessagesGroup2.m;
                            if ((i12 != 0 || currentMessagesGroup2.d.size() != z2) && ((i12 != z2 || s57Var.i) && ((i12 != 0 || !ec2Var2.getMessageObject().Z) && (i12 != z2 || ec2Var2.getMessageObject().Z)))) {
                                boolean z3 = ec2Var2.Ma;
                                if (i12 == i13) {
                                    if (!z3) {
                                    }
                                    if (!arrayList.contains(currentMessagesGroup2)) {
                                        s57Var.a = r9;
                                        s57Var.b = r9;
                                        s57Var.c = r9;
                                        s57Var.d = r9;
                                        s57Var.l = r9;
                                        s57Var.k = r9;
                                        s57Var.m = ec2Var2;
                                        arrayList.add(currentMessagesGroup2);
                                    }
                                    s57Var.k = ec2Var2.L2();
                                    s57Var.l = ec2Var2.K2();
                                    x = (int) (ec2Var2.getX() + ec2Var2.getBackgroundDrawableLeft());
                                    x2 = (int) (ec2Var2.getX() + ec2Var2.getBackgroundDrawableRight());
                                    y = (int) (ec2Var2.getY() + ec2Var2.getPaddingTop() + ec2Var2.getBackgroundDrawableTop());
                                    y2 = (int) (ec2Var2.getY() + ec2Var2.getPaddingTop() + ec2Var2.getBackgroundDrawableBottom());
                                    if ((ec2Var2.getCurrentPosition().l & 4) == 0) {
                                        y -= gl.M(10.0f);
                                    }
                                    if ((ec2Var2.getCurrentPosition().l & 8) == 0) {
                                        y2 += gl.M(10.0f);
                                    }
                                    if (ec2Var2.Ma) {
                                        s57Var.m = ec2Var2;
                                    }
                                    i4 = s57Var.b;
                                    if (i4 != 0 || y < i4) {
                                        s57Var.b = y;
                                    }
                                    i5 = s57Var.d;
                                    if (i5 != 0 || y2 > i5) {
                                        s57Var.d = y2;
                                    }
                                    i6 = s57Var.a;
                                    if (i6 != 0 || x < i6) {
                                        s57Var.a = x;
                                    }
                                    i7 = s57Var.c;
                                    if (i7 != 0 || x2 > i7) {
                                        s57Var.c = x2;
                                    }
                                } else {
                                    if (z3) {
                                    }
                                    if (!arrayList.contains(currentMessagesGroup2)) {
                                    }
                                    s57Var.k = ec2Var2.L2();
                                    s57Var.l = ec2Var2.K2();
                                    x = (int) (ec2Var2.getX() + ec2Var2.getBackgroundDrawableLeft());
                                    x2 = (int) (ec2Var2.getX() + ec2Var2.getBackgroundDrawableRight());
                                    y = (int) (ec2Var2.getY() + ec2Var2.getPaddingTop() + ec2Var2.getBackgroundDrawableTop());
                                    y2 = (int) (ec2Var2.getY() + ec2Var2.getPaddingTop() + ec2Var2.getBackgroundDrawableBottom());
                                    if ((ec2Var2.getCurrentPosition().l & 4) == 0) {
                                    }
                                    if ((ec2Var2.getCurrentPosition().l & 8) == 0) {
                                    }
                                    if (ec2Var2.Ma) {
                                    }
                                    i4 = s57Var.b;
                                    if (i4 != 0) {
                                    }
                                    s57Var.b = y;
                                    i5 = s57Var.d;
                                    if (i5 != 0) {
                                    }
                                    s57Var.d = y2;
                                    i6 = s57Var.a;
                                    if (i6 != 0) {
                                    }
                                    s57Var.a = x;
                                    i7 = s57Var.c;
                                    if (i7 != 0) {
                                    }
                                    s57Var.c = x2;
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
                    t57 t57Var3 = (t57) arrayList6.get(i15);
                    if (t57Var3 == null) {
                        arrayList5 = arrayList6;
                        t77Var2 = t77Var3;
                        x77Var = x77Var2;
                        i3 = i15;
                    } else {
                        s57 s57Var2 = t57Var3.m;
                        float U1 = s57Var2.m.U1(z2);
                        float f3 = s57Var2.a + U1 + s57Var2.e;
                        float f4 = s57Var2.b + s57Var2.f;
                        float f5 = s57Var2.g + s57Var2.c + U1;
                        float f6 = s57Var2.d + s57Var2.h;
                        if (f4 < (-gl.M(20.0f))) {
                            f4 = -gl.M(20.0f);
                        }
                        if (f6 > gl.M(20.0f) + t77Var3.getMeasuredHeight()) {
                            f6 = gl.M(20.0f) + t77Var3.getMeasuredHeight();
                        }
                        boolean z4 = (s57Var2.m.getScaleX() == 1.0f && s57Var2.m.getScaleY() == 1.0f) ? false : z2;
                        if (z4) {
                            canvas2.save();
                            arrayList4 = arrayList6;
                            t57Var = t57Var3;
                            t77Var = t77Var3;
                            canvas2.scale(s57Var2.m.getScaleX(), s57Var2.m.getScaleY(), dp1.z(f5, f3, 2.0f, f3), dp1.z(f6, f4, 2.0f, f4));
                        } else {
                            arrayList4 = arrayList6;
                            t57Var = t57Var3;
                            t77Var = t77Var3;
                        }
                        float f7 = f4;
                        float f8 = f6;
                        t77Var2 = t77Var;
                        arrayList5 = arrayList4;
                        x77Var = x77Var2;
                        t57 t57Var4 = t57Var;
                        i3 = i15;
                        s57Var2.m.K0(canvas, (int) f3, (int) f4, (int) f5, (int) f6, s57Var2.k, s57Var2.l, false, 0);
                        s57Var2.m = null;
                        s57Var2.o = t57Var4.c;
                        if (z4) {
                            canvas.restore();
                            for (int i16 = 0; i16 < childCount2; i16++) {
                                View childAt4 = t77Var2.getChildAt(i16);
                                if (childAt4 instanceof ec2) {
                                    ec2 ec2Var3 = (ec2) childAt4;
                                    if (ec2Var3.getCurrentMessagesGroup() == t57Var4) {
                                        int left = ec2Var3.getLeft();
                                        int top = ec2Var3.getTop();
                                        childAt4.setPivotX(((f5 - f3) / 2.0f) + (f3 - left));
                                        childAt4.setPivotY(((f8 - f7) / 2.0f) + (f7 - top));
                                    }
                                }
                            }
                        }
                    }
                    i15 = i3 + 1;
                    canvas2 = canvas;
                    t77Var3 = t77Var2;
                    x77Var2 = x77Var;
                    arrayList6 = arrayList5;
                    z2 = true;
                }
            }
            i12++;
            canvas2 = canvas;
            t77Var3 = t77Var3;
            x77Var2 = x77Var2;
            z = false;
            z2 = true;
        }
        ArrayList arrayList7 = arrayList;
        t77 t77Var4 = t77Var3;
        x77 x77Var3 = x77Var2;
        float f9 = 0.0f;
        super.dispatchDraw(canvas);
        int childCount3 = getChildCount();
        t57 t57Var5 = null;
        int i17 = 0;
        while (i17 < childCount3) {
            View childAt5 = getChildAt(i17);
            if (childAt5 instanceof ec2) {
                ec2 ec2Var4 = (ec2) childAt5;
                t57 currentMessagesGroup4 = ec2Var4.getCurrentMessagesGroup();
                if (currentMessagesGroup4 == null) {
                    i2 = i;
                    f = f9;
                    x77Var3.h(ec2Var4.getBoundsLeft(), ec2Var4.getY(), ec2Var4.getBoundsRight(), ec2Var4.getY() + ec2Var4.getHeight(), canvas);
                } else if (currentMessagesGroup4 != t57Var5) {
                    i2 = i;
                    f = f9;
                }
                t57Var5 = currentMessagesGroup4;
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
            if (i19 != 2 || t77Var4.W1) {
                int i20 = 0;
                while (i20 < childCount3) {
                    View childAt6 = t77Var4.getChildAt(i20);
                    if (childAt6 instanceof ec2) {
                        ec2 ec2Var5 = (ec2) childAt6;
                        if (childAt6.getY() <= t77Var4.getHeight() && childAt6.getY() + childAt6.getHeight() >= f10 && (currentMessagesGroup = ec2Var5.getCurrentMessagesGroup()) != null) {
                            s57 s57Var3 = currentMessagesGroup.m;
                            int i21 = i19 == 0 ? 1 : 1;
                            if ((i19 != i21 || s57Var3.i) && ((i19 != 0 || !ec2Var5.getMessageObject().Z) && (i19 != 1 || ec2Var5.getMessageObject().Z))) {
                                boolean z5 = ec2Var5.Ma;
                                if (i19 != 2 ? !z5 : z5) {
                                    arrayList3 = arrayList7;
                                    if (!arrayList3.contains(currentMessagesGroup)) {
                                        s57Var3.a = 0;
                                        s57Var3.b = 0;
                                        s57Var3.c = 0;
                                        s57Var3.d = 0;
                                        s57Var3.l = false;
                                        s57Var3.k = false;
                                        s57Var3.m = ec2Var5;
                                        arrayList3.add(currentMessagesGroup);
                                    }
                                    s57Var3.k = ec2Var5.L2();
                                    s57Var3.l = ec2Var5.K2();
                                    int x3 = (int) (ec2Var5.getX() + ec2Var5.getBackgroundDrawableLeft());
                                    int x4 = (int) (ec2Var5.getX() + ec2Var5.getBackgroundDrawableRight());
                                    int y3 = (int) (ec2Var5.getY() + ec2Var5.getPaddingTop() + ec2Var5.getBackgroundDrawableTop());
                                    int y4 = (int) (ec2Var5.getY() + ec2Var5.getPaddingTop() + ec2Var5.getBackgroundDrawableBottom());
                                    if ((ec2Var5.getCurrentPosition().l & 4) == 0) {
                                        y3 -= gl.M(10.0f);
                                    }
                                    if ((ec2Var5.getCurrentPosition().l & 8) == 0) {
                                        y4 += gl.M(10.0f);
                                    }
                                    if (ec2Var5.Ma) {
                                        s57Var3.m = ec2Var5;
                                    }
                                    int i22 = s57Var3.b;
                                    if (i22 == 0 || y3 < i22) {
                                        s57Var3.b = y3;
                                    }
                                    int i23 = s57Var3.d;
                                    if (i23 == 0 || y4 > i23) {
                                        s57Var3.d = y4;
                                    }
                                    int i24 = s57Var3.a;
                                    if (i24 == 0 || x3 < i24) {
                                        s57Var3.a = x3;
                                    }
                                    int i25 = s57Var3.c;
                                    if (i25 == 0 || x4 > i25) {
                                        s57Var3.c = x4;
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
                    s57 s57Var4 = ((t57) arrayList2.get(i26)).m;
                    float U12 = s57Var4.m.U1(true);
                    float f11 = s57Var4.a + U12 + s57Var4.e;
                    float f12 = s57Var4.b + s57Var4.f;
                    float f13 = s57Var4.c + U12 + s57Var4.g;
                    float f14 = s57Var4.d + s57Var4.h;
                    if (f12 < (-gl.M(20.0f))) {
                        f12 = -gl.M(20.0f);
                    }
                    if (f14 > gl.M(20.0f) + t77Var4.getMeasuredHeight()) {
                        f14 = gl.M(20.0f) + t77Var4.getMeasuredHeight();
                    }
                    float f15 = f14;
                    x77 x77Var4 = x77Var3;
                    x77Var4.h(f11, f12, f13, f15, canvas);
                    x77Var3 = x77Var4;
                    s57Var4.m = null;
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
        RectF rectF2 = gl.P;
        rectF2.set(f10, getScrollY(), getWidth(), gl.M(14.0f) + getScrollY());
        zm3 zm3Var = this.i3;
        zm3Var.r(canvas, rectF2, 1, d);
        rectF2.set(f10, (getHeight() + getScrollY()) - gl.M(14.0f), getWidth(), getHeight() + getScrollY());
        zm3Var.r(canvas, rectF2, i18, d2);
        canvas.restore();
        canvas.restore();
        canvas.restore();
    }

    @Override // l99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ec2 ec2Var;
        x77 x77Var = this.j3;
        if (x77Var.w && ((view == (ec2Var = x77Var.Q) && ec2Var != null && ec2Var.getCurrentPosition() == null) || view == x77Var.X)) {
            return false;
        }
        if (!(view instanceof ec2)) {
            return true;
        }
        ec2 ec2Var2 = (ec2) view;
        ec2Var2.setInvalidatesParent(true);
        ec2Var2.S0(canvas);
        canvas.save();
        canvas.translate(ec2Var2.getX(), ec2Var2.getY());
        canvas.scale(ec2Var2.getScaleX(), ec2Var2.getScaleY(), ec2Var2.getPivotX(), ec2Var2.getPivotY());
        if (ec2Var2.L0() && ec2Var2.getCurrentPosition() == null) {
            canvas.save();
            canvas.translate(0.0f, ec2Var2.getPaddingTop());
            ec2Var2.M0(canvas, true, false);
            canvas.restore();
        }
        canvas.restore();
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.save();
        canvas.translate(ec2Var2.getX(), ec2Var2.getY() + ec2Var2.getPaddingTop());
        canvas.scale(ec2Var2.getScaleX(), ec2Var2.getScaleY(), ec2Var2.getPivotX(), ec2Var2.getPivotY());
        if (ec2Var2.getCurrentPosition() != null && (((ec2Var2.getCurrentPosition().l & ec2Var2.G()) != 0 && (ec2Var2.getCurrentPosition().l & 1) != 0) || (ec2Var2.getCurrentMessagesGroup() != null && ec2Var2.getCurrentMessagesGroup().i))) {
            ec2Var2.Q0(ec2Var2.getAlpha(), canvas, false);
        }
        if (ec2Var2.getCurrentPosition() != null && (((ec2Var2.getCurrentPosition().l & 8) != 0 && (ec2Var2.getCurrentPosition().l & 1) != 0) || (ec2Var2.getCurrentMessagesGroup() != null && ec2Var2.getCurrentMessagesGroup().i))) {
            ec2Var2.q1(canvas, ec2Var2.getAlpha(), null);
            ec2Var2.V0(canvas, ec2Var2.getAlpha());
        }
        if (ec2Var2.getCurrentPosition() != null) {
            ec2Var2.h1(canvas, ec2Var2.getAlpha());
        }
        if (ec2Var2.getCurrentPosition() == null || ec2Var2.getCurrentPosition().h) {
            ec2Var2.A1(ec2Var2.getAlpha(), canvas, true);
        }
        ec2Var2.i1(canvas);
        ec2Var2.getTransitionParams().d();
        canvas.restore();
        ec2Var2.setInvalidatesParent(false);
        return drawChild;
    }

    @Override // l99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getTop() != 0 && (childAt instanceof w77)) {
                w77 w77Var = (w77) childAt;
                w77Var.Md = childAt.getTop();
                w77Var.Nd = childAt.getBottom();
                w77Var.Od = w77Var.getMessageObject().e1();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // l99, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        x77 x77Var = this.j3;
        int M = gl.M(x77Var.N.isEmpty() ? -6.0f : 48.0f);
        ViewGroup viewGroup = x77Var.Z;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, ((gl.q.y - (M + (viewGroup == null ? 0 : viewGroup.getMeasuredHeight()))) - gl.M(8.0f)) - x77Var.d.b), TLObject.FLAG_31));
        int max = Math.max(gl.M(12.0f) + (x77Var.p0 ? x77Var.Y : x77Var.W.l()), -((gl.M(7.0f) + x77Var.r0[0]) - getMeasuredWidth()));
        float max2 = Math.max(1, getMeasuredWidth() - max) / Math.max(1, ((getMeasuredWidth() - max) - gl.M(8.0f)) + Math.max(0, x77Var.O - ((getMeasuredWidth() - max) - gl.M((x77Var.P.i() ? 0 : 40) + 8))));
        setPivotX(getMeasuredWidth());
        setPivotY(getMeasuredHeight());
        setScaleX(max2);
        setScaleY(max2);
    }
}
