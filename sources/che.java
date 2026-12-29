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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class che extends View {
    public static final pge a0 = new pge(0);
    public static final pge b0 = new pge(1);
    public static final pge c0 = new pge(3);
    public static final pge d0 = new pge(4);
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
    public final bhe T;
    public final ArrayList U;
    public boolean V;
    public final tz0 W;
    public final yje a;
    public int b;
    public final tge c;
    public final tge d;
    public int e;
    public boolean f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public che(Context context, bhe bheVar, yje yjeVar) {
        super(context);
        this.c = new tge(this, true);
        this.d = new tge(this, false);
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
        this.a = yjeVar;
        setRowCount(TLObject.FLAG_31);
        setColumnCount(TLObject.FLAG_31);
        setOrientation(0);
        setUseDefaultMargins(false);
        setAlignmentMode(1);
        setRowOrderPreserved(true);
        setColumnOrderPreserved(true);
        this.T = bheVar;
        tz0 tz0Var = new tz0(this, this);
        this.W = tz0Var;
        cif.l(this, tz0Var);
    }

    public static void h(String str) {
        throw new IllegalArgumentException(str.concat(". "));
    }

    public static void l(yge ygeVar, int i, int i2, int i3, int i4) {
        xge xgeVar = new xge(i, i2 + i);
        ahe aheVar = ygeVar.a;
        ygeVar.a = new ahe(aheVar.a, xgeVar, aheVar.c, aheVar.d);
        xge xgeVar2 = new xge(i3, i4 + i3);
        ahe aheVar2 = ygeVar.b;
        ygeVar.b = new ahe(aheVar2.a, xgeVar2, aheVar2.c, aheVar2.d);
    }

    public final void b(int i, int i2, int i3, int i4) {
        ArrayList arrayList = this.U;
        wge wgeVar = new wge(this, arrayList.size());
        yge ygeVar = new yge();
        xge xgeVar = new xge(i2, i4 + i2);
        pge pgeVar = d0;
        ygeVar.a = new ahe(false, xgeVar, pgeVar, 0.0f);
        ygeVar.b = new ahe(false, new xge(i, i3 + i), pgeVar, 0.0f);
        wgeVar.a = ygeVar;
        wgeVar.j = i2;
        arrayList.add(wgeVar);
        i();
    }

    public final void c(ikc ikcVar, int i, int i2, int i3) {
        if (i3 == 0) {
            i3 = 1;
        }
        ArrayList arrayList = this.U;
        wge wgeVar = new wge(this, arrayList.size());
        wgeVar.c = ikcVar;
        yge ygeVar = new yge();
        int i4 = ikcVar.rowspan;
        if (i4 == 0) {
            i4 = 1;
        }
        xge xgeVar = new xge(i2, i4 + i2);
        pge pgeVar = d0;
        ygeVar.a = new ahe(false, xgeVar, pgeVar, 0.0f);
        ygeVar.b = new ahe(false, new xge(i, i3 + i), pgeVar, 1.0f);
        wgeVar.a = ygeVar;
        wgeVar.j = i2;
        arrayList.add(wgeVar);
        if (ikcVar.rowspan > 1) {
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
            yge ygeVar = e(i7).a;
            ahe aheVar = z ? ygeVar.a : ygeVar.b;
            xge xgeVar = aheVar.b;
            boolean z2 = aheVar.a;
            int a = xgeVar.a();
            if (a <= 0 || a > 1024) {
                h("Table row or column span out of bounds");
                throw null;
            }
            if (z2) {
                i5 = xgeVar.a;
            }
            ahe aheVar2 = z ? ygeVar.b : ygeVar.a;
            xge xgeVar2 = aheVar2.b;
            int a2 = xgeVar2.a();
            int i8 = xgeVar2.a;
            if (a2 > 0) {
                th = null;
                if (xgeVar2.a() <= 1024) {
                    boolean z3 = aheVar2.a;
                    int a3 = xgeVar2.a();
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
                        l(ygeVar, i5, a, i6, a3);
                    } else {
                        l(ygeVar, i6, a3, i5, a);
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

    public final wge e(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.U;
        if (i < arrayList.size()) {
            return (wge) arrayList.get(i);
        }
        return null;
    }

    public final int f(wge wgeVar, boolean z, boolean z2) {
        int[] iArr;
        if (this.h == 1) {
            return g(wgeVar, z, z2);
        }
        tge tgeVar = z ? this.c : this.d;
        if (z2) {
            if (tgeVar.j == null) {
                tgeVar.j = new int[tgeVar.e() + 1];
            }
            if (!tgeVar.k) {
                tgeVar.b(true);
                tgeVar.k = true;
            }
            iArr = tgeVar.j;
        } else {
            if (tgeVar.l == null) {
                tgeVar.l = new int[tgeVar.e() + 1];
            }
            if (!tgeVar.m) {
                tgeVar.b(false);
                tgeVar.m = true;
            }
            iArr = tgeVar.l;
        }
        yge ygeVar = wgeVar.a;
        xge xgeVar = (z ? ygeVar.b : ygeVar.a).b;
        return iArr[z2 ? xgeVar.a : xgeVar.b];
    }

    public final int g(wge wgeVar, boolean z, boolean z2) {
        ahe aheVar;
        tge tgeVar;
        yge ygeVar = wgeVar.a;
        int i = z ? z2 ? ((ViewGroup.MarginLayoutParams) ygeVar).leftMargin : ((ViewGroup.MarginLayoutParams) ygeVar).rightMargin : z2 ? ((ViewGroup.MarginLayoutParams) ygeVar).topMargin : ((ViewGroup.MarginLayoutParams) ygeVar).bottomMargin;
        if (i != Integer.MIN_VALUE) {
            return i;
        }
        if (!this.f) {
            return 0;
        }
        if (z) {
            aheVar = ygeVar.b;
            tgeVar = this.c;
        } else {
            aheVar = ygeVar.a;
            tgeVar = this.d;
        }
        xge xgeVar = aheVar.b;
        if ((z && this.M) != z2) {
            return 0;
        }
        tgeVar.e();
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
        tge tgeVar = this.c;
        tgeVar.k();
        tge tgeVar2 = this.d;
        tgeVar2.k();
        if (tgeVar == null || tgeVar2 == null) {
            return;
        }
        tgeVar.l();
        tgeVar2.l();
    }

    public final void j(wge wgeVar, int i, int i2, boolean z) {
        wgeVar.d(f(wgeVar, true, false) + f(wgeVar, true, true) + i, f(wgeVar, false, false) + f(wgeVar, false, true) + i2, z);
    }

    public final void k(int i, boolean z) {
        int i2;
        int i3;
        TextPaint textPaint;
        CharSequence charSequence;
        nge b;
        bhe bheVar = this.T;
        int i4 = 0;
        if (!z || !this.V || this.e != 0) {
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                wge e = e(i5);
                yge ygeVar = e.a;
                if (z) {
                    float size = View.MeasureSpec.getSize(i);
                    e.e(bheVar.k(e.c, this.b == 2 ? ((int) (size / 2.0f)) - (this.w << 2) : (int) (size / 1.5f)));
                    if (e.b != null) {
                        ((ViewGroup.MarginLayoutParams) ygeVar).height = Math.max(this.x, e.f + this.r + this.s);
                        int b2 = e.b.b();
                        i2 = b2 > 0 ? ((ViewGroup.MarginLayoutParams) ygeVar).height * b2 : e.e + (this.w << 1);
                        ((ViewGroup.MarginLayoutParams) ygeVar).width = i2;
                    } else {
                        ((ViewGroup.MarginLayoutParams) ygeVar).width = 0;
                        ((ViewGroup.MarginLayoutParams) ygeVar).height = 0;
                        i2 = 0;
                    }
                    j(e, i2, ((ViewGroup.MarginLayoutParams) ygeVar).height, true);
                } else {
                    boolean z2 = this.e == 0;
                    ahe aheVar = z2 ? ygeVar.b : ygeVar.a;
                    ahe aheVar2 = ahe.e;
                    if (aheVar.a(z2) == d0) {
                        xge xgeVar = aheVar.b;
                        int[] g = (z2 ? this.c : this.d).g();
                        int f = (g[xgeVar.b] - g[xgeVar.a]) - (f(e, z2, false) + f(e, z2, true));
                        if (z2) {
                            vge vgeVar = e.b;
                            int b3 = vgeVar != null ? vgeVar.b() : 0;
                            if (b3 > 0) {
                                int e2 = y69.e(f, b3, 1);
                                ((ViewGroup.MarginLayoutParams) ygeVar).height = e2;
                                e.m = e2;
                            }
                            j(e, f, ((ViewGroup.MarginLayoutParams) ygeVar).height, false);
                        } else {
                            j(e, ((ViewGroup.MarginLayoutParams) ygeVar).width, f, false);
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
        nge[] ngeVarArr = new nge[childCount2];
        int i7 = 0;
        while (i7 < childCount2) {
            wge e3 = e(i7);
            yge ygeVar2 = e3.a;
            xge xgeVar2 = ygeVar2.b.b;
            e3.e(bheVar.k(e3.c, max));
            if (e3.b == null) {
                ((ViewGroup.MarginLayoutParams) ygeVar2).width = i4;
                ((ViewGroup.MarginLayoutParams) ygeVar2).height = i4;
                j(e3, i4, i4, true);
            } else {
                ((ViewGroup.MarginLayoutParams) ygeVar2).height = Math.max(this.x, e3.f + this.r + this.s);
                int b4 = e3.b.b();
                if (b4 > 0) {
                    int i8 = xgeVar2.a;
                    int a = xgeVar2.a();
                    int i9 = ((ViewGroup.MarginLayoutParams) ygeVar2).height * b4;
                    b = new nge();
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
                    b = i3i.b(charSequence, textPaint, xgeVar2.a, xgeVar2.a(), i6, max, e3.e);
                }
                ngeVarArr[i7] = b;
                arrayList.add(b);
            }
            i7++;
            i4 = 0;
        }
        int[] a3 = i3i.a(this.b, size2, 0, arrayList);
        for (int i10 = 0; i10 < childCount2; i10++) {
            wge e4 = e(i10);
            nge ngeVar = ngeVarArr[i10];
            if (ngeVar != null) {
                yge ygeVar3 = e4.a;
                if (e4.b.b() > 0) {
                    i3 = ngeVar.e;
                    ((ViewGroup.MarginLayoutParams) ygeVar3).width = i3;
                } else {
                    xge xgeVar3 = ygeVar3.b.b;
                    int i11 = 0;
                    for (int max3 = Math.max(0, xgeVar3.a); max3 < Math.min(this.b, xgeVar3.b); max3++) {
                        i11 += a3[max3];
                    }
                    int max4 = Math.max(1, i11 - i6);
                    if (e4.e > max4) {
                        e4.e(bheVar.k(e4.c, max4));
                        ((ViewGroup.MarginLayoutParams) ygeVar3).height = Math.max(this.x, e4.f + this.r + this.s);
                    }
                    i3 = e4.e + i6;
                    ((ViewGroup.MarginLayoutParams) ygeVar3).width = i3;
                }
                j(e4, i3, ((ViewGroup.MarginLayoutParams) ygeVar3).height, true);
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
        che cheVar = this;
        cheVar.d();
        tge tgeVar = cheVar.d;
        tge tgeVar2 = cheVar.c;
        if (tgeVar2 != null && tgeVar != null) {
            tgeVar2.l();
            tgeVar.l();
        }
        cheVar.b = 0;
        int childCount = cheVar.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            cheVar.b = Math.max(cheVar.b, cheVar.e(i7).a.b.b.b);
        }
        cheVar.k(i, true);
        if (cheVar.e == 0) {
            i3 = tgeVar2.i(i);
            if (cheVar.y) {
                i3 = Math.max(i3, View.MeasureSpec.getSize(i));
                tgeVar2.v.a = i3;
                tgeVar2.w.a = -i3;
                tgeVar2.q = false;
                tgeVar2.g();
            }
            cheVar.k(i, false);
            i4 = tgeVar.i(i2);
        } else {
            int i8 = tgeVar.i(i2);
            cheVar.k(i, false);
            i3 = tgeVar2.i(i);
            i4 = i8;
        }
        int max = Math.max(i4, cheVar.getSuggestedMinimumHeight());
        cheVar.setMeasuredDimension(i3, max);
        tgeVar2.v.a = i3;
        tgeVar2.w.a = -i3;
        tgeVar2.q = false;
        tgeVar2.g();
        tgeVar.v.a = max;
        tgeVar.w.a = -max;
        tgeVar.q = false;
        tgeVar.g();
        int[] g = tgeVar2.g();
        int[] g2 = tgeVar.g();
        int[] copyOf = Arrays.copyOf(g2, g2.length);
        ArrayList arrayList = cheVar.N;
        arrayList.clear();
        int i9 = g[g.length - 1];
        int childCount2 = cheVar.getChildCount();
        int i10 = 0;
        while (i10 < childCount2) {
            int i11 = i10;
            wge e = cheVar.e(i11);
            yge ygeVar = e.a;
            ahe aheVar = ygeVar.b;
            ahe aheVar2 = ygeVar.a;
            xge xgeVar = aheVar.b;
            xge xgeVar2 = aheVar2.b;
            int i12 = childCount2;
            int i13 = g[xgeVar.a];
            int i14 = g2[xgeVar2.a];
            int i15 = g[xgeVar.b];
            int i16 = g2[xgeVar2.b];
            int i17 = i15 - i13;
            int i18 = i16 - i14;
            int i19 = e.k;
            tge tgeVar3 = tgeVar;
            int i20 = e.l;
            pge a = aheVar.a(true);
            pge a2 = aheVar2.a(false);
            cc7 f = tgeVar2.f();
            uge ugeVar = (uge) ((Object[]) f.d)[((int[]) f.b)[i11]];
            cc7 f2 = tgeVar3.f();
            tge tgeVar4 = tgeVar2;
            uge ugeVar2 = (uge) ((Object[]) f2.d)[((int[]) f2.b)[i11]];
            int b = a.b(e, i17 - ugeVar.d(true));
            int b2 = a2.b(e, i18 - ugeVar2.d(true));
            int f3 = cheVar.f(e, true, true);
            int f4 = cheVar.f(e, false, true);
            int f5 = cheVar.f(e, true, false);
            int i21 = f3 + f5;
            int f6 = f4 + cheVar.f(e, false, false);
            int a3 = ugeVar.a(cheVar, e, a, i19 + i21, true);
            cheVar = this;
            int a4 = ugeVar2.a(cheVar, e, a2, i20 + f6, false);
            int c = a.c(i19, i17 - i21);
            int c2 = a2.c(i20, i18 - f6);
            int i22 = i13 + b + a3;
            int i23 = !cheVar.M ? f3 + i22 : ((i9 - c) - f5) - i22;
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
                    xge xgeVar3 = e.a.a.b;
                    if (xgeVar3.b - xgeVar3.a <= 1) {
                        ArrayList arrayList2 = cheVar.O;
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
            tgeVar = tgeVar3;
            childCount2 = i12;
            tgeVar2 = tgeVar4;
        }
        int size2 = arrayList.size();
        int i27 = 0;
        while (i27 < size2) {
            wge wgeVar = (wge) arrayList.get(i27);
            int i28 = wgeVar.l;
            int i29 = wgeVar.d;
            int i30 = i28 - wgeVar.m;
            ArrayList arrayList3 = cheVar.U;
            int size3 = arrayList3.size();
            for (int i31 = i29 + 1; i31 < size3; i31++) {
                wge wgeVar2 = (wge) arrayList3.get(i31);
                if (wgeVar.a.a.b.a != wgeVar2.a.a.b.a) {
                    break;
                }
                int i32 = wgeVar.m;
                int i33 = wgeVar2.m;
                if (i32 < i33) {
                    z = true;
                    break;
                }
                int i34 = wgeVar2.l - i33;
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
                    wge wgeVar3 = (wge) arrayList3.get(i35);
                    if (wgeVar.a.a.b.a != wgeVar3.a.a.b.a) {
                        break;
                    }
                    int i36 = wgeVar.m;
                    int i37 = wgeVar3.m;
                    if (i36 < i37) {
                        z = true;
                        break;
                    }
                    int i38 = wgeVar3.l - i37;
                    if (i38 > 0) {
                        i30 = Math.min(i30, i38);
                    }
                    i35--;
                }
            }
            if (!z) {
                wgeVar.l = wgeVar.m;
                wgeVar.g();
                max -= i30;
                int i39 = wgeVar.a.a.b.a;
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
                    wge wgeVar4 = (wge) arrayList3.get(i42);
                    if (wgeVar == wgeVar4) {
                        i5 = i42;
                    } else {
                        int i43 = wgeVar.a.a.b.a;
                        int i44 = wgeVar4.a.a.b.a;
                        if (i43 == i44) {
                            if (wgeVar4.m != wgeVar4.l) {
                                arrayList.remove(wgeVar4);
                                if (wgeVar4.d < i29) {
                                    i41--;
                                }
                                i40--;
                            }
                            int i45 = wgeVar4.l - i30;
                            wgeVar4.l = i45;
                            i5 = i42;
                            wgeVar4.d(wgeVar4.k, i45, true);
                        } else {
                            i5 = i42;
                            if (i43 < i44) {
                                wgeVar4.q -= i30;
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
        int childCount3 = cheVar.getChildCount();
        for (int i46 = 0; i46 < childCount3; i46++) {
            wge e2 = cheVar.e(i46);
            cheVar.T.i(e2.b, e2.c());
            e2.n = e2.p;
            e2.o = e2.k;
        }
        cheVar.H = i9;
        cheVar.I = max;
        cheVar.J = copyOf;
        cheVar.setMeasuredDimension(i9, max);
    }

    @Override // android.view.View
    public final void requestLayout() {
        tge tgeVar;
        super.requestLayout();
        tge tgeVar2 = this.c;
        if (tgeVar2 == null || (tgeVar = this.d) == null) {
            return;
        }
        tgeVar2.l();
        tgeVar.l();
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
        tge tgeVar = this.c;
        tgeVar.u = z;
        tgeVar.k();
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
            wge e = e(i3);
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
                wge e2 = e(i9);
                vge vgeVar = e2.b;
                int b = vgeVar != null ? vgeVar.b() : 0;
                if (b > 0) {
                    xge xgeVar = e2.a.a.b;
                    int max = Math.max(0, xgeVar.a);
                    int min = Math.min(i6, xgeVar.b);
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
                wge e3 = e(i16);
                xge xgeVar2 = e3.a.a.b;
                int max3 = Math.max(0, Math.min(i6, xgeVar2.a));
                int max4 = Math.max(max3, Math.min(i6, xgeVar2.b));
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
        tge tgeVar = this.d;
        tgeVar.u = z;
        tgeVar.k();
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
