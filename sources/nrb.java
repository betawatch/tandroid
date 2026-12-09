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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class nrb extends View {
    public static final zqb U = new zqb(0);
    public static final zqb V = new zqb(1);
    public static final zqb W = new zqb(3);
    public static final zqb a0 = new zqb(4);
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
    public final mrb Q;
    public final ArrayList R;
    public boolean S;
    public final lrb T;
    public final pub a;
    public int b;
    public final drb c;
    public final drb d;
    public int e;
    public boolean f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public nrb(Context context, mrb mrbVar, pub pubVar) {
        super(context);
        this.c = new drb(this, true);
        this.d = new drb(this, false);
        this.e = 0;
        this.f = false;
        this.h = 1;
        this.n = 0;
        this.r = bm.M(8.0f);
        this.s = bm.M(9.0f);
        this.w = bm.M(12.0f);
        this.y = true;
        this.G = new int[0];
        this.K = new ArrayList();
        this.L = new ArrayList();
        this.M = new Path();
        this.N = new Path();
        this.O = new RectF();
        this.P = new float[8];
        this.R = new ArrayList();
        this.a = pubVar;
        setRowCount(TLObject.FLAG_31);
        setColumnCount(TLObject.FLAG_31);
        setOrientation(0);
        setUseDefaultMargins(false);
        setAlignmentMode(1);
        setRowOrderPreserved(true);
        setColumnOrderPreserved(true);
        this.Q = mrbVar;
        lrb lrbVar = new lrb(this, this);
        this.T = lrbVar;
        aqc.l(this, lrbVar);
    }

    public static void h(String str) {
        throw new IllegalArgumentException(str.concat(". "));
    }

    public static void l(irb irbVar, int i, int i2, int i3, int i4) {
        hrb hrbVar = new hrb(i, i2 + i);
        krb krbVar = irbVar.a;
        irbVar.a = new krb(krbVar.a, hrbVar, krbVar.c, krbVar.d);
        hrb hrbVar2 = new hrb(i3, i4 + i3);
        krb krbVar2 = irbVar.b;
        irbVar.b = new krb(krbVar2.a, hrbVar2, krbVar2.c, krbVar2.d);
    }

    public final void b(int i, int i2, int i3, int i4) {
        ArrayList arrayList = this.R;
        grb grbVar = new grb(this, arrayList.size());
        irb irbVar = new irb();
        hrb hrbVar = new hrb(i2, i4 + i2);
        zqb zqbVar = a0;
        irbVar.a = new krb(false, hrbVar, zqbVar, 0.0f);
        irbVar.b = new krb(false, new hrb(i, i3 + i), zqbVar, 0.0f);
        grbVar.a = irbVar;
        grbVar.j = i2;
        arrayList.add(grbVar);
        i();
    }

    public final void c(TL_iv.pageTableCell pagetablecell, int i, int i2, int i3) {
        if (i3 == 0) {
            i3 = 1;
        }
        ArrayList arrayList = this.R;
        grb grbVar = new grb(this, arrayList.size());
        grbVar.c = pagetablecell;
        irb irbVar = new irb();
        int i4 = pagetablecell.rowspan;
        if (i4 == 0) {
            i4 = 1;
        }
        hrb hrbVar = new hrb(i2, i4 + i2);
        zqb zqbVar = a0;
        irbVar.a = new krb(false, hrbVar, zqbVar, 0.0f);
        irbVar.b = new krb(false, new hrb(i, i3 + i), zqbVar, 1.0f);
        grbVar.a = irbVar;
        grbVar.j = i2;
        arrayList.add(grbVar);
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
            irb irbVar = e(i7).a;
            krb krbVar = z ? irbVar.a : irbVar.b;
            hrb hrbVar = krbVar.b;
            boolean z2 = krbVar.a;
            int a = hrbVar.a();
            if (a <= 0 || a > 1024) {
                h("Table row or column span out of bounds");
                throw null;
            }
            if (z2) {
                i5 = hrbVar.a;
            }
            krb krbVar2 = z ? irbVar.b : irbVar.a;
            hrb hrbVar2 = krbVar2.b;
            int a2 = hrbVar2.a();
            int i8 = hrbVar2.a;
            if (a2 > 0) {
                th = null;
                if (hrbVar2.a() <= 1024) {
                    boolean z3 = krbVar2.a;
                    int a3 = hrbVar2.a();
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
                        l(irbVar, i5, a, i6, a3);
                    } else {
                        l(irbVar, i6, a3, i5, a);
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
        lrb lrbVar = this.T;
        if (lrbVar == null || !lrbVar.f(motionEvent)) {
            return super.dispatchHoverEvent(motionEvent);
        }
        return true;
    }

    public final grb e(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.R;
        if (i < arrayList.size()) {
            return (grb) arrayList.get(i);
        }
        return null;
    }

    public final int f(grb grbVar, boolean z, boolean z2) {
        int[] iArr;
        if (this.h == 1) {
            return g(grbVar, z, z2);
        }
        drb drbVar = z ? this.c : this.d;
        if (z2) {
            if (drbVar.j == null) {
                drbVar.j = new int[drbVar.e() + 1];
            }
            if (!drbVar.k) {
                drbVar.b(true);
                drbVar.k = true;
            }
            iArr = drbVar.j;
        } else {
            if (drbVar.l == null) {
                drbVar.l = new int[drbVar.e() + 1];
            }
            if (!drbVar.m) {
                drbVar.b(false);
                drbVar.m = true;
            }
            iArr = drbVar.l;
        }
        irb irbVar = grbVar.a;
        hrb hrbVar = (z ? irbVar.b : irbVar.a).b;
        return iArr[z2 ? hrbVar.a : hrbVar.b];
    }

    public final int g(grb grbVar, boolean z, boolean z2) {
        krb krbVar;
        drb drbVar;
        irb irbVar = grbVar.a;
        int i = z ? z2 ? ((ViewGroup.MarginLayoutParams) irbVar).leftMargin : ((ViewGroup.MarginLayoutParams) irbVar).rightMargin : z2 ? ((ViewGroup.MarginLayoutParams) irbVar).topMargin : ((ViewGroup.MarginLayoutParams) irbVar).bottomMargin;
        if (i != Integer.MIN_VALUE) {
            return i;
        }
        if (!this.f) {
            return 0;
        }
        if (z) {
            krbVar = irbVar.b;
            drbVar = this.c;
        } else {
            krbVar = irbVar.a;
            drbVar = this.d;
        }
        hrb hrbVar = krbVar.b;
        if ((z && this.J) != z2) {
            return 0;
        }
        drbVar.e();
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
        drb drbVar = this.c;
        drbVar.k();
        drb drbVar2 = this.d;
        drbVar2.k();
        if (drbVar == null || drbVar2 == null) {
            return;
        }
        drbVar.l();
        drbVar2.l();
    }

    public final void j(grb grbVar, int i, int i2, boolean z) {
        grbVar.d(f(grbVar, true, false) + f(grbVar, true, true) + i, f(grbVar, false, false) + f(grbVar, false, true) + i2, z);
    }

    public final void k(int i, boolean z) {
        int i2;
        int i3;
        TextPaint textPaint;
        CharSequence charSequence;
        xqb b;
        mrb mrbVar = this.Q;
        int i4 = 0;
        if (!z || !this.S || this.e != 0) {
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                grb e = e(i5);
                irb irbVar = e.a;
                if (z) {
                    float size = View.MeasureSpec.getSize(i);
                    e.e(mrbVar.c(e.c, this.b == 2 ? ((int) (size / 2.0f)) - (this.w << 2) : (int) (size / 1.5f)));
                    if (e.b != null) {
                        ((ViewGroup.MarginLayoutParams) irbVar).height = Math.max(this.x, e.f + this.r + this.s);
                        int b2 = e.b.b();
                        i2 = b2 > 0 ? ((ViewGroup.MarginLayoutParams) irbVar).height * b2 : e.e + (this.w << 1);
                        ((ViewGroup.MarginLayoutParams) irbVar).width = i2;
                    } else {
                        ((ViewGroup.MarginLayoutParams) irbVar).width = 0;
                        ((ViewGroup.MarginLayoutParams) irbVar).height = 0;
                        i2 = 0;
                    }
                    j(e, i2, ((ViewGroup.MarginLayoutParams) irbVar).height, true);
                } else {
                    boolean z2 = this.e == 0;
                    krb krbVar = z2 ? irbVar.b : irbVar.a;
                    krb krbVar2 = krb.e;
                    if (krbVar.a(z2) == a0) {
                        hrb hrbVar = krbVar.b;
                        int[] g = (z2 ? this.c : this.d).g();
                        int f = (g[hrbVar.b] - g[hrbVar.a]) - (f(e, z2, false) + f(e, z2, true));
                        if (z2) {
                            frb frbVar = e.b;
                            int b3 = frbVar != null ? frbVar.b() : 0;
                            if (b3 > 0) {
                                int max = Math.max(1, Math.round(f / b3));
                                ((ViewGroup.MarginLayoutParams) irbVar).height = max;
                                e.m = max;
                            }
                            j(e, f, ((ViewGroup.MarginLayoutParams) irbVar).height, false);
                        } else {
                            j(e, ((ViewGroup.MarginLayoutParams) irbVar).width, f, false);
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
        xqb[] xqbVarArr = new xqb[childCount2];
        int i7 = 0;
        while (i7 < childCount2) {
            grb e2 = e(i7);
            irb irbVar2 = e2.a;
            hrb hrbVar2 = irbVar2.b.b;
            e2.e(mrbVar.c(e2.c, max2));
            if (e2.b == null) {
                ((ViewGroup.MarginLayoutParams) irbVar2).width = i4;
                ((ViewGroup.MarginLayoutParams) irbVar2).height = i4;
                j(e2, i4, i4, true);
            } else {
                ((ViewGroup.MarginLayoutParams) irbVar2).height = Math.max(this.x, e2.f + this.r + this.s);
                int b4 = e2.b.b();
                if (b4 > 0) {
                    int i8 = hrbVar2.a;
                    int a = hrbVar2.a();
                    int i9 = ((ViewGroup.MarginLayoutParams) irbVar2).height * b4;
                    b = new xqb();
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
                    b = f9f.b(charSequence, textPaint, hrbVar2.a, hrbVar2.a(), i6, max2, e2.e);
                }
                xqbVarArr[i7] = b;
                arrayList.add(b);
            }
            i7++;
            i4 = 0;
        }
        int[] a3 = f9f.a(this.b, size2, 0, arrayList);
        for (int i10 = 0; i10 < childCount2; i10++) {
            grb e3 = e(i10);
            xqb xqbVar = xqbVarArr[i10];
            if (xqbVar != null) {
                irb irbVar3 = e3.a;
                if (e3.b.b() > 0) {
                    i3 = xqbVar.e;
                    ((ViewGroup.MarginLayoutParams) irbVar3).width = i3;
                } else {
                    hrb hrbVar3 = irbVar3.b.b;
                    int i11 = 0;
                    for (int max4 = Math.max(0, hrbVar3.a); max4 < Math.min(this.b, hrbVar3.b); max4++) {
                        i11 += a3[max4];
                    }
                    int max5 = Math.max(1, i11 - i6);
                    if (e3.e > max5) {
                        e3.e(mrbVar.c(e3.c, max5));
                        ((ViewGroup.MarginLayoutParams) irbVar3).height = Math.max(this.x, e3.f + this.r + this.s);
                    }
                    i3 = e3.e + i6;
                    ((ViewGroup.MarginLayoutParams) irbVar3).width = i3;
                }
                j(e3, i3, ((ViewGroup.MarginLayoutParams) irbVar3).height, true);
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
        nrb nrbVar = this;
        nrbVar.d();
        drb drbVar = nrbVar.d;
        drb drbVar2 = nrbVar.c;
        if (drbVar2 != null && drbVar != null) {
            drbVar2.l();
            drbVar.l();
        }
        nrbVar.b = 0;
        int childCount = nrbVar.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            nrbVar.b = Math.max(nrbVar.b, nrbVar.e(i7).a.b.b.b);
        }
        nrbVar.k(i, true);
        if (nrbVar.e == 0) {
            i3 = drbVar2.i(i);
            if (nrbVar.y) {
                i3 = Math.max(i3, View.MeasureSpec.getSize(i));
                drbVar2.v.a = i3;
                drbVar2.w.a = -i3;
                drbVar2.q = false;
                drbVar2.g();
            }
            nrbVar.k(i, false);
            i4 = drbVar.i(i2);
        } else {
            int i8 = drbVar.i(i2);
            nrbVar.k(i, false);
            i3 = drbVar2.i(i);
            i4 = i8;
        }
        int max = Math.max(i4, nrbVar.getSuggestedMinimumHeight());
        nrbVar.setMeasuredDimension(i3, max);
        drbVar2.v.a = i3;
        drbVar2.w.a = -i3;
        drbVar2.q = false;
        drbVar2.g();
        drbVar.v.a = max;
        drbVar.w.a = -max;
        drbVar.q = false;
        drbVar.g();
        int[] g = drbVar2.g();
        int[] g2 = drbVar.g();
        int[] copyOf = Arrays.copyOf(g2, g2.length);
        ArrayList arrayList = nrbVar.K;
        arrayList.clear();
        int i9 = g[g.length - 1];
        int childCount2 = nrbVar.getChildCount();
        int i10 = 0;
        while (i10 < childCount2) {
            int i11 = i10;
            grb e = nrbVar.e(i11);
            irb irbVar = e.a;
            krb krbVar = irbVar.b;
            krb krbVar2 = irbVar.a;
            hrb hrbVar = krbVar.b;
            hrb hrbVar2 = krbVar2.b;
            int i12 = childCount2;
            int i13 = g[hrbVar.a];
            int i14 = g2[hrbVar2.a];
            int i15 = g[hrbVar.b];
            int i16 = g2[hrbVar2.b];
            int i17 = i15 - i13;
            int i18 = i16 - i14;
            int i19 = e.k;
            drb drbVar3 = drbVar;
            int i20 = e.l;
            zqb a = krbVar.a(true);
            zqb a2 = krbVar2.a(false);
            kv9 f = drbVar2.f();
            erb erbVar = (erb) ((Object[]) f.d)[((int[]) f.b)[i11]];
            kv9 f2 = drbVar3.f();
            drb drbVar4 = drbVar2;
            erb erbVar2 = (erb) ((Object[]) f2.d)[((int[]) f2.b)[i11]];
            int b = a.b(e, i17 - erbVar.d(true));
            int b2 = a2.b(e, i18 - erbVar2.d(true));
            int f3 = nrbVar.f(e, true, true);
            int f4 = nrbVar.f(e, false, true);
            int f5 = nrbVar.f(e, true, false);
            int i21 = f3 + f5;
            int f6 = f4 + nrbVar.f(e, false, false);
            int a3 = erbVar.a(nrbVar, e, a, i19 + i21, true);
            nrbVar = this;
            int a4 = erbVar2.a(nrbVar, e, a2, i20 + f6, false);
            int c = a.c(i19, i17 - i21);
            int c2 = a2.c(i20, i18 - f6);
            int i22 = i13 + b + a3;
            int f7 = !nrbVar.J ? f3 + i22 : bh4.f(i9, c, f5, i22);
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
                    hrb hrbVar3 = e.a.a.b;
                    if (hrbVar3.b - hrbVar3.a <= 1) {
                        ArrayList arrayList2 = nrbVar.L;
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
            drbVar = drbVar3;
            childCount2 = i12;
            drbVar2 = drbVar4;
        }
        int size2 = arrayList.size();
        int i26 = 0;
        while (i26 < size2) {
            grb grbVar = (grb) arrayList.get(i26);
            int i27 = grbVar.l;
            int i28 = grbVar.d;
            int i29 = i27 - grbVar.m;
            ArrayList arrayList3 = nrbVar.R;
            int size3 = arrayList3.size();
            for (int i30 = i28 + 1; i30 < size3; i30++) {
                grb grbVar2 = (grb) arrayList3.get(i30);
                if (grbVar.a.a.b.a != grbVar2.a.a.b.a) {
                    break;
                }
                int i31 = grbVar.m;
                int i32 = grbVar2.m;
                if (i31 < i32) {
                    z = true;
                    break;
                }
                int i33 = grbVar2.l - i32;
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
                    grb grbVar3 = (grb) arrayList3.get(i34);
                    if (grbVar.a.a.b.a != grbVar3.a.a.b.a) {
                        break;
                    }
                    int i35 = grbVar.m;
                    int i36 = grbVar3.m;
                    if (i35 < i36) {
                        z = true;
                        break;
                    }
                    int i37 = grbVar3.l - i36;
                    if (i37 > 0) {
                        i29 = Math.min(i29, i37);
                    }
                    i34--;
                }
            }
            if (!z) {
                grbVar.l = grbVar.m;
                grbVar.g();
                max -= i29;
                int i38 = grbVar.a.a.b.a;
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
                    grb grbVar4 = (grb) arrayList3.get(i41);
                    if (grbVar == grbVar4) {
                        i5 = i41;
                    } else {
                        int i42 = grbVar.a.a.b.a;
                        int i43 = grbVar4.a.a.b.a;
                        if (i42 == i43) {
                            if (grbVar4.m != grbVar4.l) {
                                arrayList.remove(grbVar4);
                                if (grbVar4.d < i28) {
                                    i40--;
                                }
                                i39--;
                            }
                            int i44 = grbVar4.l - i29;
                            grbVar4.l = i44;
                            i5 = i41;
                            grbVar4.d(grbVar4.k, i44, true);
                        } else {
                            i5 = i41;
                            if (i42 < i43) {
                                grbVar4.q -= i29;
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
        int childCount3 = nrbVar.getChildCount();
        for (int i45 = 0; i45 < childCount3; i45++) {
            grb e2 = nrbVar.e(i45);
            nrbVar.Q.k(e2.b, e2.c());
            e2.n = e2.p;
            e2.o = e2.k;
        }
        nrbVar.E = i9;
        nrbVar.F = max;
        nrbVar.G = copyOf;
        nrbVar.setMeasuredDimension(i9, max);
    }

    @Override // android.view.View
    public final void requestLayout() {
        drb drbVar;
        super.requestLayout();
        drb drbVar2 = this.c;
        if (drbVar2 == null || (drbVar = this.d) == null) {
            return;
        }
        drbVar2.l();
        drbVar.l();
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
        drb drbVar = this.c;
        drbVar.u = z;
        drbVar.k();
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
            grb e = e(i3);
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
                grb e2 = e(i9);
                frb frbVar = e2.b;
                int b = frbVar != null ? frbVar.b() : 0;
                if (b > 0) {
                    hrb hrbVar = e2.a.a.b;
                    int max = Math.max(0, hrbVar.a);
                    int min = Math.min(i6, hrbVar.b);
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
                grb e3 = e(i16);
                hrb hrbVar2 = e3.a.a.b;
                int max3 = Math.max(0, Math.min(i6, hrbVar2.a));
                int max4 = Math.max(max3, Math.min(i6, hrbVar2.b));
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
        drb drbVar = this.d;
        drbVar.u = z;
        drbVar.k();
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
