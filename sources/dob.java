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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class dob extends View {
    public static final pnb U = new pnb(0);
    public static final pnb V = new pnb(1);
    public static final pnb W = new pnb(3);
    public static final pnb a0 = new pnb(4);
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
    public final cob Q;
    public final ArrayList R;
    public boolean S;
    public final bob T;
    public final grb a;
    public int b;
    public final tnb c;
    public final tnb d;
    public int e;
    public boolean f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public dob(Context context, cob cobVar, grb grbVar) {
        super(context);
        this.c = new tnb(this, true);
        this.d = new tnb(this, false);
        this.e = 0;
        this.f = false;
        this.h = 1;
        this.n = 0;
        this.r = gl.M(8.0f);
        this.s = gl.M(9.0f);
        this.w = gl.M(12.0f);
        this.y = true;
        this.G = new int[0];
        this.K = new ArrayList();
        this.L = new ArrayList();
        this.M = new Path();
        this.N = new Path();
        this.O = new RectF();
        this.P = new float[8];
        this.R = new ArrayList();
        this.a = grbVar;
        setRowCount(TLObject.FLAG_31);
        setColumnCount(TLObject.FLAG_31);
        setOrientation(0);
        setUseDefaultMargins(false);
        setAlignmentMode(1);
        setRowOrderPreserved(true);
        setColumnOrderPreserved(true);
        this.Q = cobVar;
        bob bobVar = new bob(this, this);
        this.T = bobVar;
        pmc.l(this, bobVar);
    }

    public static void h(String str) {
        throw new IllegalArgumentException(str.concat(". "));
    }

    public static void l(ynb ynbVar, int i, int i2, int i3, int i4) {
        xnb xnbVar = new xnb(i, i2 + i);
        aob aobVar = ynbVar.a;
        ynbVar.a = new aob(aobVar.a, xnbVar, aobVar.c, aobVar.d);
        xnb xnbVar2 = new xnb(i3, i4 + i3);
        aob aobVar2 = ynbVar.b;
        ynbVar.b = new aob(aobVar2.a, xnbVar2, aobVar2.c, aobVar2.d);
    }

    public final void b(int i, int i2, int i3, int i4) {
        ArrayList arrayList = this.R;
        wnb wnbVar = new wnb(this, arrayList.size());
        ynb ynbVar = new ynb();
        xnb xnbVar = new xnb(i2, i4 + i2);
        pnb pnbVar = a0;
        ynbVar.a = new aob(false, xnbVar, pnbVar, 0.0f);
        ynbVar.b = new aob(false, new xnb(i, i3 + i), pnbVar, 0.0f);
        wnbVar.a = ynbVar;
        wnbVar.j = i2;
        arrayList.add(wnbVar);
        i();
    }

    public final void c(TL_iv.pageTableCell pagetablecell, int i, int i2, int i3) {
        if (i3 == 0) {
            i3 = 1;
        }
        ArrayList arrayList = this.R;
        wnb wnbVar = new wnb(this, arrayList.size());
        wnbVar.c = pagetablecell;
        ynb ynbVar = new ynb();
        int i4 = pagetablecell.rowspan;
        if (i4 == 0) {
            i4 = 1;
        }
        xnb xnbVar = new xnb(i2, i4 + i2);
        pnb pnbVar = a0;
        ynbVar.a = new aob(false, xnbVar, pnbVar, 0.0f);
        ynbVar.b = new aob(false, new xnb(i, i3 + i), pnbVar, 1.0f);
        wnbVar.a = ynbVar;
        wnbVar.j = i2;
        arrayList.add(wnbVar);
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
            ynb ynbVar = e(i7).a;
            aob aobVar = z ? ynbVar.a : ynbVar.b;
            xnb xnbVar = aobVar.b;
            boolean z2 = aobVar.a;
            int a = xnbVar.a();
            if (a <= 0 || a > 1024) {
                h("Table row or column span out of bounds");
                throw null;
            }
            if (z2) {
                i5 = xnbVar.a;
            }
            aob aobVar2 = z ? ynbVar.b : ynbVar.a;
            xnb xnbVar2 = aobVar2.b;
            int a2 = xnbVar2.a();
            int i8 = xnbVar2.a;
            if (a2 > 0) {
                th = null;
                if (xnbVar2.a() <= 1024) {
                    boolean z3 = aobVar2.a;
                    int a3 = xnbVar2.a();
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
                        l(ynbVar, i5, a, i6, a3);
                    } else {
                        l(ynbVar, i6, a3, i5, a);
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
        bob bobVar = this.T;
        if (bobVar == null || !bobVar.f(motionEvent)) {
            return super.dispatchHoverEvent(motionEvent);
        }
        return true;
    }

    public final wnb e(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.R;
        if (i < arrayList.size()) {
            return (wnb) arrayList.get(i);
        }
        return null;
    }

    public final int f(wnb wnbVar, boolean z, boolean z2) {
        int[] iArr;
        if (this.h == 1) {
            return g(wnbVar, z, z2);
        }
        tnb tnbVar = z ? this.c : this.d;
        if (z2) {
            if (tnbVar.j == null) {
                tnbVar.j = new int[tnbVar.e() + 1];
            }
            if (!tnbVar.k) {
                tnbVar.b(true);
                tnbVar.k = true;
            }
            iArr = tnbVar.j;
        } else {
            if (tnbVar.l == null) {
                tnbVar.l = new int[tnbVar.e() + 1];
            }
            if (!tnbVar.m) {
                tnbVar.b(false);
                tnbVar.m = true;
            }
            iArr = tnbVar.l;
        }
        ynb ynbVar = wnbVar.a;
        xnb xnbVar = (z ? ynbVar.b : ynbVar.a).b;
        return iArr[z2 ? xnbVar.a : xnbVar.b];
    }

    public final int g(wnb wnbVar, boolean z, boolean z2) {
        aob aobVar;
        tnb tnbVar;
        ynb ynbVar = wnbVar.a;
        int i = z ? z2 ? ((ViewGroup.MarginLayoutParams) ynbVar).leftMargin : ((ViewGroup.MarginLayoutParams) ynbVar).rightMargin : z2 ? ((ViewGroup.MarginLayoutParams) ynbVar).topMargin : ((ViewGroup.MarginLayoutParams) ynbVar).bottomMargin;
        if (i != Integer.MIN_VALUE) {
            return i;
        }
        if (!this.f) {
            return 0;
        }
        if (z) {
            aobVar = ynbVar.b;
            tnbVar = this.c;
        } else {
            aobVar = ynbVar.a;
            tnbVar = this.d;
        }
        xnb xnbVar = aobVar.b;
        if ((z && this.J) != z2) {
            return 0;
        }
        tnbVar.e();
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
        tnb tnbVar = this.c;
        tnbVar.k();
        tnb tnbVar2 = this.d;
        tnbVar2.k();
        if (tnbVar == null || tnbVar2 == null) {
            return;
        }
        tnbVar.l();
        tnbVar2.l();
    }

    public final void j(wnb wnbVar, int i, int i2, boolean z) {
        wnbVar.d(f(wnbVar, true, false) + f(wnbVar, true, true) + i, f(wnbVar, false, false) + f(wnbVar, false, true) + i2, z);
    }

    public final void k(int i, boolean z) {
        int i2;
        int i3;
        TextPaint textPaint;
        CharSequence charSequence;
        nnb b;
        cob cobVar = this.Q;
        int i4 = 0;
        if (!z || !this.S || this.e != 0) {
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                wnb e = e(i5);
                ynb ynbVar = e.a;
                if (z) {
                    float size = View.MeasureSpec.getSize(i);
                    e.e(cobVar.c(e.c, this.b == 2 ? ((int) (size / 2.0f)) - (this.w << 2) : (int) (size / 1.5f)));
                    if (e.b != null) {
                        ((ViewGroup.MarginLayoutParams) ynbVar).height = Math.max(this.x, e.f + this.r + this.s);
                        int b2 = e.b.b();
                        i2 = b2 > 0 ? ((ViewGroup.MarginLayoutParams) ynbVar).height * b2 : e.e + (this.w << 1);
                        ((ViewGroup.MarginLayoutParams) ynbVar).width = i2;
                    } else {
                        ((ViewGroup.MarginLayoutParams) ynbVar).width = 0;
                        ((ViewGroup.MarginLayoutParams) ynbVar).height = 0;
                        i2 = 0;
                    }
                    j(e, i2, ((ViewGroup.MarginLayoutParams) ynbVar).height, true);
                } else {
                    boolean z2 = this.e == 0;
                    aob aobVar = z2 ? ynbVar.b : ynbVar.a;
                    aob aobVar2 = aob.e;
                    if (aobVar.a(z2) == a0) {
                        xnb xnbVar = aobVar.b;
                        int[] g = (z2 ? this.c : this.d).g();
                        int f = (g[xnbVar.b] - g[xnbVar.a]) - (f(e, z2, false) + f(e, z2, true));
                        if (z2) {
                            vnb vnbVar = e.b;
                            int b3 = vnbVar != null ? vnbVar.b() : 0;
                            if (b3 > 0) {
                                int max = Math.max(1, Math.round(f / b3));
                                ((ViewGroup.MarginLayoutParams) ynbVar).height = max;
                                e.m = max;
                            }
                            j(e, f, ((ViewGroup.MarginLayoutParams) ynbVar).height, false);
                        } else {
                            j(e, ((ViewGroup.MarginLayoutParams) ynbVar).width, f, false);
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
        nnb[] nnbVarArr = new nnb[childCount2];
        int i7 = 0;
        while (i7 < childCount2) {
            wnb e2 = e(i7);
            ynb ynbVar2 = e2.a;
            xnb xnbVar2 = ynbVar2.b.b;
            e2.e(cobVar.c(e2.c, max2));
            if (e2.b == null) {
                ((ViewGroup.MarginLayoutParams) ynbVar2).width = i4;
                ((ViewGroup.MarginLayoutParams) ynbVar2).height = i4;
                j(e2, i4, i4, true);
            } else {
                ((ViewGroup.MarginLayoutParams) ynbVar2).height = Math.max(this.x, e2.f + this.r + this.s);
                int b4 = e2.b.b();
                if (b4 > 0) {
                    int i8 = xnbVar2.a;
                    int a = xnbVar2.a();
                    int i9 = ((ViewGroup.MarginLayoutParams) ynbVar2).height * b4;
                    b = new nnb();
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
                    b = o5f.b(charSequence, textPaint, xnbVar2.a, xnbVar2.a(), i6, max2, e2.e);
                }
                nnbVarArr[i7] = b;
                arrayList.add(b);
            }
            i7++;
            i4 = 0;
        }
        int[] a3 = o5f.a(this.b, size2, 0, arrayList);
        for (int i10 = 0; i10 < childCount2; i10++) {
            wnb e3 = e(i10);
            nnb nnbVar = nnbVarArr[i10];
            if (nnbVar != null) {
                ynb ynbVar3 = e3.a;
                if (e3.b.b() > 0) {
                    i3 = nnbVar.e;
                    ((ViewGroup.MarginLayoutParams) ynbVar3).width = i3;
                } else {
                    xnb xnbVar3 = ynbVar3.b.b;
                    int i11 = 0;
                    for (int max4 = Math.max(0, xnbVar3.a); max4 < Math.min(this.b, xnbVar3.b); max4++) {
                        i11 += a3[max4];
                    }
                    int max5 = Math.max(1, i11 - i6);
                    if (e3.e > max5) {
                        e3.e(cobVar.c(e3.c, max5));
                        ((ViewGroup.MarginLayoutParams) ynbVar3).height = Math.max(this.x, e3.f + this.r + this.s);
                    }
                    i3 = e3.e + i6;
                    ((ViewGroup.MarginLayoutParams) ynbVar3).width = i3;
                }
                j(e3, i3, ((ViewGroup.MarginLayoutParams) ynbVar3).height, true);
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
        dob dobVar = this;
        dobVar.d();
        tnb tnbVar = dobVar.d;
        tnb tnbVar2 = dobVar.c;
        if (tnbVar2 != null && tnbVar != null) {
            tnbVar2.l();
            tnbVar.l();
        }
        dobVar.b = 0;
        int childCount = dobVar.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            dobVar.b = Math.max(dobVar.b, dobVar.e(i7).a.b.b.b);
        }
        dobVar.k(i, true);
        if (dobVar.e == 0) {
            i3 = tnbVar2.i(i);
            if (dobVar.y) {
                i3 = Math.max(i3, View.MeasureSpec.getSize(i));
                tnbVar2.v.a = i3;
                tnbVar2.w.a = -i3;
                tnbVar2.q = false;
                tnbVar2.g();
            }
            dobVar.k(i, false);
            i4 = tnbVar.i(i2);
        } else {
            int i8 = tnbVar.i(i2);
            dobVar.k(i, false);
            i3 = tnbVar2.i(i);
            i4 = i8;
        }
        int max = Math.max(i4, dobVar.getSuggestedMinimumHeight());
        dobVar.setMeasuredDimension(i3, max);
        tnbVar2.v.a = i3;
        tnbVar2.w.a = -i3;
        tnbVar2.q = false;
        tnbVar2.g();
        tnbVar.v.a = max;
        tnbVar.w.a = -max;
        tnbVar.q = false;
        tnbVar.g();
        int[] g = tnbVar2.g();
        int[] g2 = tnbVar.g();
        int[] copyOf = Arrays.copyOf(g2, g2.length);
        ArrayList arrayList = dobVar.K;
        arrayList.clear();
        int i9 = g[g.length - 1];
        int childCount2 = dobVar.getChildCount();
        int i10 = 0;
        while (i10 < childCount2) {
            int i11 = i10;
            wnb e = dobVar.e(i11);
            ynb ynbVar = e.a;
            aob aobVar = ynbVar.b;
            aob aobVar2 = ynbVar.a;
            xnb xnbVar = aobVar.b;
            xnb xnbVar2 = aobVar2.b;
            int i12 = childCount2;
            int i13 = g[xnbVar.a];
            int i14 = g2[xnbVar2.a];
            int i15 = g[xnbVar.b];
            int i16 = g2[xnbVar2.b];
            int i17 = i15 - i13;
            int i18 = i16 - i14;
            int i19 = e.k;
            tnb tnbVar3 = tnbVar;
            int i20 = e.l;
            pnb a = aobVar.a(true);
            pnb a2 = aobVar2.a(false);
            is9 f = tnbVar2.f();
            unb unbVar = (unb) ((Object[]) f.d)[((int[]) f.b)[i11]];
            is9 f2 = tnbVar3.f();
            tnb tnbVar4 = tnbVar2;
            unb unbVar2 = (unb) ((Object[]) f2.d)[((int[]) f2.b)[i11]];
            int b = a.b(e, i17 - unbVar.d(true));
            int b2 = a2.b(e, i18 - unbVar2.d(true));
            int f3 = dobVar.f(e, true, true);
            int f4 = dobVar.f(e, false, true);
            int f5 = dobVar.f(e, true, false);
            int i21 = f3 + f5;
            int f6 = f4 + dobVar.f(e, false, false);
            int a3 = unbVar.a(dobVar, e, a, i19 + i21, true);
            dobVar = this;
            int a4 = unbVar2.a(dobVar, e, a2, i20 + f6, false);
            int c = a.c(i19, i17 - i21);
            int c2 = a2.c(i20, i18 - f6);
            int i22 = i13 + b + a3;
            int f7 = !dobVar.J ? f3 + i22 : nf4.f(i9, c, f5, i22);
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
                    xnb xnbVar3 = e.a.a.b;
                    if (xnbVar3.b - xnbVar3.a <= 1) {
                        ArrayList arrayList2 = dobVar.L;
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
            tnbVar = tnbVar3;
            childCount2 = i12;
            tnbVar2 = tnbVar4;
        }
        int size2 = arrayList.size();
        int i26 = 0;
        while (i26 < size2) {
            wnb wnbVar = (wnb) arrayList.get(i26);
            int i27 = wnbVar.l;
            int i28 = wnbVar.d;
            int i29 = i27 - wnbVar.m;
            ArrayList arrayList3 = dobVar.R;
            int size3 = arrayList3.size();
            for (int i30 = i28 + 1; i30 < size3; i30++) {
                wnb wnbVar2 = (wnb) arrayList3.get(i30);
                if (wnbVar.a.a.b.a != wnbVar2.a.a.b.a) {
                    break;
                }
                int i31 = wnbVar.m;
                int i32 = wnbVar2.m;
                if (i31 < i32) {
                    z = true;
                    break;
                }
                int i33 = wnbVar2.l - i32;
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
                    wnb wnbVar3 = (wnb) arrayList3.get(i34);
                    if (wnbVar.a.a.b.a != wnbVar3.a.a.b.a) {
                        break;
                    }
                    int i35 = wnbVar.m;
                    int i36 = wnbVar3.m;
                    if (i35 < i36) {
                        z = true;
                        break;
                    }
                    int i37 = wnbVar3.l - i36;
                    if (i37 > 0) {
                        i29 = Math.min(i29, i37);
                    }
                    i34--;
                }
            }
            if (!z) {
                wnbVar.l = wnbVar.m;
                wnbVar.g();
                max -= i29;
                int i38 = wnbVar.a.a.b.a;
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
                    wnb wnbVar4 = (wnb) arrayList3.get(i41);
                    if (wnbVar == wnbVar4) {
                        i5 = i41;
                    } else {
                        int i42 = wnbVar.a.a.b.a;
                        int i43 = wnbVar4.a.a.b.a;
                        if (i42 == i43) {
                            if (wnbVar4.m != wnbVar4.l) {
                                arrayList.remove(wnbVar4);
                                if (wnbVar4.d < i28) {
                                    i40--;
                                }
                                i39--;
                            }
                            int i44 = wnbVar4.l - i29;
                            wnbVar4.l = i44;
                            i5 = i41;
                            wnbVar4.d(wnbVar4.k, i44, true);
                        } else {
                            i5 = i41;
                            if (i42 < i43) {
                                wnbVar4.q -= i29;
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
        int childCount3 = dobVar.getChildCount();
        for (int i45 = 0; i45 < childCount3; i45++) {
            wnb e2 = dobVar.e(i45);
            dobVar.Q.j(e2.b, e2.c());
            e2.n = e2.p;
            e2.o = e2.k;
        }
        dobVar.E = i9;
        dobVar.F = max;
        dobVar.G = copyOf;
        dobVar.setMeasuredDimension(i9, max);
    }

    @Override // android.view.View
    public final void requestLayout() {
        tnb tnbVar;
        super.requestLayout();
        tnb tnbVar2 = this.c;
        if (tnbVar2 == null || (tnbVar = this.d) == null) {
            return;
        }
        tnbVar2.l();
        tnbVar.l();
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
        tnb tnbVar = this.c;
        tnbVar.u = z;
        tnbVar.k();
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
            wnb e = e(i3);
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
                wnb e2 = e(i9);
                vnb vnbVar = e2.b;
                int b = vnbVar != null ? vnbVar.b() : 0;
                if (b > 0) {
                    xnb xnbVar = e2.a.a.b;
                    int max = Math.max(0, xnbVar.a);
                    int min = Math.min(i6, xnbVar.b);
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
                wnb e3 = e(i16);
                xnb xnbVar2 = e3.a.a.b;
                int max3 = Math.max(0, Math.min(i6, xnbVar2.a));
                int max4 = Math.max(max3, Math.min(i6, xnbVar2.b));
                int i17 = iArr4[max3];
                int i18 = iArr4[max4];
                e3.q = i17;
                e3.l = Math.max(0, i18 - i17);
                if (e3.c != null) {
                    e3.g();
                }
                this.Q.j(e3.b, e3.c());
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
        tnb tnbVar = this.d;
        tnbVar.u = z;
        tnbVar.k();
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
