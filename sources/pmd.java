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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class pmd extends View {
    public static final bmd a0 = new bmd(0);
    public static final bmd b0 = new bmd(1);
    public static final bmd c0 = new bmd(3);
    public static final bmd d0 = new bmd(4);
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
    public final omd T;
    public final ArrayList U;
    public boolean V;
    public final nmd W;
    public final qpd a;
    public int b;
    public final fmd c;
    public final fmd d;
    public int e;
    public boolean f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public pmd(Context context, omd omdVar, qpd qpdVar) {
        super(context);
        this.c = new fmd(this, true);
        this.d = new fmd(this, false);
        this.e = 0;
        this.f = false;
        this.h = 1;
        this.n = 0;
        this.r = an.M(8.0f);
        this.s = an.M(9.0f);
        this.w = an.M(12.0f);
        this.y = true;
        this.J = new int[0];
        this.N = new ArrayList();
        this.O = new ArrayList();
        this.P = new Path();
        this.Q = new Path();
        this.R = new RectF();
        this.S = new float[8];
        this.U = new ArrayList();
        this.a = qpdVar;
        setRowCount(TLObject.FLAG_31);
        setColumnCount(TLObject.FLAG_31);
        setOrientation(0);
        setUseDefaultMargins(false);
        setAlignmentMode(1);
        setRowOrderPreserved(true);
        setColumnOrderPreserved(true);
        this.T = omdVar;
        nmd nmdVar = new nmd(this, this);
        this.W = nmdVar;
        sne.l(this, nmdVar);
    }

    public static void h(String str) {
        throw new IllegalArgumentException(str.concat(". "));
    }

    public static void l(kmd kmdVar, int i, int i2, int i3, int i4) {
        jmd jmdVar = new jmd(i, i2 + i);
        mmd mmdVar = kmdVar.a;
        kmdVar.a = new mmd(mmdVar.a, jmdVar, mmdVar.c, mmdVar.d);
        jmd jmdVar2 = new jmd(i3, i4 + i3);
        mmd mmdVar2 = kmdVar.b;
        kmdVar.b = new mmd(mmdVar2.a, jmdVar2, mmdVar2.c, mmdVar2.d);
    }

    public final void b(int i, int i2, int i3, int i4) {
        ArrayList arrayList = this.U;
        imd imdVar = new imd(this, arrayList.size());
        kmd kmdVar = new kmd();
        jmd jmdVar = new jmd(i2, i4 + i2);
        bmd bmdVar = d0;
        kmdVar.a = new mmd(false, jmdVar, bmdVar, 0.0f);
        kmdVar.b = new mmd(false, new jmd(i, i3 + i), bmdVar, 0.0f);
        imdVar.a = kmdVar;
        imdVar.j = i2;
        arrayList.add(imdVar);
        i();
    }

    public final void c(TL_iv.pageTableCell pagetablecell, int i, int i2, int i3) {
        if (i3 == 0) {
            i3 = 1;
        }
        ArrayList arrayList = this.U;
        imd imdVar = new imd(this, arrayList.size());
        imdVar.c = pagetablecell;
        kmd kmdVar = new kmd();
        int i4 = pagetablecell.rowspan;
        if (i4 == 0) {
            i4 = 1;
        }
        jmd jmdVar = new jmd(i2, i4 + i2);
        bmd bmdVar = d0;
        kmdVar.a = new mmd(false, jmdVar, bmdVar, 0.0f);
        kmdVar.b = new mmd(false, new jmd(i, i3 + i), bmdVar, 1.0f);
        imdVar.a = kmdVar;
        imdVar.j = i2;
        arrayList.add(imdVar);
        if (pagetablecell.rowspan > 1) {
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
            kmd kmdVar = e(i7).a;
            mmd mmdVar = z ? kmdVar.a : kmdVar.b;
            jmd jmdVar = mmdVar.b;
            boolean z2 = mmdVar.a;
            int a = jmdVar.a();
            if (a <= 0 || a > 1024) {
                h("Table row or column span out of bounds");
                throw null;
            }
            if (z2) {
                i5 = jmdVar.a;
            }
            mmd mmdVar2 = z ? kmdVar.b : kmdVar.a;
            jmd jmdVar2 = mmdVar2.b;
            int a2 = jmdVar2.a();
            int i8 = jmdVar2.a;
            if (a2 > 0) {
                th = null;
                if (jmdVar2.a() <= 1024) {
                    boolean z3 = mmdVar2.a;
                    int a3 = jmdVar2.a();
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
                        l(kmdVar, i5, a, i6, a3);
                    } else {
                        l(kmdVar, i6, a3, i5, a);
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
        nmd nmdVar = this.W;
        if (nmdVar == null || !nmdVar.f(motionEvent)) {
            return super.dispatchHoverEvent(motionEvent);
        }
        return true;
    }

    public final imd e(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.U;
        if (i < arrayList.size()) {
            return (imd) arrayList.get(i);
        }
        return null;
    }

    public final int f(imd imdVar, boolean z, boolean z2) {
        int[] iArr;
        if (this.h == 1) {
            return g(imdVar, z, z2);
        }
        fmd fmdVar = z ? this.c : this.d;
        if (z2) {
            if (fmdVar.j == null) {
                fmdVar.j = new int[fmdVar.e() + 1];
            }
            if (!fmdVar.k) {
                fmdVar.b(true);
                fmdVar.k = true;
            }
            iArr = fmdVar.j;
        } else {
            if (fmdVar.l == null) {
                fmdVar.l = new int[fmdVar.e() + 1];
            }
            if (!fmdVar.m) {
                fmdVar.b(false);
                fmdVar.m = true;
            }
            iArr = fmdVar.l;
        }
        kmd kmdVar = imdVar.a;
        jmd jmdVar = (z ? kmdVar.b : kmdVar.a).b;
        return iArr[z2 ? jmdVar.a : jmdVar.b];
    }

    public final int g(imd imdVar, boolean z, boolean z2) {
        mmd mmdVar;
        fmd fmdVar;
        kmd kmdVar = imdVar.a;
        int i = z ? z2 ? ((ViewGroup.MarginLayoutParams) kmdVar).leftMargin : ((ViewGroup.MarginLayoutParams) kmdVar).rightMargin : z2 ? ((ViewGroup.MarginLayoutParams) kmdVar).topMargin : ((ViewGroup.MarginLayoutParams) kmdVar).bottomMargin;
        if (i != Integer.MIN_VALUE) {
            return i;
        }
        if (!this.f) {
            return 0;
        }
        if (z) {
            mmdVar = kmdVar.b;
            fmdVar = this.c;
        } else {
            mmdVar = kmdVar.a;
            fmdVar = this.d;
        }
        jmd jmdVar = mmdVar.b;
        if ((z && this.M) != z2) {
            return 0;
        }
        fmdVar.e();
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
        fmd fmdVar = this.c;
        fmdVar.k();
        fmd fmdVar2 = this.d;
        fmdVar2.k();
        if (fmdVar == null || fmdVar2 == null) {
            return;
        }
        fmdVar.l();
        fmdVar2.l();
    }

    public final void j(imd imdVar, int i, int i2, boolean z) {
        imdVar.d(f(imdVar, true, false) + f(imdVar, true, true) + i, f(imdVar, false, false) + f(imdVar, false, true) + i2, z);
    }

    public final void k(int i, boolean z) {
        int i2;
        int i3;
        TextPaint textPaint;
        CharSequence charSequence;
        zld b;
        omd omdVar = this.T;
        int i4 = 0;
        if (!z || !this.V || this.e != 0) {
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                imd e = e(i5);
                kmd kmdVar = e.a;
                if (z) {
                    float size = View.MeasureSpec.getSize(i);
                    e.e(omdVar.c(e.c, this.b == 2 ? ((int) (size / 2.0f)) - (this.w << 2) : (int) (size / 1.5f)));
                    if (e.b != null) {
                        ((ViewGroup.MarginLayoutParams) kmdVar).height = Math.max(this.x, e.f + this.r + this.s);
                        int b2 = e.b.b();
                        i2 = b2 > 0 ? ((ViewGroup.MarginLayoutParams) kmdVar).height * b2 : e.e + (this.w << 1);
                        ((ViewGroup.MarginLayoutParams) kmdVar).width = i2;
                    } else {
                        ((ViewGroup.MarginLayoutParams) kmdVar).width = 0;
                        ((ViewGroup.MarginLayoutParams) kmdVar).height = 0;
                        i2 = 0;
                    }
                    j(e, i2, ((ViewGroup.MarginLayoutParams) kmdVar).height, true);
                } else {
                    boolean z2 = this.e == 0;
                    mmd mmdVar = z2 ? kmdVar.b : kmdVar.a;
                    mmd mmdVar2 = mmd.e;
                    if (mmdVar.a(z2) == d0) {
                        jmd jmdVar = mmdVar.b;
                        int[] g = (z2 ? this.c : this.d).g();
                        int f = (g[jmdVar.b] - g[jmdVar.a]) - (f(e, z2, false) + f(e, z2, true));
                        if (z2) {
                            hmd hmdVar = e.b;
                            int b3 = hmdVar != null ? hmdVar.b() : 0;
                            if (b3 > 0) {
                                int e2 = de9.e(f, b3, 1);
                                ((ViewGroup.MarginLayoutParams) kmdVar).height = e2;
                                e.m = e2;
                            }
                            j(e, f, ((ViewGroup.MarginLayoutParams) kmdVar).height, false);
                        } else {
                            j(e, ((ViewGroup.MarginLayoutParams) kmdVar).width, f, false);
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
        zld[] zldVarArr = new zld[childCount2];
        int i7 = 0;
        while (i7 < childCount2) {
            imd e3 = e(i7);
            kmd kmdVar2 = e3.a;
            jmd jmdVar2 = kmdVar2.b.b;
            e3.e(omdVar.c(e3.c, max));
            if (e3.b == null) {
                ((ViewGroup.MarginLayoutParams) kmdVar2).width = i4;
                ((ViewGroup.MarginLayoutParams) kmdVar2).height = i4;
                j(e3, i4, i4, true);
            } else {
                ((ViewGroup.MarginLayoutParams) kmdVar2).height = Math.max(this.x, e3.f + this.r + this.s);
                int b4 = e3.b.b();
                if (b4 > 0) {
                    int i8 = jmdVar2.a;
                    int a = jmdVar2.a();
                    int i9 = ((ViewGroup.MarginLayoutParams) kmdVar2).height * b4;
                    b = new zld();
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
                    b = v7h.b(charSequence, textPaint, jmdVar2.a, jmdVar2.a(), i6, max, e3.e);
                }
                zldVarArr[i7] = b;
                arrayList.add(b);
            }
            i7++;
            i4 = 0;
        }
        int[] a3 = v7h.a(this.b, size2, 0, arrayList);
        for (int i10 = 0; i10 < childCount2; i10++) {
            imd e4 = e(i10);
            zld zldVar = zldVarArr[i10];
            if (zldVar != null) {
                kmd kmdVar3 = e4.a;
                if (e4.b.b() > 0) {
                    i3 = zldVar.e;
                    ((ViewGroup.MarginLayoutParams) kmdVar3).width = i3;
                } else {
                    jmd jmdVar3 = kmdVar3.b.b;
                    int i11 = 0;
                    for (int max3 = Math.max(0, jmdVar3.a); max3 < Math.min(this.b, jmdVar3.b); max3++) {
                        i11 += a3[max3];
                    }
                    int max4 = Math.max(1, i11 - i6);
                    if (e4.e > max4) {
                        e4.e(omdVar.c(e4.c, max4));
                        ((ViewGroup.MarginLayoutParams) kmdVar3).height = Math.max(this.x, e4.f + this.r + this.s);
                    }
                    i3 = e4.e + i6;
                    ((ViewGroup.MarginLayoutParams) kmdVar3).width = i3;
                }
                j(e4, i3, ((ViewGroup.MarginLayoutParams) kmdVar3).height, true);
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
        pmd pmdVar = this;
        pmdVar.d();
        fmd fmdVar = pmdVar.d;
        fmd fmdVar2 = pmdVar.c;
        if (fmdVar2 != null && fmdVar != null) {
            fmdVar2.l();
            fmdVar.l();
        }
        pmdVar.b = 0;
        int childCount = pmdVar.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            pmdVar.b = Math.max(pmdVar.b, pmdVar.e(i7).a.b.b.b);
        }
        pmdVar.k(i, true);
        if (pmdVar.e == 0) {
            i3 = fmdVar2.i(i);
            if (pmdVar.y) {
                i3 = Math.max(i3, View.MeasureSpec.getSize(i));
                fmdVar2.v.a = i3;
                fmdVar2.w.a = -i3;
                fmdVar2.q = false;
                fmdVar2.g();
            }
            pmdVar.k(i, false);
            i4 = fmdVar.i(i2);
        } else {
            int i8 = fmdVar.i(i2);
            pmdVar.k(i, false);
            i3 = fmdVar2.i(i);
            i4 = i8;
        }
        int max = Math.max(i4, pmdVar.getSuggestedMinimumHeight());
        pmdVar.setMeasuredDimension(i3, max);
        fmdVar2.v.a = i3;
        fmdVar2.w.a = -i3;
        fmdVar2.q = false;
        fmdVar2.g();
        fmdVar.v.a = max;
        fmdVar.w.a = -max;
        fmdVar.q = false;
        fmdVar.g();
        int[] g = fmdVar2.g();
        int[] g2 = fmdVar.g();
        int[] copyOf = Arrays.copyOf(g2, g2.length);
        ArrayList arrayList = pmdVar.N;
        arrayList.clear();
        int i9 = g[g.length - 1];
        int childCount2 = pmdVar.getChildCount();
        int i10 = 0;
        while (i10 < childCount2) {
            int i11 = i10;
            imd e = pmdVar.e(i11);
            kmd kmdVar = e.a;
            mmd mmdVar = kmdVar.b;
            mmd mmdVar2 = kmdVar.a;
            jmd jmdVar = mmdVar.b;
            jmd jmdVar2 = mmdVar2.b;
            int i12 = childCount2;
            int i13 = g[jmdVar.a];
            int i14 = g2[jmdVar2.a];
            int i15 = g[jmdVar.b];
            int i16 = g2[jmdVar2.b];
            int i17 = i15 - i13;
            int i18 = i16 - i14;
            int i19 = e.k;
            fmd fmdVar3 = fmdVar;
            int i20 = e.l;
            bmd a = mmdVar.a(true);
            bmd a2 = mmdVar2.a(false);
            sh8 f = fmdVar2.f();
            gmd gmdVar = (gmd) ((Object[]) f.d)[((int[]) f.b)[i11]];
            sh8 f2 = fmdVar3.f();
            fmd fmdVar4 = fmdVar2;
            gmd gmdVar2 = (gmd) ((Object[]) f2.d)[((int[]) f2.b)[i11]];
            int b = a.b(e, i17 - gmdVar.d(true));
            int b2 = a2.b(e, i18 - gmdVar2.d(true));
            int f3 = pmdVar.f(e, true, true);
            int f4 = pmdVar.f(e, false, true);
            int f5 = pmdVar.f(e, true, false);
            int i21 = f3 + f5;
            int f6 = f4 + pmdVar.f(e, false, false);
            int a3 = gmdVar.a(pmdVar, e, a, i19 + i21, true);
            pmdVar = this;
            int a4 = gmdVar2.a(pmdVar, e, a2, i20 + f6, false);
            int c = a.c(i19, i17 - i21);
            int c2 = a2.c(i20, i18 - f6);
            int i22 = i13 + b + a3;
            int i23 = !pmdVar.M ? f3 + i22 : ((i9 - c) - f5) - i22;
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
                    jmd jmdVar3 = e.a.a.b;
                    if (jmdVar3.b - jmdVar3.a <= 1) {
                        ArrayList arrayList2 = pmdVar.O;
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
            fmdVar = fmdVar3;
            childCount2 = i12;
            fmdVar2 = fmdVar4;
        }
        int size2 = arrayList.size();
        int i27 = 0;
        while (i27 < size2) {
            imd imdVar = (imd) arrayList.get(i27);
            int i28 = imdVar.l;
            int i29 = imdVar.d;
            int i30 = i28 - imdVar.m;
            ArrayList arrayList3 = pmdVar.U;
            int size3 = arrayList3.size();
            for (int i31 = i29 + 1; i31 < size3; i31++) {
                imd imdVar2 = (imd) arrayList3.get(i31);
                if (imdVar.a.a.b.a != imdVar2.a.a.b.a) {
                    break;
                }
                int i32 = imdVar.m;
                int i33 = imdVar2.m;
                if (i32 < i33) {
                    z = true;
                    break;
                }
                int i34 = imdVar2.l - i33;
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
                    imd imdVar3 = (imd) arrayList3.get(i35);
                    if (imdVar.a.a.b.a != imdVar3.a.a.b.a) {
                        break;
                    }
                    int i36 = imdVar.m;
                    int i37 = imdVar3.m;
                    if (i36 < i37) {
                        z = true;
                        break;
                    }
                    int i38 = imdVar3.l - i37;
                    if (i38 > 0) {
                        i30 = Math.min(i30, i38);
                    }
                    i35--;
                }
            }
            if (!z) {
                imdVar.l = imdVar.m;
                imdVar.g();
                max -= i30;
                int i39 = imdVar.a.a.b.a;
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
                    imd imdVar4 = (imd) arrayList3.get(i42);
                    if (imdVar == imdVar4) {
                        i5 = i42;
                    } else {
                        int i43 = imdVar.a.a.b.a;
                        int i44 = imdVar4.a.a.b.a;
                        if (i43 == i44) {
                            if (imdVar4.m != imdVar4.l) {
                                arrayList.remove(imdVar4);
                                if (imdVar4.d < i29) {
                                    i41--;
                                }
                                i40--;
                            }
                            int i45 = imdVar4.l - i30;
                            imdVar4.l = i45;
                            i5 = i42;
                            imdVar4.d(imdVar4.k, i45, true);
                        } else {
                            i5 = i42;
                            if (i43 < i44) {
                                imdVar4.q -= i30;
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
        int childCount3 = pmdVar.getChildCount();
        for (int i46 = 0; i46 < childCount3; i46++) {
            imd e2 = pmdVar.e(i46);
            pmdVar.T.j(e2.b, e2.c());
            e2.n = e2.p;
            e2.o = e2.k;
        }
        pmdVar.H = i9;
        pmdVar.I = max;
        pmdVar.J = copyOf;
        pmdVar.setMeasuredDimension(i9, max);
    }

    @Override // android.view.View
    public final void requestLayout() {
        fmd fmdVar;
        super.requestLayout();
        fmd fmdVar2 = this.c;
        if (fmdVar2 == null || (fmdVar = this.d) == null) {
            return;
        }
        fmdVar2.l();
        fmdVar.l();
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
        fmd fmdVar = this.c;
        fmdVar.u = z;
        fmdVar.k();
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
            imd e = e(i3);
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
                imd e2 = e(i9);
                hmd hmdVar = e2.b;
                int b = hmdVar != null ? hmdVar.b() : 0;
                if (b > 0) {
                    jmd jmdVar = e2.a.a.b;
                    int max = Math.max(0, jmdVar.a);
                    int min = Math.min(i6, jmdVar.b);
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
                imd e3 = e(i16);
                jmd jmdVar2 = e3.a.a.b;
                int max3 = Math.max(0, Math.min(i6, jmdVar2.a));
                int max4 = Math.max(max3, Math.min(i6, jmdVar2.b));
                int i17 = iArr4[max3];
                int i18 = iArr4[max4];
                e3.q = i17;
                e3.l = Math.max(0, i18 - i17);
                if (e3.c != null) {
                    e3.g();
                }
                this.T.j(e3.b, e3.c());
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
        fmd fmdVar = this.d;
        fmdVar.u = z;
        fmdVar.k();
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
