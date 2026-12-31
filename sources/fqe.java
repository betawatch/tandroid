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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class fqe extends View {
    public static final spe a0 = new spe(0);
    public static final spe b0 = new spe(1);
    public static final spe c0 = new spe(3);
    public static final spe d0 = new spe(4);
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
    public final eqe T;
    public final ArrayList U;
    public boolean V;
    public final iz0 W;
    public final ate a;
    public int b;
    public final wpe c;
    public final wpe d;
    public int e;
    public boolean f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public fqe(Context context, eqe eqeVar, ate ateVar) {
        super(context);
        this.c = new wpe(this, true);
        this.d = new wpe(this, false);
        this.e = 0;
        this.f = false;
        this.h = 1;
        this.n = 0;
        this.r = pm.M(8.0f);
        this.s = pm.M(9.0f);
        this.w = pm.M(12.0f);
        this.y = true;
        this.J = new int[0];
        this.N = new ArrayList();
        this.O = new ArrayList();
        this.P = new Path();
        this.Q = new Path();
        this.R = new RectF();
        this.S = new float[8];
        this.U = new ArrayList();
        this.a = ateVar;
        setRowCount(TLObject.FLAG_31);
        setColumnCount(TLObject.FLAG_31);
        setOrientation(0);
        setUseDefaultMargins(false);
        setAlignmentMode(1);
        setRowOrderPreserved(true);
        setColumnOrderPreserved(true);
        this.T = eqeVar;
        iz0 iz0Var = new iz0(this, this);
        this.W = iz0Var;
        fqf.l(this, iz0Var);
    }

    public static void h(String str) {
        throw new IllegalArgumentException(str.concat(". "));
    }

    public static void l(bqe bqeVar, int i, int i2, int i3, int i4) {
        aqe aqeVar = new aqe(i, i2 + i);
        dqe dqeVar = bqeVar.a;
        bqeVar.a = new dqe(dqeVar.a, aqeVar, dqeVar.c, dqeVar.d);
        aqe aqeVar2 = new aqe(i3, i4 + i3);
        dqe dqeVar2 = bqeVar.b;
        bqeVar.b = new dqe(dqeVar2.a, aqeVar2, dqeVar2.c, dqeVar2.d);
    }

    public final void b(int i, int i2, int i3, int i4) {
        ArrayList arrayList = this.U;
        zpe zpeVar = new zpe(this, arrayList.size());
        bqe bqeVar = new bqe();
        aqe aqeVar = new aqe(i2, i4 + i2);
        spe speVar = d0;
        bqeVar.a = new dqe(false, aqeVar, speVar, 0.0f);
        bqeVar.b = new dqe(false, new aqe(i, i3 + i), speVar, 0.0f);
        zpeVar.a = bqeVar;
        zpeVar.j = i2;
        arrayList.add(zpeVar);
        i();
    }

    public final void c(kmc kmcVar, int i, int i2, int i3) {
        if (i3 == 0) {
            i3 = 1;
        }
        ArrayList arrayList = this.U;
        zpe zpeVar = new zpe(this, arrayList.size());
        zpeVar.c = kmcVar;
        bqe bqeVar = new bqe();
        int i4 = kmcVar.rowspan;
        if (i4 == 0) {
            i4 = 1;
        }
        aqe aqeVar = new aqe(i2, i4 + i2);
        spe speVar = d0;
        bqeVar.a = new dqe(false, aqeVar, speVar, 0.0f);
        bqeVar.b = new dqe(false, new aqe(i, i3 + i), speVar, 1.0f);
        zpeVar.a = bqeVar;
        zpeVar.j = i2;
        arrayList.add(zpeVar);
        if (kmcVar.rowspan > 1) {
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
            bqe bqeVar = e(i7).a;
            dqe dqeVar = z ? bqeVar.a : bqeVar.b;
            aqe aqeVar = dqeVar.b;
            boolean z2 = dqeVar.a;
            int a = aqeVar.a();
            if (a <= 0 || a > 1024) {
                h("Table row or column span out of bounds");
                throw null;
            }
            if (z2) {
                i5 = aqeVar.a;
            }
            dqe dqeVar2 = z ? bqeVar.b : bqeVar.a;
            aqe aqeVar2 = dqeVar2.b;
            int a2 = aqeVar2.a();
            int i8 = aqeVar2.a;
            if (a2 > 0) {
                th = null;
                if (aqeVar2.a() <= 1024) {
                    boolean z3 = dqeVar2.a;
                    int a3 = aqeVar2.a();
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
                        l(bqeVar, i5, a, i6, a3);
                    } else {
                        l(bqeVar, i6, a3, i5, a);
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
        iz0 iz0Var = this.W;
        if (iz0Var == null || !iz0Var.f(motionEvent)) {
            return super.dispatchHoverEvent(motionEvent);
        }
        return true;
    }

    public final zpe e(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.U;
        if (i < arrayList.size()) {
            return (zpe) arrayList.get(i);
        }
        return null;
    }

    public final int f(zpe zpeVar, boolean z, boolean z2) {
        int[] iArr;
        if (this.h == 1) {
            return g(zpeVar, z, z2);
        }
        wpe wpeVar = z ? this.c : this.d;
        if (z2) {
            if (wpeVar.j == null) {
                wpeVar.j = new int[wpeVar.e() + 1];
            }
            if (!wpeVar.k) {
                wpeVar.b(true);
                wpeVar.k = true;
            }
            iArr = wpeVar.j;
        } else {
            if (wpeVar.l == null) {
                wpeVar.l = new int[wpeVar.e() + 1];
            }
            if (!wpeVar.m) {
                wpeVar.b(false);
                wpeVar.m = true;
            }
            iArr = wpeVar.l;
        }
        bqe bqeVar = zpeVar.a;
        aqe aqeVar = (z ? bqeVar.b : bqeVar.a).b;
        return iArr[z2 ? aqeVar.a : aqeVar.b];
    }

    public final int g(zpe zpeVar, boolean z, boolean z2) {
        dqe dqeVar;
        wpe wpeVar;
        bqe bqeVar = zpeVar.a;
        int i = z ? z2 ? ((ViewGroup.MarginLayoutParams) bqeVar).leftMargin : ((ViewGroup.MarginLayoutParams) bqeVar).rightMargin : z2 ? ((ViewGroup.MarginLayoutParams) bqeVar).topMargin : ((ViewGroup.MarginLayoutParams) bqeVar).bottomMargin;
        if (i != Integer.MIN_VALUE) {
            return i;
        }
        if (!this.f) {
            return 0;
        }
        if (z) {
            dqeVar = bqeVar.b;
            wpeVar = this.c;
        } else {
            dqeVar = bqeVar.a;
            wpeVar = this.d;
        }
        aqe aqeVar = dqeVar.b;
        if ((z && this.M) != z2) {
            return 0;
        }
        wpeVar.e();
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
        wpe wpeVar = this.c;
        wpeVar.k();
        wpe wpeVar2 = this.d;
        wpeVar2.k();
        if (wpeVar == null || wpeVar2 == null) {
            return;
        }
        wpeVar.l();
        wpeVar2.l();
    }

    public final void j(zpe zpeVar, int i, int i2, boolean z) {
        zpeVar.d(f(zpeVar, true, false) + f(zpeVar, true, true) + i, f(zpeVar, false, false) + f(zpeVar, false, true) + i2, z);
    }

    public final void k(int i, boolean z) {
        int i2;
        int i3;
        TextPaint textPaint;
        CharSequence charSequence;
        qpe b;
        eqe eqeVar = this.T;
        int i4 = 0;
        if (!z || !this.V || this.e != 0) {
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                zpe e = e(i5);
                bqe bqeVar = e.a;
                if (z) {
                    float size = View.MeasureSpec.getSize(i);
                    e.e(eqeVar.j(e.c, this.b == 2 ? ((int) (size / 2.0f)) - (this.w << 2) : (int) (size / 1.5f)));
                    if (e.b != null) {
                        ((ViewGroup.MarginLayoutParams) bqeVar).height = Math.max(this.x, e.f + this.r + this.s);
                        int b2 = e.b.b();
                        i2 = b2 > 0 ? ((ViewGroup.MarginLayoutParams) bqeVar).height * b2 : e.e + (this.w << 1);
                        ((ViewGroup.MarginLayoutParams) bqeVar).width = i2;
                    } else {
                        ((ViewGroup.MarginLayoutParams) bqeVar).width = 0;
                        ((ViewGroup.MarginLayoutParams) bqeVar).height = 0;
                        i2 = 0;
                    }
                    j(e, i2, ((ViewGroup.MarginLayoutParams) bqeVar).height, true);
                } else {
                    boolean z2 = this.e == 0;
                    dqe dqeVar = z2 ? bqeVar.b : bqeVar.a;
                    dqe dqeVar2 = dqe.e;
                    if (dqeVar.a(z2) == d0) {
                        aqe aqeVar = dqeVar.b;
                        int[] g = (z2 ? this.c : this.d).g();
                        int f = (g[aqeVar.b] - g[aqeVar.a]) - (f(e, z2, false) + f(e, z2, true));
                        if (z2) {
                            ype ypeVar = e.b;
                            int b3 = ypeVar != null ? ypeVar.b() : 0;
                            if (b3 > 0) {
                                int h = loa.h(f, b3, 1);
                                ((ViewGroup.MarginLayoutParams) bqeVar).height = h;
                                e.m = h;
                            }
                            j(e, f, ((ViewGroup.MarginLayoutParams) bqeVar).height, false);
                        } else {
                            j(e, ((ViewGroup.MarginLayoutParams) bqeVar).width, f, false);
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
        qpe[] qpeVarArr = new qpe[childCount2];
        int i7 = 0;
        while (i7 < childCount2) {
            zpe e2 = e(i7);
            bqe bqeVar2 = e2.a;
            aqe aqeVar2 = bqeVar2.b.b;
            e2.e(eqeVar.j(e2.c, max));
            if (e2.b == null) {
                ((ViewGroup.MarginLayoutParams) bqeVar2).width = i4;
                ((ViewGroup.MarginLayoutParams) bqeVar2).height = i4;
                j(e2, i4, i4, true);
            } else {
                ((ViewGroup.MarginLayoutParams) bqeVar2).height = Math.max(this.x, e2.f + this.r + this.s);
                int b4 = e2.b.b();
                if (b4 > 0) {
                    int i8 = aqeVar2.a;
                    int a = aqeVar2.a();
                    int i9 = ((ViewGroup.MarginLayoutParams) bqeVar2).height * b4;
                    b = new qpe();
                    b.a = i8;
                    b.b = Math.max(1, a);
                    b.g = true;
                    int max2 = Math.max(0, i9);
                    b.e = max2;
                    b.d = max2;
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
                    b = fci.b(charSequence, textPaint, aqeVar2.a, aqeVar2.a(), i6, max, e2.e);
                }
                qpeVarArr[i7] = b;
                arrayList.add(b);
            }
            i7++;
            i4 = 0;
        }
        int[] a3 = fci.a(this.b, size2, 0, arrayList);
        for (int i10 = 0; i10 < childCount2; i10++) {
            zpe e3 = e(i10);
            qpe qpeVar = qpeVarArr[i10];
            if (qpeVar != null) {
                bqe bqeVar3 = e3.a;
                if (e3.b.b() > 0) {
                    i3 = qpeVar.e;
                    ((ViewGroup.MarginLayoutParams) bqeVar3).width = i3;
                } else {
                    aqe aqeVar3 = bqeVar3.b.b;
                    int i11 = 0;
                    for (int max3 = Math.max(0, aqeVar3.a); max3 < Math.min(this.b, aqeVar3.b); max3++) {
                        i11 += a3[max3];
                    }
                    int max4 = Math.max(1, i11 - i6);
                    if (e3.e > max4) {
                        e3.e(eqeVar.j(e3.c, max4));
                        ((ViewGroup.MarginLayoutParams) bqeVar3).height = Math.max(this.x, e3.f + this.r + this.s);
                    }
                    i3 = e3.e + i6;
                    ((ViewGroup.MarginLayoutParams) bqeVar3).width = i3;
                }
                j(e3, i3, ((ViewGroup.MarginLayoutParams) bqeVar3).height, true);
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
        fqe fqeVar = this;
        fqeVar.d();
        wpe wpeVar = fqeVar.d;
        wpe wpeVar2 = fqeVar.c;
        if (wpeVar2 != null && wpeVar != null) {
            wpeVar2.l();
            wpeVar.l();
        }
        fqeVar.b = 0;
        int childCount = fqeVar.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            fqeVar.b = Math.max(fqeVar.b, fqeVar.e(i7).a.b.b.b);
        }
        fqeVar.k(i, true);
        if (fqeVar.e == 0) {
            i3 = wpeVar2.i(i);
            if (fqeVar.y) {
                i3 = Math.max(i3, View.MeasureSpec.getSize(i));
                wpeVar2.v.a = i3;
                wpeVar2.w.a = -i3;
                wpeVar2.q = false;
                wpeVar2.g();
            }
            fqeVar.k(i, false);
            i4 = wpeVar.i(i2);
        } else {
            int i8 = wpeVar.i(i2);
            fqeVar.k(i, false);
            i3 = wpeVar2.i(i);
            i4 = i8;
        }
        int max = Math.max(i4, fqeVar.getSuggestedMinimumHeight());
        fqeVar.setMeasuredDimension(i3, max);
        wpeVar2.v.a = i3;
        wpeVar2.w.a = -i3;
        wpeVar2.q = false;
        wpeVar2.g();
        wpeVar.v.a = max;
        wpeVar.w.a = -max;
        wpeVar.q = false;
        wpeVar.g();
        int[] g = wpeVar2.g();
        int[] g2 = wpeVar.g();
        int[] copyOf = Arrays.copyOf(g2, g2.length);
        ArrayList arrayList = fqeVar.N;
        arrayList.clear();
        int i9 = g[g.length - 1];
        int childCount2 = fqeVar.getChildCount();
        int i10 = 0;
        while (i10 < childCount2) {
            int i11 = i10;
            zpe e = fqeVar.e(i11);
            bqe bqeVar = e.a;
            dqe dqeVar = bqeVar.b;
            dqe dqeVar2 = bqeVar.a;
            aqe aqeVar = dqeVar.b;
            aqe aqeVar2 = dqeVar2.b;
            int i12 = childCount2;
            int i13 = g[aqeVar.a];
            int i14 = g2[aqeVar2.a];
            int i15 = g[aqeVar.b];
            int i16 = g2[aqeVar2.b];
            int i17 = i15 - i13;
            int i18 = i16 - i14;
            int i19 = e.k;
            wpe wpeVar3 = wpeVar;
            int i20 = e.l;
            spe a = dqeVar.a(true);
            spe a2 = dqeVar2.a(false);
            c27 f = wpeVar2.f();
            xpe xpeVar = (xpe) ((Object[]) f.d)[((int[]) f.b)[i11]];
            c27 f2 = wpeVar3.f();
            wpe wpeVar4 = wpeVar2;
            xpe xpeVar2 = (xpe) ((Object[]) f2.d)[((int[]) f2.b)[i11]];
            int b = a.b(e, i17 - xpeVar.d(true));
            int b2 = a2.b(e, i18 - xpeVar2.d(true));
            int f3 = fqeVar.f(e, true, true);
            int f4 = fqeVar.f(e, false, true);
            int f5 = fqeVar.f(e, true, false);
            int i21 = f3 + f5;
            int f6 = f4 + fqeVar.f(e, false, false);
            int a3 = xpeVar.a(fqeVar, e, a, i19 + i21, true);
            fqeVar = this;
            int a4 = xpeVar2.a(fqeVar, e, a2, i20 + f6, false);
            int c = a.c(i19, i17 - i21);
            int c2 = a2.c(i20, i18 - f6);
            int i22 = i13 + b + a3;
            int i23 = !fqeVar.M ? f3 + i22 : ((i9 - c) - f5) - i22;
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
                    aqe aqeVar3 = e.a.a.b;
                    if (aqeVar3.b - aqeVar3.a <= 1) {
                        ArrayList arrayList2 = fqeVar.O;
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
            wpeVar = wpeVar3;
            childCount2 = i12;
            wpeVar2 = wpeVar4;
        }
        int size2 = arrayList.size();
        int i27 = 0;
        while (i27 < size2) {
            zpe zpeVar = (zpe) arrayList.get(i27);
            int i28 = zpeVar.l;
            int i29 = zpeVar.d;
            int i30 = i28 - zpeVar.m;
            ArrayList arrayList3 = fqeVar.U;
            int size3 = arrayList3.size();
            for (int i31 = i29 + 1; i31 < size3; i31++) {
                zpe zpeVar2 = (zpe) arrayList3.get(i31);
                if (zpeVar.a.a.b.a != zpeVar2.a.a.b.a) {
                    break;
                }
                int i32 = zpeVar.m;
                int i33 = zpeVar2.m;
                if (i32 < i33) {
                    z = true;
                    break;
                }
                int i34 = zpeVar2.l - i33;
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
                    zpe zpeVar3 = (zpe) arrayList3.get(i35);
                    if (zpeVar.a.a.b.a != zpeVar3.a.a.b.a) {
                        break;
                    }
                    int i36 = zpeVar.m;
                    int i37 = zpeVar3.m;
                    if (i36 < i37) {
                        z = true;
                        break;
                    }
                    int i38 = zpeVar3.l - i37;
                    if (i38 > 0) {
                        i30 = Math.min(i30, i38);
                    }
                    i35--;
                }
            }
            if (!z) {
                zpeVar.l = zpeVar.m;
                zpeVar.g();
                max -= i30;
                int i39 = zpeVar.a.a.b.a;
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
                    zpe zpeVar4 = (zpe) arrayList3.get(i42);
                    if (zpeVar == zpeVar4) {
                        i5 = i42;
                    } else {
                        int i43 = zpeVar.a.a.b.a;
                        int i44 = zpeVar4.a.a.b.a;
                        if (i43 == i44) {
                            if (zpeVar4.m != zpeVar4.l) {
                                arrayList.remove(zpeVar4);
                                if (zpeVar4.d < i29) {
                                    i41--;
                                }
                                i40--;
                            }
                            int i45 = zpeVar4.l - i30;
                            zpeVar4.l = i45;
                            i5 = i42;
                            zpeVar4.d(zpeVar4.k, i45, true);
                        } else {
                            i5 = i42;
                            if (i43 < i44) {
                                zpeVar4.q -= i30;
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
        int childCount3 = fqeVar.getChildCount();
        for (int i46 = 0; i46 < childCount3; i46++) {
            zpe e2 = fqeVar.e(i46);
            fqeVar.T.h(e2.b, e2.c());
            e2.n = e2.p;
            e2.o = e2.k;
        }
        fqeVar.H = i9;
        fqeVar.I = max;
        fqeVar.J = copyOf;
        fqeVar.setMeasuredDimension(i9, max);
    }

    @Override // android.view.View
    public final void requestLayout() {
        wpe wpeVar;
        super.requestLayout();
        wpe wpeVar2 = this.c;
        if (wpeVar2 == null || (wpeVar = this.d) == null) {
            return;
        }
        wpeVar2.l();
        wpeVar.l();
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
        wpe wpeVar = this.c;
        wpeVar.u = z;
        wpeVar.k();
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
            zpe e = e(i3);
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
                zpe e2 = e(i9);
                ype ypeVar = e2.b;
                int b = ypeVar != null ? ypeVar.b() : 0;
                if (b > 0) {
                    aqe aqeVar = e2.a.a.b;
                    int max = Math.max(0, aqeVar.a);
                    int min = Math.min(i6, aqeVar.b);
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
                zpe e3 = e(i16);
                aqe aqeVar2 = e3.a.a.b;
                int max3 = Math.max(0, Math.min(i6, aqeVar2.a));
                int max4 = Math.max(max3, Math.min(i6, aqeVar2.b));
                int i17 = iArr4[max3];
                int i18 = iArr4[max4];
                e3.q = i17;
                e3.l = Math.max(0, i18 - i17);
                if (e3.c != null) {
                    e3.g();
                }
                this.T.h(e3.b, e3.c());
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
        wpe wpeVar = this.d;
        wpeVar.u = z;
        wpeVar.k();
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
