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
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class rqb extends View {
    public static final dqb U = new dqb(0);
    public static final dqb V = new dqb(1);
    public static final dqb W = new dqb(3);
    public static final dqb a0 = new dqb(4);
    public int E;
    public int F;
    public int[] G;
    public boolean H;
    public boolean I;
    public boolean J;
    public final ArrayList K;
    public final ArrayList L;
    private Path M;
    private Path N;
    public final RectF O;
    public final float[] P;
    public final qqb Q;
    public final ArrayList R;
    public boolean S;
    public final pqb T;
    public final ttb a;
    public int b;
    public final hqb c;
    public final hqb d;
    public int e;
    public boolean f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public rqb(Context context, qqb qqbVar, ttb ttbVar) {
        super(context);
        this.c = new hqb(this, true);
        this.d = new hqb(this, false);
        this.e = 0;
        this.f = false;
        this.h = 1;
        this.n = 0;
        this.r = ul.M(8.0f);
        this.s = ul.M(9.0f);
        this.w = ul.M(12.0f);
        this.y = true;
        this.G = new int[0];
        this.K = new ArrayList();
        this.L = new ArrayList();
        this.M = new Path();
        this.N = new Path();
        this.O = new RectF();
        this.P = new float[8];
        this.R = new ArrayList();
        this.a = ttbVar;
        setRowCount(TLObject.FLAG_31);
        setColumnCount(TLObject.FLAG_31);
        setOrientation(0);
        setUseDefaultMargins(false);
        setAlignmentMode(1);
        setRowOrderPreserved(true);
        setColumnOrderPreserved(true);
        this.Q = qqbVar;
        pqb pqbVar = new pqb(this, this);
        this.T = pqbVar;
        gpc.l(this, pqbVar);
    }

    public static void h(String str) {
        throw new IllegalArgumentException(str.concat(". "));
    }

    public static void l(mqb mqbVar, int i, int i2, int i3, int i4) {
        lqb lqbVar = new lqb(i, i2 + i);
        oqb oqbVar = mqbVar.a;
        mqbVar.a = new oqb(oqbVar.a, lqbVar, oqbVar.c, oqbVar.d);
        lqb lqbVar2 = new lqb(i3, i4 + i3);
        oqb oqbVar2 = mqbVar.b;
        mqbVar.b = new oqb(oqbVar2.a, lqbVar2, oqbVar2.c, oqbVar2.d);
    }

    public final void b(int i, int i2, int i3, int i4) {
        ArrayList arrayList = this.R;
        kqb kqbVar = new kqb(this, arrayList.size());
        mqb mqbVar = new mqb();
        lqb lqbVar = new lqb(i2, i4 + i2);
        dqb dqbVar = a0;
        mqbVar.a = new oqb(false, lqbVar, dqbVar, 0.0f);
        mqbVar.b = new oqb(false, new lqb(i, i3 + i), dqbVar, 0.0f);
        kqbVar.a = mqbVar;
        kqbVar.j = i2;
        arrayList.add(kqbVar);
        i();
    }

    public final void c(TL_iv.pageTableCell pagetablecell, int i, int i2, int i3) {
        if (i3 == 0) {
            i3 = 1;
        }
        ArrayList arrayList = this.R;
        kqb kqbVar = new kqb(this, arrayList.size());
        kqbVar.c = pagetablecell;
        mqb mqbVar = new mqb();
        int i4 = pagetablecell.rowspan;
        if (i4 == 0) {
            i4 = 1;
        }
        lqb lqbVar = new lqb(i2, i4 + i2);
        dqb dqbVar = a0;
        mqbVar.a = new oqb(false, lqbVar, dqbVar, 0.0f);
        mqbVar.b = new oqb(false, new lqb(i, i3 + i), dqbVar, 1.0f);
        kqbVar.a = mqbVar;
        kqbVar.j = i2;
        arrayList.add(kqbVar);
        if (pagetablecell.rowspan > 1) {
            this.L.add(new PointF(i2, i2 + r10));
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
            mqb mqbVar = e(i7).a;
            oqb oqbVar = z ? mqbVar.a : mqbVar.b;
            lqb lqbVar = oqbVar.b;
            boolean z2 = oqbVar.a;
            int a = lqbVar.a();
            if (a <= 0 || a > 1024) {
                h("Table row or column span out of bounds");
                throw null;
            }
            if (z2) {
                i5 = lqbVar.a;
            }
            oqb oqbVar2 = z ? mqbVar.b : mqbVar.a;
            lqb lqbVar2 = oqbVar2.b;
            int a2 = lqbVar2.a();
            int i8 = lqbVar2.a;
            if (a2 > 0) {
                th = null;
                if (lqbVar2.a() <= 1024) {
                    boolean z3 = oqbVar2.a;
                    int a3 = lqbVar2.a();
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
                        l(mqbVar, i5, a, i6, a3);
                    } else {
                        l(mqbVar, i6, a3, i5, a);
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
        pqb pqbVar = this.T;
        if (pqbVar == null || !pqbVar.f(motionEvent)) {
            return super.dispatchHoverEvent(motionEvent);
        }
        return true;
    }

    public final kqb e(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.R;
        if (i < arrayList.size()) {
            return (kqb) arrayList.get(i);
        }
        return null;
    }

    public final int f(kqb kqbVar, boolean z, boolean z2) {
        int[] iArr;
        if (this.h == 1) {
            return g(kqbVar, z, z2);
        }
        hqb hqbVar = z ? this.c : this.d;
        if (z2) {
            if (hqbVar.j == null) {
                hqbVar.j = new int[hqbVar.e() + 1];
            }
            if (!hqbVar.k) {
                hqbVar.b(true);
                hqbVar.k = true;
            }
            iArr = hqbVar.j;
        } else {
            if (hqbVar.l == null) {
                hqbVar.l = new int[hqbVar.e() + 1];
            }
            if (!hqbVar.m) {
                hqbVar.b(false);
                hqbVar.m = true;
            }
            iArr = hqbVar.l;
        }
        mqb mqbVar = kqbVar.a;
        lqb lqbVar = (z ? mqbVar.b : mqbVar.a).b;
        return iArr[z2 ? lqbVar.a : lqbVar.b];
    }

    public final int g(kqb kqbVar, boolean z, boolean z2) {
        oqb oqbVar;
        hqb hqbVar;
        mqb mqbVar = kqbVar.a;
        int i = z ? z2 ? ((ViewGroup.MarginLayoutParams) mqbVar).leftMargin : ((ViewGroup.MarginLayoutParams) mqbVar).rightMargin : z2 ? ((ViewGroup.MarginLayoutParams) mqbVar).topMargin : ((ViewGroup.MarginLayoutParams) mqbVar).bottomMargin;
        if (i != Integer.MIN_VALUE) {
            return i;
        }
        if (!this.f) {
            return 0;
        }
        if (z) {
            oqbVar = mqbVar.b;
            hqbVar = this.c;
        } else {
            oqbVar = mqbVar.a;
            hqbVar = this.d;
        }
        lqb lqbVar = oqbVar.b;
        if ((z && this.J) != z2) {
            return 0;
        }
        hqbVar.e();
        return 0;
    }

    public int getAlignmentMode() {
        return this.h;
    }

    public int getChildCount() {
        return this.R.size();
    }

    public int getColumnCount() {
        return this.c.e();
    }

    public int getOrientation() {
        return this.e;
    }

    public int getRenderHeight() {
        return this.F;
    }

    public int getRowCount() {
        return this.d.e();
    }

    public boolean getUseDefaultMargins() {
        return this.f;
    }

    public final void i() {
        this.n = 0;
        hqb hqbVar = this.c;
        hqbVar.k();
        hqb hqbVar2 = this.d;
        hqbVar2.k();
        if (hqbVar == null || hqbVar2 == null) {
            return;
        }
        hqbVar.l();
        hqbVar2.l();
    }

    public final void j(kqb kqbVar, int i, int i2, boolean z) {
        kqbVar.d(f(kqbVar, true, false) + f(kqbVar, true, true) + i, f(kqbVar, false, false) + f(kqbVar, false, true) + i2, z);
    }

    public final void k(int i, boolean z) {
        int i2;
        int i3;
        TextPaint textPaint;
        CharSequence charSequence;
        bqb b;
        qqb qqbVar = this.Q;
        int i4 = 0;
        if (!z || !this.S || this.e != 0) {
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                kqb e = e(i5);
                mqb mqbVar = e.a;
                if (z) {
                    float size = View.MeasureSpec.getSize(i);
                    e.e(qqbVar.c(e.c, this.b == 2 ? ((int) (size / 2.0f)) - (this.w << 2) : (int) (size / 1.5f)));
                    if (e.b != null) {
                        ((ViewGroup.MarginLayoutParams) mqbVar).height = Math.max(this.x, e.f + this.r + this.s);
                        int b2 = e.b.b();
                        i2 = b2 > 0 ? ((ViewGroup.MarginLayoutParams) mqbVar).height * b2 : e.e + (this.w << 1);
                        ((ViewGroup.MarginLayoutParams) mqbVar).width = i2;
                    } else {
                        ((ViewGroup.MarginLayoutParams) mqbVar).width = 0;
                        ((ViewGroup.MarginLayoutParams) mqbVar).height = 0;
                        i2 = 0;
                    }
                    j(e, i2, ((ViewGroup.MarginLayoutParams) mqbVar).height, true);
                } else {
                    boolean z2 = this.e == 0;
                    oqb oqbVar = z2 ? mqbVar.b : mqbVar.a;
                    oqb oqbVar2 = oqb.e;
                    if (oqbVar.a(z2) == a0) {
                        lqb lqbVar = oqbVar.b;
                        int[] g = (z2 ? this.c : this.d).g();
                        int f = (g[lqbVar.b] - g[lqbVar.a]) - (f(e, z2, false) + f(e, z2, true));
                        if (z2) {
                            jqb jqbVar = e.b;
                            int b3 = jqbVar != null ? jqbVar.b() : 0;
                            if (b3 > 0) {
                                int max = Math.max(1, Math.round(f / b3));
                                ((ViewGroup.MarginLayoutParams) mqbVar).height = max;
                                e.m = max;
                            }
                            j(e, f, ((ViewGroup.MarginLayoutParams) mqbVar).height, false);
                        } else {
                            j(e, ((ViewGroup.MarginLayoutParams) mqbVar).width, f, false);
                        }
                    }
                }
            }
            return;
        }
        int childCount2 = getChildCount();
        int size2 = View.MeasureSpec.getSize(i);
        int i6 = this.w << 1;
        int max2 = Math.max(1, (this.b > 1 ? Math.round(size2 * 0.8f) : size2) - i6);
        ArrayList arrayList = new ArrayList(childCount2);
        bqb[] bqbVarArr = new bqb[childCount2];
        int i7 = 0;
        while (i7 < childCount2) {
            kqb e2 = e(i7);
            mqb mqbVar2 = e2.a;
            lqb lqbVar2 = mqbVar2.b.b;
            e2.e(qqbVar.c(e2.c, max2));
            if (e2.b == null) {
                ((ViewGroup.MarginLayoutParams) mqbVar2).width = i4;
                ((ViewGroup.MarginLayoutParams) mqbVar2).height = i4;
                j(e2, i4, i4, true);
            } else {
                ((ViewGroup.MarginLayoutParams) mqbVar2).height = Math.max(this.x, e2.f + this.r + this.s);
                int b4 = e2.b.b();
                if (b4 > 0) {
                    int i8 = lqbVar2.a;
                    int a = lqbVar2.a();
                    int i9 = ((ViewGroup.MarginLayoutParams) mqbVar2).height * b4;
                    b = new bqb();
                    b.a = i8;
                    b.b = Math.max(1, a);
                    b.g = true;
                    int max3 = Math.max(0, i9);
                    b.e = max3;
                    b.d = max3;
                } else {
                    Layout a2 = e2.b.a();
                    if (a2 != null) {
                        CharSequence text = a2.getText();
                        textPaint = a2.getPaint();
                        charSequence = text;
                    } else {
                        textPaint = null;
                        charSequence = null;
                    }
                    b = k8f.b(charSequence, textPaint, lqbVar2.a, lqbVar2.a(), i6, max2, e2.e);
                }
                bqbVarArr[i7] = b;
                arrayList.add(b);
            }
            i7++;
            i4 = 0;
        }
        int[] a3 = k8f.a(this.b, size2, 0, arrayList);
        for (int i10 = 0; i10 < childCount2; i10++) {
            kqb e3 = e(i10);
            bqb bqbVar = bqbVarArr[i10];
            if (bqbVar != null) {
                mqb mqbVar3 = e3.a;
                if (e3.b.b() > 0) {
                    i3 = bqbVar.e;
                    ((ViewGroup.MarginLayoutParams) mqbVar3).width = i3;
                } else {
                    lqb lqbVar3 = mqbVar3.b.b;
                    int i11 = 0;
                    for (int max4 = Math.max(0, lqbVar3.a); max4 < Math.min(this.b, lqbVar3.b); max4++) {
                        i11 += a3[max4];
                    }
                    int max5 = Math.max(1, i11 - i6);
                    if (e3.e > max5) {
                        e3.e(qqbVar.c(e3.c, max5));
                        ((ViewGroup.MarginLayoutParams) mqbVar3).height = Math.max(this.x, e3.f + this.r + this.s);
                    }
                    i3 = e3.e + i6;
                    ((ViewGroup.MarginLayoutParams) mqbVar3).width = i3;
                }
                j(e3, i3, ((ViewGroup.MarginLayoutParams) mqbVar3).height, true);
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
        rqb rqbVar = this;
        rqbVar.d();
        hqb hqbVar = rqbVar.d;
        hqb hqbVar2 = rqbVar.c;
        if (hqbVar2 != null && hqbVar != null) {
            hqbVar2.l();
            hqbVar.l();
        }
        rqbVar.b = 0;
        int childCount = rqbVar.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            rqbVar.b = Math.max(rqbVar.b, rqbVar.e(i7).a.b.b.b);
        }
        rqbVar.k(i, true);
        if (rqbVar.e == 0) {
            i3 = hqbVar2.i(i);
            if (rqbVar.y) {
                i3 = Math.max(i3, View.MeasureSpec.getSize(i));
                hqbVar2.v.a = i3;
                hqbVar2.w.a = -i3;
                hqbVar2.q = false;
                hqbVar2.g();
            }
            rqbVar.k(i, false);
            i4 = hqbVar.i(i2);
        } else {
            int i8 = hqbVar.i(i2);
            rqbVar.k(i, false);
            i3 = hqbVar2.i(i);
            i4 = i8;
        }
        int max = Math.max(i4, rqbVar.getSuggestedMinimumHeight());
        rqbVar.setMeasuredDimension(i3, max);
        hqbVar2.v.a = i3;
        hqbVar2.w.a = -i3;
        hqbVar2.q = false;
        hqbVar2.g();
        hqbVar.v.a = max;
        hqbVar.w.a = -max;
        hqbVar.q = false;
        hqbVar.g();
        int[] g = hqbVar2.g();
        int[] g2 = hqbVar.g();
        int[] copyOf = Arrays.copyOf(g2, g2.length);
        ArrayList arrayList = rqbVar.K;
        arrayList.clear();
        int i9 = g[g.length - 1];
        int childCount2 = rqbVar.getChildCount();
        int i10 = 0;
        while (i10 < childCount2) {
            int i11 = i10;
            kqb e = rqbVar.e(i11);
            mqb mqbVar = e.a;
            oqb oqbVar = mqbVar.b;
            oqb oqbVar2 = mqbVar.a;
            lqb lqbVar = oqbVar.b;
            lqb lqbVar2 = oqbVar2.b;
            int i12 = childCount2;
            int i13 = g[lqbVar.a];
            int i14 = g2[lqbVar2.a];
            int i15 = g[lqbVar.b];
            int i16 = g2[lqbVar2.b];
            int i17 = i15 - i13;
            int i18 = i16 - i14;
            int i19 = e.k;
            hqb hqbVar3 = hqbVar;
            int i20 = e.l;
            dqb a = oqbVar.a(true);
            dqb a2 = oqbVar2.a(false);
            ou9 f = hqbVar2.f();
            iqb iqbVar = (iqb) ((Object[]) f.d)[((int[]) f.b)[i11]];
            ou9 f2 = hqbVar3.f();
            hqb hqbVar4 = hqbVar2;
            iqb iqbVar2 = (iqb) ((Object[]) f2.d)[((int[]) f2.b)[i11]];
            int b = a.b(e, i17 - iqbVar.d(true));
            int b2 = a2.b(e, i18 - iqbVar2.d(true));
            int f3 = rqbVar.f(e, true, true);
            int f4 = rqbVar.f(e, false, true);
            int f5 = rqbVar.f(e, true, false);
            int i21 = f3 + f5;
            int f6 = f4 + rqbVar.f(e, false, false);
            int a3 = iqbVar.a(rqbVar, e, a, i19 + i21, true);
            rqbVar = this;
            int a4 = iqbVar2.a(rqbVar, e, a2, i20 + f6, false);
            int c = a.c(i19, i17 - i21);
            int c2 = a2.c(i20, i18 - f6);
            int i22 = i13 + b + a3;
            int f7 = !rqbVar.J ? f3 + i22 : xg4.f(i9, c, f5, i22);
            int i23 = i14 + b2 + a4 + f4;
            if (e.c != null) {
                if (c == e.k && c2 == e.l) {
                    i6 = 0;
                } else {
                    i6 = 0;
                    e.d(c, c2, false);
                }
                int i24 = e.m;
                if (i24 != 0 && i24 != c2) {
                    lqb lqbVar3 = e.a.a.b;
                    if (lqbVar3.b - lqbVar3.a <= 1) {
                        ArrayList arrayList2 = rqbVar.L;
                        int size = arrayList2.size();
                        int i25 = i6;
                        while (true) {
                            if (i25 >= size) {
                                arrayList.add(e);
                                break;
                            }
                            PointF pointF = (PointF) arrayList2.get(i25);
                            float f8 = pointF.x;
                            float f9 = e.a.a.b.a;
                            if (f8 > f9 || pointF.y <= f9) {
                                i25++;
                            }
                        }
                    }
                }
            }
            e.p = f7;
            e.q = i23;
            i10 = i11 + 1;
            hqbVar = hqbVar3;
            childCount2 = i12;
            hqbVar2 = hqbVar4;
        }
        int size2 = arrayList.size();
        int i26 = 0;
        while (i26 < size2) {
            kqb kqbVar = (kqb) arrayList.get(i26);
            int i27 = kqbVar.l;
            int i28 = kqbVar.d;
            int i29 = i27 - kqbVar.m;
            ArrayList arrayList3 = rqbVar.R;
            int size3 = arrayList3.size();
            for (int i30 = i28 + 1; i30 < size3; i30++) {
                kqb kqbVar2 = (kqb) arrayList3.get(i30);
                if (kqbVar.a.a.b.a != kqbVar2.a.a.b.a) {
                    break;
                }
                int i31 = kqbVar.m;
                int i32 = kqbVar2.m;
                if (i31 < i32) {
                    z = true;
                    break;
                }
                int i33 = kqbVar2.l - i32;
                if (i33 > 0) {
                    i29 = Math.min(i29, i33);
                }
            }
            z = false;
            if (!z) {
                int i34 = i28 - 1;
                while (true) {
                    if (i34 < 0) {
                        break;
                    }
                    kqb kqbVar3 = (kqb) arrayList3.get(i34);
                    if (kqbVar.a.a.b.a != kqbVar3.a.a.b.a) {
                        break;
                    }
                    int i35 = kqbVar.m;
                    int i36 = kqbVar3.m;
                    if (i35 < i36) {
                        z = true;
                        break;
                    }
                    int i37 = kqbVar3.l - i36;
                    if (i37 > 0) {
                        i29 = Math.min(i29, i37);
                    }
                    i34--;
                }
            }
            if (!z) {
                kqbVar.l = kqbVar.m;
                kqbVar.g();
                max -= i29;
                int i38 = kqbVar.a.a.b.a;
                while (true) {
                    i38++;
                    if (i38 >= copyOf.length) {
                        break;
                    } else {
                        copyOf[i38] = copyOf[i38] - i29;
                    }
                }
                int size4 = arrayList3.size();
                int i39 = size2;
                int i40 = i26;
                int i41 = 0;
                while (i41 < size4) {
                    kqb kqbVar4 = (kqb) arrayList3.get(i41);
                    if (kqbVar == kqbVar4) {
                        i5 = i41;
                    } else {
                        int i42 = kqbVar.a.a.b.a;
                        int i43 = kqbVar4.a.a.b.a;
                        if (i42 == i43) {
                            if (kqbVar4.m != kqbVar4.l) {
                                arrayList.remove(kqbVar4);
                                if (kqbVar4.d < i28) {
                                    i40--;
                                }
                                i39--;
                            }
                            int i44 = kqbVar4.l - i29;
                            kqbVar4.l = i44;
                            i5 = i41;
                            kqbVar4.d(kqbVar4.k, i44, true);
                        } else {
                            i5 = i41;
                            if (i42 < i43) {
                                kqbVar4.q -= i29;
                            }
                        }
                    }
                    i41 = i5 + 1;
                }
                i26 = i40;
                size2 = i39;
            }
            i26++;
        }
        int childCount3 = rqbVar.getChildCount();
        for (int i45 = 0; i45 < childCount3; i45++) {
            kqb e2 = rqbVar.e(i45);
            rqbVar.Q.k(e2.b, e2.c());
            e2.n = e2.p;
            e2.o = e2.k;
        }
        rqbVar.E = i9;
        rqbVar.F = max;
        rqbVar.G = copyOf;
        rqbVar.setMeasuredDimension(i9, max);
    }

    @Override // android.view.View
    public final void requestLayout() {
        hqb hqbVar;
        super.requestLayout();
        hqb hqbVar2 = this.c;
        if (hqbVar2 == null || (hqbVar = this.d) == null) {
            return;
        }
        hqbVar2.l();
        hqbVar.l();
    }

    public void setAlignmentMode(int i) {
        this.h = i;
        requestLayout();
    }

    public void setBalancedColumns(boolean z) {
        if (this.S == z) {
            return;
        }
        this.S = z;
        requestLayout();
    }

    public void setColumnCount(int i) {
        this.c.n(i);
        i();
        requestLayout();
    }

    public void setColumnOrderPreserved(boolean z) {
        hqb hqbVar = this.c;
        hqbVar.u = z;
        hqbVar.k();
        i();
        requestLayout();
    }

    public void setDrawLines(boolean z) {
        this.H = z;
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
        this.E = Math.max(measuredWidth, i);
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            kqb e = e(i3);
            if (measuredWidth <= 0 || (i2 = this.E) == measuredWidth) {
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
                int round2 = Math.round(((e.n + e.o) * this.E) / f);
                e.p = round;
                e.k = Math.max(0, round2 - round);
                if (e.c != null && e.b != null) {
                    e.f();
                }
            }
        }
        int[] iArr = this.G;
        if (iArr.length < 2) {
            this.F = getMeasuredHeight();
        } else {
            int length = iArr.length;
            int i6 = length - 1;
            int[] iArr2 = new int[i6];
            int i7 = 0;
            while (i7 < i6) {
                int[] iArr3 = this.G;
                int i8 = i7 + 1;
                iArr2[i7] = iArr3[i8] - iArr3[i7];
                i7 = i8;
            }
            for (int i9 = 0; i9 < getChildCount(); i9++) {
                kqb e2 = e(i9);
                jqb jqbVar = e2.b;
                int b = jqbVar != null ? jqbVar.b() : 0;
                if (b > 0) {
                    lqb lqbVar = e2.a.a.b;
                    int max = Math.max(0, lqbVar.a);
                    int min = Math.min(i6, lqbVar.b);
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
            this.F = iArr4[i6];
            for (int i16 = 0; i16 < getChildCount(); i16++) {
                kqb e3 = e(i16);
                lqb lqbVar2 = e3.a.a.b;
                int max3 = Math.max(0, Math.min(i6, lqbVar2.a));
                int max4 = Math.max(max3, Math.min(i6, lqbVar2.b));
                int i17 = iArr4[max3];
                int i18 = iArr4[max4];
                e3.q = i17;
                e3.l = Math.max(0, i18 - i17);
                if (e3.c != null) {
                    e3.g();
                }
                this.Q.k(e3.b, e3.c());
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
        hqb hqbVar = this.d;
        hqbVar.u = z;
        hqbVar.k();
        i();
        requestLayout();
    }

    public void setRtl(boolean z) {
        this.J = z;
    }

    public void setStriped(boolean z) {
        this.I = z;
    }

    public void setUseDefaultMargins(boolean z) {
        this.f = z;
        requestLayout();
    }
}
