// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.text.Layout;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class gee extends View {
    public static final tde a0 = new tde(0);
    public static final tde b0 = new tde(1);
    public static final tde c0 = new tde(3);
    public static final tde d0 = new tde(4);
    public int H;
    public int I;
    public int[] J;
    public boolean K;
    public boolean L;
    public boolean M;
    public final ArrayList N;
    public final ArrayList O;
    private Path P;
    private Path Q;
    public final RectF R;
    public final float[] S;
    public final fee T;
    public final ArrayList U;
    public boolean V;
    public final tz0 W;
    public final che a;
    public int b;
    public final xde c;
    public final xde d;
    public int e;
    public boolean f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public gee(Context context, fee feeVar, che cheVar) {
        super(context);
        this.c = new xde(this, true);
        this.d = new xde(this, false);
        this.e = 0;
        this.f = false;
        this.h = 1;
        this.n = 0;
        this.r = nm.M(8.0f);
        this.s = nm.M(9.0f);
        this.w = nm.M(12.0f);
        this.y = true;
        this.J = new int[0];
        this.N = new ArrayList();
        this.O = new ArrayList();
        this.P = new Path();
        this.Q = new Path();
        this.R = new RectF();
        this.S = new float[8];
        this.U = new ArrayList();
        this.a = cheVar;
        setRowCount(TLObject.FLAG_31);
        setColumnCount(TLObject.FLAG_31);
        setOrientation(0);
        setUseDefaultMargins(false);
        setAlignmentMode(1);
        setRowOrderPreserved(true);
        setColumnOrderPreserved(true);
        this.T = feeVar;
        tz0 tz0Var = new tz0(this, this);
        this.W = tz0Var;
        fef.l(this, tz0Var);
    }

    public static void h(String str) {
        throw new IllegalArgumentException(str.concat(". "));
    }

    public static void l(cee ceeVar, int i, int i2, int i3, int i4) {
        bee beeVar = new bee(i, i2 + i);
        eee eeeVar = ceeVar.a;
        ceeVar.a = new eee(eeeVar.a, beeVar, eeeVar.c, eeeVar.d);
        bee beeVar2 = new bee(i3, i4 + i3);
        eee eeeVar2 = ceeVar.b;
        ceeVar.b = new eee(eeeVar2.a, beeVar2, eeeVar2.c, eeeVar2.d);
    }

    public final void b(int i, int i2, int i3, int i4) {
        ArrayList arrayList = this.U;
        aee aeeVar = new aee(this, arrayList.size());
        cee ceeVar = new cee();
        bee beeVar = new bee(i2, i4 + i2);
        tde tdeVar = d0;
        ceeVar.a = new eee(false, beeVar, tdeVar, 0.0f);
        ceeVar.b = new eee(false, new bee(i, i3 + i), tdeVar, 0.0f);
        aeeVar.a = ceeVar;
        aeeVar.j = i2;
        arrayList.add(aeeVar);
        i();
    }

    public final void c(qhc qhcVar, int i, int i2, int i3) {
        if (i3 == 0) {
            i3 = 1;
        }
        ArrayList arrayList = this.U;
        aee aeeVar = new aee(this, arrayList.size());
        aeeVar.c = qhcVar;
        cee ceeVar = new cee();
        int i4 = qhcVar.rowspan;
        if (i4 == 0) {
            i4 = 1;
        }
        bee beeVar = new bee(i2, i4 + i2);
        tde tdeVar = d0;
        ceeVar.a = new eee(false, beeVar, tdeVar, 0.0f);
        ceeVar.b = new eee(false, new bee(i, i3 + i), tdeVar, 1.0f);
        aeeVar.a = ceeVar;
        aeeVar.j = i2;
        arrayList.add(aeeVar);
        if (qhcVar.rowspan > 1) {
            this.O.add(new PointF(i2, i2 + r10));
        }
        i();
    }

    public final void d() {
        Throwable th;
        int i = this.n;
        if (i != 0) {
            int childCount = getChildCount();
            int i2 = 1;
            for (int i3 = 0; i3 < childCount; i3++) {
                i2 = (i2 * 31) + e(i3).a.hashCode();
            }
            if (i != i2) {
                i();
                d();
                return;
            }
            return;
        }
        boolean z = this.e == 0;
        int i4 = (z ? this.c : this.d).b;
        if (i4 == Integer.MIN_VALUE) {
            i4 = 0;
        }
        if (i4 < 0 || i4 > 1024) {
            h("Table grid count out of bounds");
            throw null;
        }
        int[] iArr = new int[i4];
        int childCount2 = getChildCount();
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < childCount2; i7++) {
            cee ceeVar = e(i7).a;
            eee eeeVar = z ? ceeVar.a : ceeVar.b;
            bee beeVar = eeeVar.b;
            boolean z2 = eeeVar.a;
            int a = beeVar.a();
            if (a <= 0 || a > 1024) {
                h("Table row or column span out of bounds");
                throw null;
            }
            if (z2) {
                i5 = beeVar.a;
            }
            eee eeeVar2 = z ? ceeVar.b : ceeVar.a;
            bee beeVar2 = eeeVar2.b;
            int a2 = beeVar2.a();
            int i8 = beeVar2.a;
            if (a2 > 0) {
                th = null;
                if (beeVar2.a() <= 1024) {
                    boolean z3 = eeeVar2.a;
                    int a3 = beeVar2.a();
                    if (i4 != 0) {
                        a3 = Math.min(a3, i4 - (z3 ? Math.min(i8, i4) : 0));
                    }
                    if (z3) {
                        i6 = i8;
                    }
                    if (i4 != 0) {
                        if (!z2 || !z3) {
                            while (true) {
                                int i9 = i6 + a3;
                                if (i9 <= i4) {
                                    for (int i10 = i6; i10 < i9; i10++) {
                                        if (iArr[i10] <= i5) {
                                        }
                                    }
                                    break;
                                }
                                if (z3) {
                                    i5++;
                                } else if (i9 <= i4) {
                                    i6++;
                                } else {
                                    i5++;
                                    i6 = 0;
                                }
                            }
                        }
                        Arrays.fill(iArr, Math.min(i6, i4), Math.min(i6 + a3, i4), i5 + a);
                    }
                    if (z) {
                        l(ceeVar, i5, a, i6, a3);
                    } else {
                        l(ceeVar, i6, a3, i5, a);
                    }
                    i6 += a3;
                }
            } else {
                th = null;
            }
            h("Table row or column span out of bounds");
            throw th;
        }
        int childCount3 = getChildCount();
        int i11 = 1;
        for (int i12 = 0; i12 < childCount3; i12++) {
            i11 = (i11 * 31) + e(i12).a.hashCode();
        }
        this.n = i11;
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        tz0 tz0Var = this.W;
        if (tz0Var == null || !tz0Var.f(motionEvent)) {
            return super.dispatchHoverEvent(motionEvent);
        }
        return true;
    }

    public final aee e(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.U;
        if (i < arrayList.size()) {
            return (aee) arrayList.get(i);
        }
        return null;
    }

    public final int f(aee aeeVar, boolean z, boolean z2) {
        int[] iArr;
        if (this.h == 1) {
            return g(aeeVar, z, z2);
        }
        xde xdeVar = z ? this.c : this.d;
        if (z2) {
            if (xdeVar.j == null) {
                xdeVar.j = new int[xdeVar.e() + 1];
            }
            if (!xdeVar.k) {
                xdeVar.b(true);
                xdeVar.k = true;
            }
            iArr = xdeVar.j;
        } else {
            if (xdeVar.l == null) {
                xdeVar.l = new int[xdeVar.e() + 1];
            }
            if (!xdeVar.m) {
                xdeVar.b(false);
                xdeVar.m = true;
            }
            iArr = xdeVar.l;
        }
        cee ceeVar = aeeVar.a;
        bee beeVar = (z ? ceeVar.b : ceeVar.a).b;
        return iArr[z2 ? beeVar.a : beeVar.b];
    }

    public final int g(aee aeeVar, boolean z, boolean z2) {
        eee eeeVar;
        xde xdeVar;
        cee ceeVar = aeeVar.a;
        int i = z ? z2 ? ((ViewGroup.MarginLayoutParams) ceeVar).leftMargin : ((ViewGroup.MarginLayoutParams) ceeVar).rightMargin : z2 ? ((ViewGroup.MarginLayoutParams) ceeVar).topMargin : ((ViewGroup.MarginLayoutParams) ceeVar).bottomMargin;
        if (i != Integer.MIN_VALUE) {
            return i;
        }
        if (!this.f) {
            return 0;
        }
        if (z) {
            eeeVar = ceeVar.b;
            xdeVar = this.c;
        } else {
            eeeVar = ceeVar.a;
            xdeVar = this.d;
        }
        bee beeVar = eeeVar.b;
        if ((z && this.M) != z2) {
            return 0;
        }
        xdeVar.e();
        return 0;
    }

    public int getAlignmentMode() {
        return this.h;
    }

    public int getChildCount() {
        return this.U.size();
    }

    public int getColumnCount() {
        return this.c.e();
    }

    public int getOrientation() {
        return this.e;
    }

    public int getRenderHeight() {
        return this.I;
    }

    public int getRowCount() {
        return this.d.e();
    }

    public boolean getUseDefaultMargins() {
        return this.f;
    }

    public final void i() {
        this.n = 0;
        xde xdeVar = this.c;
        xdeVar.k();
        xde xdeVar2 = this.d;
        xdeVar2.k();
        if (xdeVar == null || xdeVar2 == null) {
            return;
        }
        xdeVar.l();
        xdeVar2.l();
    }

    public final void j(aee aeeVar, int i, int i2, boolean z) {
        aeeVar.d(f(aeeVar, true, false) + f(aeeVar, true, true) + i, f(aeeVar, false, false) + f(aeeVar, false, true) + i2, z);
    }

    public final void k(int i, boolean z) {
        int i2;
        int i3;
        TextPaint textPaint;
        CharSequence charSequence;
        rde b;
        fee feeVar = this.T;
        int i4 = 0;
        if (!z || !this.V || this.e != 0) {
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                aee e = e(i5);
                cee ceeVar = e.a;
                if (z) {
                    float size = View.MeasureSpec.getSize(i);
                    e.e(feeVar.k(e.c, this.b == 2 ? ((int) (size / 2.0f)) - (this.w << 2) : (int) (size / 1.5f)));
                    if (e.b != null) {
                        ((ViewGroup.MarginLayoutParams) ceeVar).height = Math.max(this.x, e.f + this.r + this.s);
                        int b2 = e.b.b();
                        i2 = b2 > 0 ? ((ViewGroup.MarginLayoutParams) ceeVar).height * b2 : e.e + (this.w << 1);
                        ((ViewGroup.MarginLayoutParams) ceeVar).width = i2;
                    } else {
                        ((ViewGroup.MarginLayoutParams) ceeVar).width = 0;
                        ((ViewGroup.MarginLayoutParams) ceeVar).height = 0;
                        i2 = 0;
                    }
                    j(e, i2, ((ViewGroup.MarginLayoutParams) ceeVar).height, true);
                } else {
                    boolean z2 = this.e == 0;
                    eee eeeVar = z2 ? ceeVar.b : ceeVar.a;
                    eee eeeVar2 = eee.e;
                    if (eeeVar.a(z2) == d0) {
                        bee beeVar = eeeVar.b;
                        int[] g = (z2 ? this.c : this.d).g();
                        int f = (g[beeVar.b] - g[beeVar.a]) - (f(e, z2, false) + f(e, z2, true));
                        if (z2) {
                            zde zdeVar = e.b;
                            int b3 = zdeVar != null ? zdeVar.b() : 0;
                            if (b3 > 0) {
                                int e2 = g59.e(f, b3, 1);
                                ((ViewGroup.MarginLayoutParams) ceeVar).height = e2;
                                e.m = e2;
                            }
                            j(e, f, ((ViewGroup.MarginLayoutParams) ceeVar).height, false);
                        } else {
                            j(e, ((ViewGroup.MarginLayoutParams) ceeVar).width, f, false);
                        }
                    }
                }
            }
            return;
        }
        int childCount2 = getChildCount();
        int size2 = View.MeasureSpec.getSize(i);
        int i6 = this.w << 1;
        int max = Math.max(1, (this.b > 1 ? Math.round(size2 * 0.8f) : size2) - i6);
        ArrayList arrayList = new ArrayList(childCount2);
        rde[] rdeVarArr = new rde[childCount2];
        int i7 = 0;
        while (i7 < childCount2) {
            aee e3 = e(i7);
            cee ceeVar2 = e3.a;
            bee beeVar2 = ceeVar2.b.b;
            e3.e(feeVar.k(e3.c, max));
            if (e3.b == null) {
                ((ViewGroup.MarginLayoutParams) ceeVar2).width = i4;
                ((ViewGroup.MarginLayoutParams) ceeVar2).height = i4;
                j(e3, i4, i4, true);
            } else {
                ((ViewGroup.MarginLayoutParams) ceeVar2).height = Math.max(this.x, e3.f + this.r + this.s);
                int b4 = e3.b.b();
                if (b4 > 0) {
                    int i8 = beeVar2.a;
                    int a = beeVar2.a();
                    int i9 = ((ViewGroup.MarginLayoutParams) ceeVar2).height * b4;
                    b = new rde();
                    b.a = i8;
                    b.b = Math.max(1, a);
                    b.g = true;
                    int max2 = Math.max(0, i9);
                    b.e = max2;
                    b.d = max2;
                } else {
                    Layout a2 = e3.b.a();
                    if (a2 != null) {
                        CharSequence text = a2.getText();
                        textPaint = a2.getPaint();
                        charSequence = text;
                    } else {
                        textPaint = null;
                        charSequence = null;
                    }
                    b = szh.b(charSequence, textPaint, beeVar2.a, beeVar2.a(), i6, max, e3.e);
                }
                rdeVarArr[i7] = b;
                arrayList.add(b);
            }
            i7++;
            i4 = 0;
        }
        int[] a3 = szh.a(this.b, size2, 0, arrayList);
        for (int i10 = 0; i10 < childCount2; i10++) {
            aee e4 = e(i10);
            rde rdeVar = rdeVarArr[i10];
            if (rdeVar != null) {
                cee ceeVar3 = e4.a;
                if (e4.b.b() > 0) {
                    i3 = rdeVar.e;
                    ((ViewGroup.MarginLayoutParams) ceeVar3).width = i3;
                } else {
                    bee beeVar3 = ceeVar3.b.b;
                    int i11 = 0;
                    for (int max3 = Math.max(0, beeVar3.a); max3 < Math.min(this.b, beeVar3.b); max3++) {
                        i11 += a3[max3];
                    }
                    int max4 = Math.max(1, i11 - i6);
                    if (e4.e > max4) {
                        e4.e(feeVar.k(e4.c, max4));
                        ((ViewGroup.MarginLayoutParams) ceeVar3).height = Math.max(this.x, e4.f + this.r + this.s);
                    }
                    i3 = e4.e + i6;
                    ((ViewGroup.MarginLayoutParams) ceeVar3).width = i3;
                }
                j(e4, i3, ((ViewGroup.MarginLayoutParams) ceeVar3).height, true);
            }
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            e(i).a(canvas, this, true);
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        d();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        boolean z;
        int i5;
        int i6;
        gee geeVar = this;
        geeVar.d();
        xde xdeVar = geeVar.d;
        xde xdeVar2 = geeVar.c;
        if (xdeVar2 != null && xdeVar != null) {
            xdeVar2.l();
            xdeVar.l();
        }
        geeVar.b = 0;
        int childCount = geeVar.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            geeVar.b = Math.max(geeVar.b, geeVar.e(i7).a.b.b.b);
        }
        geeVar.k(i, true);
        if (geeVar.e == 0) {
            i3 = xdeVar2.i(i);
            if (geeVar.y) {
                i3 = Math.max(i3, View.MeasureSpec.getSize(i));
                xdeVar2.v.a = i3;
                xdeVar2.w.a = -i3;
                xdeVar2.q = false;
                xdeVar2.g();
            }
            geeVar.k(i, false);
            i4 = xdeVar.i(i2);
        } else {
            int i8 = xdeVar.i(i2);
            geeVar.k(i, false);
            i3 = xdeVar2.i(i);
            i4 = i8;
        }
        int max = Math.max(i4, geeVar.getSuggestedMinimumHeight());
        geeVar.setMeasuredDimension(i3, max);
        xdeVar2.v.a = i3;
        xdeVar2.w.a = -i3;
        xdeVar2.q = false;
        xdeVar2.g();
        xdeVar.v.a = max;
        xdeVar.w.a = -max;
        xdeVar.q = false;
        xdeVar.g();
        int[] g = xdeVar2.g();
        int[] g2 = xdeVar.g();
        int[] copyOf = Arrays.copyOf(g2, g2.length);
        ArrayList arrayList = geeVar.N;
        arrayList.clear();
        int i9 = g[g.length - 1];
        int childCount2 = geeVar.getChildCount();
        int i10 = 0;
        while (i10 < childCount2) {
            int i11 = i10;
            aee e = geeVar.e(i11);
            cee ceeVar = e.a;
            eee eeeVar = ceeVar.b;
            eee eeeVar2 = ceeVar.a;
            bee beeVar = eeeVar.b;
            bee beeVar2 = eeeVar2.b;
            int i12 = childCount2;
            int i13 = g[beeVar.a];
            int i14 = g2[beeVar2.a];
            int i15 = g[beeVar.b];
            int i16 = g2[beeVar2.b];
            int i17 = i15 - i13;
            int i18 = i16 - i14;
            int i19 = e.k;
            xde xdeVar3 = xdeVar;
            int i20 = e.l;
            tde a = eeeVar.a(true);
            tde a2 = eeeVar2.a(false);
            wa7 f = xdeVar2.f();
            yde ydeVar = (yde) ((Object[]) f.d)[((int[]) f.b)[i11]];
            wa7 f2 = xdeVar3.f();
            xde xdeVar4 = xdeVar2;
            yde ydeVar2 = (yde) ((Object[]) f2.d)[((int[]) f2.b)[i11]];
            int b = a.b(e, i17 - ydeVar.d(true));
            int b2 = a2.b(e, i18 - ydeVar2.d(true));
            int f3 = geeVar.f(e, true, true);
            int f4 = geeVar.f(e, false, true);
            int f5 = geeVar.f(e, true, false);
            int i21 = f3 + f5;
            int f6 = f4 + geeVar.f(e, false, false);
            int a3 = ydeVar.a(geeVar, e, a, i19 + i21, true);
            geeVar = this;
            int a4 = ydeVar2.a(geeVar, e, a2, i20 + f6, false);
            int c = a.c(i19, i17 - i21);
            int c2 = a2.c(i20, i18 - f6);
            int i22 = i13 + b + a3;
            int i23 = !geeVar.M ? f3 + i22 : ((i9 - c) - f5) - i22;
            int i24 = i14 + b2 + a4 + f4;
            if (e.c != null) {
                if (c == e.k && c2 == e.l) {
                    i6 = 0;
                } else {
                    i6 = 0;
                    e.d(c, c2, false);
                }
                int i25 = e.m;
                if (i25 != 0 && i25 != c2) {
                    bee beeVar3 = e.a.a.b;
                    if (beeVar3.b - beeVar3.a <= 1) {
                        ArrayList arrayList2 = geeVar.O;
                        int size = arrayList2.size();
                        int i26 = i6;
                        while (true) {
                            if (i26 >= size) {
                                arrayList.add(e);
                                break;
                            }
                            PointF pointF = (PointF) arrayList2.get(i26);
                            float f7 = pointF.x;
                            float f8 = e.a.a.b.a;
                            if (f7 > f8 || pointF.y <= f8) {
                                i26++;
                            }
                        }
                    }
                }
            }
            e.p = i23;
            e.q = i24;
            i10 = i11 + 1;
            xdeVar = xdeVar3;
            childCount2 = i12;
            xdeVar2 = xdeVar4;
        }
        int size2 = arrayList.size();
        int i27 = 0;
        while (i27 < size2) {
            aee aeeVar = (aee) arrayList.get(i27);
            int i28 = aeeVar.l;
            int i29 = aeeVar.d;
            int i30 = i28 - aeeVar.m;
            ArrayList arrayList3 = geeVar.U;
            int size3 = arrayList3.size();
            for (int i31 = i29 + 1; i31 < size3; i31++) {
                aee aeeVar2 = (aee) arrayList3.get(i31);
                if (aeeVar.a.a.b.a != aeeVar2.a.a.b.a) {
                    break;
                }
                int i32 = aeeVar.m;
                int i33 = aeeVar2.m;
                if (i32 < i33) {
                    z = true;
                    break;
                }
                int i34 = aeeVar2.l - i33;
                if (i34 > 0) {
                    i30 = Math.min(i30, i34);
                }
            }
            z = false;
            if (!z) {
                int i35 = i29 - 1;
                while (true) {
                    if (i35 < 0) {
                        break;
                    }
                    aee aeeVar3 = (aee) arrayList3.get(i35);
                    if (aeeVar.a.a.b.a != aeeVar3.a.a.b.a) {
                        break;
                    }
                    int i36 = aeeVar.m;
                    int i37 = aeeVar3.m;
                    if (i36 < i37) {
                        z = true;
                        break;
                    }
                    int i38 = aeeVar3.l - i37;
                    if (i38 > 0) {
                        i30 = Math.min(i30, i38);
                    }
                    i35--;
                }
            }
            if (!z) {
                aeeVar.l = aeeVar.m;
                aeeVar.g();
                max -= i30;
                int i39 = aeeVar.a.a.b.a;
                while (true) {
                    i39++;
                    if (i39 >= copyOf.length) {
                        break;
                    } else {
                        copyOf[i39] = copyOf[i39] - i30;
                    }
                }
                int size4 = arrayList3.size();
                int i40 = size2;
                int i41 = i27;
                int i42 = 0;
                while (i42 < size4) {
                    aee aeeVar4 = (aee) arrayList3.get(i42);
                    if (aeeVar == aeeVar4) {
                        i5 = i42;
                    } else {
                        int i43 = aeeVar.a.a.b.a;
                        int i44 = aeeVar4.a.a.b.a;
                        if (i43 == i44) {
                            if (aeeVar4.m != aeeVar4.l) {
                                arrayList.remove(aeeVar4);
                                if (aeeVar4.d < i29) {
                                    i41--;
                                }
                                i40--;
                            }
                            int i45 = aeeVar4.l - i30;
                            aeeVar4.l = i45;
                            i5 = i42;
                            aeeVar4.d(aeeVar4.k, i45, true);
                        } else {
                            i5 = i42;
                            if (i43 < i44) {
                                aeeVar4.q -= i30;
                            }
                        }
                    }
                    i42 = i5 + 1;
                }
                i27 = i41;
                size2 = i40;
            }
            i27++;
        }
        int childCount3 = geeVar.getChildCount();
        for (int i46 = 0; i46 < childCount3; i46++) {
            aee e2 = geeVar.e(i46);
            geeVar.T.i(e2.b, e2.c());
            e2.n = e2.p;
            e2.o = e2.k;
        }
        geeVar.H = i9;
        geeVar.I = max;
        geeVar.J = copyOf;
        geeVar.setMeasuredDimension(i9, max);
    }

    @Override // android.view.View
    public final void requestLayout() {
        xde xdeVar;
        super.requestLayout();
        xde xdeVar2 = this.c;
        if (xdeVar2 == null || (xdeVar = this.d) == null) {
            return;
        }
        xdeVar2.l();
        xdeVar.l();
    }

    public void setAlignmentMode(int i) {
        this.h = i;
        requestLayout();
    }

    public void setBalancedColumns(boolean z) {
        if (this.V == z) {
            return;
        }
        this.V = z;
        requestLayout();
    }

    public void setColumnCount(int i) {
        this.c.n(i);
        i();
        requestLayout();
    }

    public void setColumnOrderPreserved(boolean z) {
        xde xdeVar = this.c;
        xdeVar.u = z;
        xdeVar.k();
        i();
        requestLayout();
    }

    public void setDrawLines(boolean z) {
        this.K = z;
    }

    public void setFillWidth(boolean z) {
        if (this.y == z) {
            return;
        }
        this.y = z;
        requestLayout();
    }

    public void setMinimumCellHeight(int i) {
        this.x = i;
        requestLayout();
    }

    public void setOrientation(int i) {
        if (this.e != i) {
            this.e = i;
            i();
            requestLayout();
        }
    }

    public void setRenderWidth(int i) {
        int i2;
        int measuredWidth = getMeasuredWidth();
        this.H = Math.max(measuredWidth, i);
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            aee e = e(i3);
            if (measuredWidth <= 0 || (i2 = this.H) == measuredWidth) {
                int i4 = e.n;
                int i5 = e.o + i4;
                e.p = i4;
                e.k = Math.max(0, i5 - i4);
                if (e.c != null && e.b != null) {
                    e.f();
                }
            } else {
                float f = measuredWidth;
                int round = Math.round((e.n * i2) / f);
                int round2 = Math.round(((e.n + e.o) * this.H) / f);
                e.p = round;
                e.k = Math.max(0, round2 - round);
                if (e.c != null && e.b != null) {
                    e.f();
                }
            }
        }
        int[] iArr = this.J;
        if (iArr.length < 2) {
            this.I = getMeasuredHeight();
        } else {
            int length = iArr.length;
            int i6 = length - 1;
            int[] iArr2 = new int[i6];
            int i7 = 0;
            while (i7 < i6) {
                int[] iArr3 = this.J;
                int i8 = i7 + 1;
                iArr2[i7] = iArr3[i8] - iArr3[i7];
                i7 = i8;
            }
            for (int i9 = 0; i9 < getChildCount(); i9++) {
                aee e2 = e(i9);
                zde zdeVar = e2.b;
                int b = zdeVar != null ? zdeVar.b() : 0;
                if (b > 0) {
                    bee beeVar = e2.a.a.b;
                    int max = Math.max(0, beeVar.a);
                    int min = Math.min(i6, beeVar.b);
                    if (max < min) {
                        int i10 = 0;
                        for (int i11 = max; i11 < min; i11++) {
                            i10 += iArr2[i11];
                        }
                        int max2 = Math.max(1, Math.round(e2.k / b)) - i10;
                        while (max < min && max2 > 0) {
                            int i12 = min - max;
                            int i13 = ((max2 + i12) - 1) / i12;
                            iArr2[max] = iArr2[max] + i13;
                            max2 -= i13;
                            max++;
                        }
                    }
                }
            }
            int[] iArr4 = new int[length];
            int i14 = 0;
            while (i14 < i6) {
                int i15 = i14 + 1;
                iArr4[i15] = iArr4[i14] + iArr2[i14];
                i14 = i15;
            }
            this.I = iArr4[i6];
            for (int i16 = 0; i16 < getChildCount(); i16++) {
                aee e3 = e(i16);
                bee beeVar2 = e3.a.a.b;
                int max3 = Math.max(0, Math.min(i6, beeVar2.a));
                int max4 = Math.max(max3, Math.min(i6, beeVar2.b));
                int i17 = iArr4[max3];
                int i18 = iArr4[max4];
                e3.q = i17;
                e3.l = Math.max(0, i18 - i17);
                if (e3.c != null) {
                    e3.g();
                }
                this.T.i(e3.b, e3.c());
            }
        }
        invalidate();
    }

    public void setRowCount(int i) {
        this.d.n(i);
        i();
        requestLayout();
    }

    public void setRowOrderPreserved(boolean z) {
        xde xdeVar = this.d;
        xdeVar.u = z;
        xdeVar.k();
        i();
        requestLayout();
    }

    public void setRtl(boolean z) {
        this.M = z;
    }

    public void setStriped(boolean z) {
        this.L = z;
    }

    public void setUseDefaultMargins(boolean z) {
        this.f = z;
        requestLayout();
    }
}
