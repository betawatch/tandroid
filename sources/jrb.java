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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class jrb extends View {
    public static final vqb U = new vqb(0);
    public static final vqb V = new vqb(1);
    public static final vqb W = new vqb(3);
    public static final vqb a0 = new vqb(4);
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
    public final irb Q;
    public final ArrayList R;
    public boolean S;
    public final hrb T;
    public final lub a;
    public int b;
    public final zqb c;
    public final zqb d;
    public int e;
    public boolean f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public jrb(Context context, irb irbVar, lub lubVar) {
        super(context);
        this.c = new zqb(this, true);
        this.d = new zqb(this, false);
        this.e = 0;
        this.f = false;
        this.h = 1;
        this.n = 0;
        this.r = am.M(8.0f);
        this.s = am.M(9.0f);
        this.w = am.M(12.0f);
        this.y = true;
        this.G = new int[0];
        this.K = new ArrayList();
        this.L = new ArrayList();
        this.M = new Path();
        this.N = new Path();
        this.O = new RectF();
        this.P = new float[8];
        this.R = new ArrayList();
        this.a = lubVar;
        setRowCount(TLObject.FLAG_31);
        setColumnCount(TLObject.FLAG_31);
        setOrientation(0);
        setUseDefaultMargins(false);
        setAlignmentMode(1);
        setRowOrderPreserved(true);
        setColumnOrderPreserved(true);
        this.Q = irbVar;
        hrb hrbVar = new hrb(this, this);
        this.T = hrbVar;
        qpc.l(this, hrbVar);
    }

    public static void h(String str) {
        throw new IllegalArgumentException(str.concat(". "));
    }

    public static void l(erb erbVar, int i, int i2, int i3, int i4) {
        drb drbVar = new drb(i, i2 + i);
        grb grbVar = erbVar.a;
        erbVar.a = new grb(grbVar.a, drbVar, grbVar.c, grbVar.d);
        drb drbVar2 = new drb(i3, i4 + i3);
        grb grbVar2 = erbVar.b;
        erbVar.b = new grb(grbVar2.a, drbVar2, grbVar2.c, grbVar2.d);
    }

    public final void b(int i, int i2, int i3, int i4) {
        ArrayList arrayList = this.R;
        crb crbVar = new crb(this, arrayList.size());
        erb erbVar = new erb();
        drb drbVar = new drb(i2, i4 + i2);
        vqb vqbVar = a0;
        erbVar.a = new grb(false, drbVar, vqbVar, 0.0f);
        erbVar.b = new grb(false, new drb(i, i3 + i), vqbVar, 0.0f);
        crbVar.a = erbVar;
        crbVar.j = i2;
        arrayList.add(crbVar);
        i();
    }

    public final void c(TL_iv.pageTableCell pagetablecell, int i, int i2, int i3) {
        if (i3 == 0) {
            i3 = 1;
        }
        ArrayList arrayList = this.R;
        crb crbVar = new crb(this, arrayList.size());
        crbVar.c = pagetablecell;
        erb erbVar = new erb();
        int i4 = pagetablecell.rowspan;
        if (i4 == 0) {
            i4 = 1;
        }
        drb drbVar = new drb(i2, i4 + i2);
        vqb vqbVar = a0;
        erbVar.a = new grb(false, drbVar, vqbVar, 0.0f);
        erbVar.b = new grb(false, new drb(i, i3 + i), vqbVar, 1.0f);
        crbVar.a = erbVar;
        crbVar.j = i2;
        arrayList.add(crbVar);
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
            erb erbVar = e(i7).a;
            grb grbVar = z ? erbVar.a : erbVar.b;
            drb drbVar = grbVar.b;
            boolean z2 = grbVar.a;
            int a = drbVar.a();
            if (a <= 0 || a > 1024) {
                h("Table row or column span out of bounds");
                throw null;
            }
            if (z2) {
                i5 = drbVar.a;
            }
            grb grbVar2 = z ? erbVar.b : erbVar.a;
            drb drbVar2 = grbVar2.b;
            int a2 = drbVar2.a();
            int i8 = drbVar2.a;
            if (a2 > 0) {
                th = null;
                if (drbVar2.a() <= 1024) {
                    boolean z3 = grbVar2.a;
                    int a3 = drbVar2.a();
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
                        l(erbVar, i5, a, i6, a3);
                    } else {
                        l(erbVar, i6, a3, i5, a);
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
        hrb hrbVar = this.T;
        if (hrbVar == null || !hrbVar.f(motionEvent)) {
            return super.dispatchHoverEvent(motionEvent);
        }
        return true;
    }

    public final crb e(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.R;
        if (i < arrayList.size()) {
            return (crb) arrayList.get(i);
        }
        return null;
    }

    public final int f(crb crbVar, boolean z, boolean z2) {
        int[] iArr;
        if (this.h == 1) {
            return g(crbVar, z, z2);
        }
        zqb zqbVar = z ? this.c : this.d;
        if (z2) {
            if (zqbVar.j == null) {
                zqbVar.j = new int[zqbVar.e() + 1];
            }
            if (!zqbVar.k) {
                zqbVar.b(true);
                zqbVar.k = true;
            }
            iArr = zqbVar.j;
        } else {
            if (zqbVar.l == null) {
                zqbVar.l = new int[zqbVar.e() + 1];
            }
            if (!zqbVar.m) {
                zqbVar.b(false);
                zqbVar.m = true;
            }
            iArr = zqbVar.l;
        }
        erb erbVar = crbVar.a;
        drb drbVar = (z ? erbVar.b : erbVar.a).b;
        return iArr[z2 ? drbVar.a : drbVar.b];
    }

    public final int g(crb crbVar, boolean z, boolean z2) {
        grb grbVar;
        zqb zqbVar;
        erb erbVar = crbVar.a;
        int i = z ? z2 ? ((ViewGroup.MarginLayoutParams) erbVar).leftMargin : ((ViewGroup.MarginLayoutParams) erbVar).rightMargin : z2 ? ((ViewGroup.MarginLayoutParams) erbVar).topMargin : ((ViewGroup.MarginLayoutParams) erbVar).bottomMargin;
        if (i != Integer.MIN_VALUE) {
            return i;
        }
        if (!this.f) {
            return 0;
        }
        if (z) {
            grbVar = erbVar.b;
            zqbVar = this.c;
        } else {
            grbVar = erbVar.a;
            zqbVar = this.d;
        }
        drb drbVar = grbVar.b;
        if ((z && this.J) != z2) {
            return 0;
        }
        zqbVar.e();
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
        zqb zqbVar = this.c;
        zqbVar.k();
        zqb zqbVar2 = this.d;
        zqbVar2.k();
        if (zqbVar == null || zqbVar2 == null) {
            return;
        }
        zqbVar.l();
        zqbVar2.l();
    }

    public final void j(crb crbVar, int i, int i2, boolean z) {
        crbVar.d(f(crbVar, true, false) + f(crbVar, true, true) + i, f(crbVar, false, false) + f(crbVar, false, true) + i2, z);
    }

    public final void k(int i, boolean z) {
        int i2;
        int i3;
        TextPaint textPaint;
        CharSequence charSequence;
        tqb b;
        irb irbVar = this.Q;
        int i4 = 0;
        if (!z || !this.S || this.e != 0) {
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                crb e = e(i5);
                erb erbVar = e.a;
                if (z) {
                    float size = View.MeasureSpec.getSize(i);
                    e.e(irbVar.c(e.c, this.b == 2 ? ((int) (size / 2.0f)) - (this.w << 2) : (int) (size / 1.5f)));
                    if (e.b != null) {
                        ((ViewGroup.MarginLayoutParams) erbVar).height = Math.max(this.x, e.f + this.r + this.s);
                        int b2 = e.b.b();
                        i2 = b2 > 0 ? ((ViewGroup.MarginLayoutParams) erbVar).height * b2 : e.e + (this.w << 1);
                        ((ViewGroup.MarginLayoutParams) erbVar).width = i2;
                    } else {
                        ((ViewGroup.MarginLayoutParams) erbVar).width = 0;
                        ((ViewGroup.MarginLayoutParams) erbVar).height = 0;
                        i2 = 0;
                    }
                    j(e, i2, ((ViewGroup.MarginLayoutParams) erbVar).height, true);
                } else {
                    boolean z2 = this.e == 0;
                    grb grbVar = z2 ? erbVar.b : erbVar.a;
                    grb grbVar2 = grb.e;
                    if (grbVar.a(z2) == a0) {
                        drb drbVar = grbVar.b;
                        int[] g = (z2 ? this.c : this.d).g();
                        int f = (g[drbVar.b] - g[drbVar.a]) - (f(e, z2, false) + f(e, z2, true));
                        if (z2) {
                            brb brbVar = e.b;
                            int b3 = brbVar != null ? brbVar.b() : 0;
                            if (b3 > 0) {
                                int max = Math.max(1, Math.round(f / b3));
                                ((ViewGroup.MarginLayoutParams) erbVar).height = max;
                                e.m = max;
                            }
                            j(e, f, ((ViewGroup.MarginLayoutParams) erbVar).height, false);
                        } else {
                            j(e, ((ViewGroup.MarginLayoutParams) erbVar).width, f, false);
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
        tqb[] tqbVarArr = new tqb[childCount2];
        int i7 = 0;
        while (i7 < childCount2) {
            crb e2 = e(i7);
            erb erbVar2 = e2.a;
            drb drbVar2 = erbVar2.b.b;
            e2.e(irbVar.c(e2.c, max2));
            if (e2.b == null) {
                ((ViewGroup.MarginLayoutParams) erbVar2).width = i4;
                ((ViewGroup.MarginLayoutParams) erbVar2).height = i4;
                j(e2, i4, i4, true);
            } else {
                ((ViewGroup.MarginLayoutParams) erbVar2).height = Math.max(this.x, e2.f + this.r + this.s);
                int b4 = e2.b.b();
                if (b4 > 0) {
                    int i8 = drbVar2.a;
                    int a = drbVar2.a();
                    int i9 = ((ViewGroup.MarginLayoutParams) erbVar2).height * b4;
                    b = new tqb();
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
                    b = w8f.b(charSequence, textPaint, drbVar2.a, drbVar2.a(), i6, max2, e2.e);
                }
                tqbVarArr[i7] = b;
                arrayList.add(b);
            }
            i7++;
            i4 = 0;
        }
        int[] a3 = w8f.a(this.b, size2, 0, arrayList);
        for (int i10 = 0; i10 < childCount2; i10++) {
            crb e3 = e(i10);
            tqb tqbVar = tqbVarArr[i10];
            if (tqbVar != null) {
                erb erbVar3 = e3.a;
                if (e3.b.b() > 0) {
                    i3 = tqbVar.e;
                    ((ViewGroup.MarginLayoutParams) erbVar3).width = i3;
                } else {
                    drb drbVar3 = erbVar3.b.b;
                    int i11 = 0;
                    for (int max4 = Math.max(0, drbVar3.a); max4 < Math.min(this.b, drbVar3.b); max4++) {
                        i11 += a3[max4];
                    }
                    int max5 = Math.max(1, i11 - i6);
                    if (e3.e > max5) {
                        e3.e(irbVar.c(e3.c, max5));
                        ((ViewGroup.MarginLayoutParams) erbVar3).height = Math.max(this.x, e3.f + this.r + this.s);
                    }
                    i3 = e3.e + i6;
                    ((ViewGroup.MarginLayoutParams) erbVar3).width = i3;
                }
                j(e3, i3, ((ViewGroup.MarginLayoutParams) erbVar3).height, true);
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
        jrb jrbVar = this;
        jrbVar.d();
        zqb zqbVar = jrbVar.d;
        zqb zqbVar2 = jrbVar.c;
        if (zqbVar2 != null && zqbVar != null) {
            zqbVar2.l();
            zqbVar.l();
        }
        jrbVar.b = 0;
        int childCount = jrbVar.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            jrbVar.b = Math.max(jrbVar.b, jrbVar.e(i7).a.b.b.b);
        }
        jrbVar.k(i, true);
        if (jrbVar.e == 0) {
            i3 = zqbVar2.i(i);
            if (jrbVar.y) {
                i3 = Math.max(i3, View.MeasureSpec.getSize(i));
                zqbVar2.v.a = i3;
                zqbVar2.w.a = -i3;
                zqbVar2.q = false;
                zqbVar2.g();
            }
            jrbVar.k(i, false);
            i4 = zqbVar.i(i2);
        } else {
            int i8 = zqbVar.i(i2);
            jrbVar.k(i, false);
            i3 = zqbVar2.i(i);
            i4 = i8;
        }
        int max = Math.max(i4, jrbVar.getSuggestedMinimumHeight());
        jrbVar.setMeasuredDimension(i3, max);
        zqbVar2.v.a = i3;
        zqbVar2.w.a = -i3;
        zqbVar2.q = false;
        zqbVar2.g();
        zqbVar.v.a = max;
        zqbVar.w.a = -max;
        zqbVar.q = false;
        zqbVar.g();
        int[] g = zqbVar2.g();
        int[] g2 = zqbVar.g();
        int[] copyOf = Arrays.copyOf(g2, g2.length);
        ArrayList arrayList = jrbVar.K;
        arrayList.clear();
        int i9 = g[g.length - 1];
        int childCount2 = jrbVar.getChildCount();
        int i10 = 0;
        while (i10 < childCount2) {
            int i11 = i10;
            crb e = jrbVar.e(i11);
            erb erbVar = e.a;
            grb grbVar = erbVar.b;
            grb grbVar2 = erbVar.a;
            drb drbVar = grbVar.b;
            drb drbVar2 = grbVar2.b;
            int i12 = childCount2;
            int i13 = g[drbVar.a];
            int i14 = g2[drbVar2.a];
            int i15 = g[drbVar.b];
            int i16 = g2[drbVar2.b];
            int i17 = i15 - i13;
            int i18 = i16 - i14;
            int i19 = e.k;
            zqb zqbVar3 = zqbVar;
            int i20 = e.l;
            vqb a = grbVar.a(true);
            vqb a2 = grbVar2.a(false);
            op9 f = zqbVar2.f();
            arb arbVar = (arb) ((Object[]) f.d)[((int[]) f.b)[i11]];
            op9 f2 = zqbVar3.f();
            zqb zqbVar4 = zqbVar2;
            arb arbVar2 = (arb) ((Object[]) f2.d)[((int[]) f2.b)[i11]];
            int b = a.b(e, i17 - arbVar.d(true));
            int b2 = a2.b(e, i18 - arbVar2.d(true));
            int f3 = jrbVar.f(e, true, true);
            int f4 = jrbVar.f(e, false, true);
            int f5 = jrbVar.f(e, true, false);
            int i21 = f3 + f5;
            int f6 = f4 + jrbVar.f(e, false, false);
            int a3 = arbVar.a(jrbVar, e, a, i19 + i21, true);
            jrbVar = this;
            int a4 = arbVar2.a(jrbVar, e, a2, i20 + f6, false);
            int c = a.c(i19, i17 - i21);
            int c2 = a2.c(i20, i18 - f6);
            int i22 = i13 + b + a3;
            int f7 = !jrbVar.J ? f3 + i22 : ah4.f(i9, c, f5, i22);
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
                    drb drbVar3 = e.a.a.b;
                    if (drbVar3.b - drbVar3.a <= 1) {
                        ArrayList arrayList2 = jrbVar.L;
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
            zqbVar = zqbVar3;
            childCount2 = i12;
            zqbVar2 = zqbVar4;
        }
        int size2 = arrayList.size();
        int i26 = 0;
        while (i26 < size2) {
            crb crbVar = (crb) arrayList.get(i26);
            int i27 = crbVar.l;
            int i28 = crbVar.d;
            int i29 = i27 - crbVar.m;
            ArrayList arrayList3 = jrbVar.R;
            int size3 = arrayList3.size();
            for (int i30 = i28 + 1; i30 < size3; i30++) {
                crb crbVar2 = (crb) arrayList3.get(i30);
                if (crbVar.a.a.b.a != crbVar2.a.a.b.a) {
                    break;
                }
                int i31 = crbVar.m;
                int i32 = crbVar2.m;
                if (i31 < i32) {
                    z = true;
                    break;
                }
                int i33 = crbVar2.l - i32;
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
                    crb crbVar3 = (crb) arrayList3.get(i34);
                    if (crbVar.a.a.b.a != crbVar3.a.a.b.a) {
                        break;
                    }
                    int i35 = crbVar.m;
                    int i36 = crbVar3.m;
                    if (i35 < i36) {
                        z = true;
                        break;
                    }
                    int i37 = crbVar3.l - i36;
                    if (i37 > 0) {
                        i29 = Math.min(i29, i37);
                    }
                    i34--;
                }
            }
            if (!z) {
                crbVar.l = crbVar.m;
                crbVar.g();
                max -= i29;
                int i38 = crbVar.a.a.b.a;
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
                    crb crbVar4 = (crb) arrayList3.get(i41);
                    if (crbVar == crbVar4) {
                        i5 = i41;
                    } else {
                        int i42 = crbVar.a.a.b.a;
                        int i43 = crbVar4.a.a.b.a;
                        if (i42 == i43) {
                            if (crbVar4.m != crbVar4.l) {
                                arrayList.remove(crbVar4);
                                if (crbVar4.d < i28) {
                                    i40--;
                                }
                                i39--;
                            }
                            int i44 = crbVar4.l - i29;
                            crbVar4.l = i44;
                            i5 = i41;
                            crbVar4.d(crbVar4.k, i44, true);
                        } else {
                            i5 = i41;
                            if (i42 < i43) {
                                crbVar4.q -= i29;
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
        int childCount3 = jrbVar.getChildCount();
        for (int i45 = 0; i45 < childCount3; i45++) {
            crb e2 = jrbVar.e(i45);
            jrbVar.Q.k(e2.b, e2.c());
            e2.n = e2.p;
            e2.o = e2.k;
        }
        jrbVar.E = i9;
        jrbVar.F = max;
        jrbVar.G = copyOf;
        jrbVar.setMeasuredDimension(i9, max);
    }

    @Override // android.view.View
    public final void requestLayout() {
        zqb zqbVar;
        super.requestLayout();
        zqb zqbVar2 = this.c;
        if (zqbVar2 == null || (zqbVar = this.d) == null) {
            return;
        }
        zqbVar2.l();
        zqbVar.l();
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
        zqb zqbVar = this.c;
        zqbVar.u = z;
        zqbVar.k();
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
            crb e = e(i3);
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
                crb e2 = e(i9);
                brb brbVar = e2.b;
                int b = brbVar != null ? brbVar.b() : 0;
                if (b > 0) {
                    drb drbVar = e2.a.a.b;
                    int max = Math.max(0, drbVar.a);
                    int min = Math.min(i6, drbVar.b);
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
                crb e3 = e(i16);
                drb drbVar2 = e3.a.a.b;
                int max3 = Math.max(0, Math.min(i6, drbVar2.a));
                int max4 = Math.max(max3, Math.min(i6, drbVar2.b));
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
        zqb zqbVar = this.d;
        zqbVar.u = z;
        zqbVar.k();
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
