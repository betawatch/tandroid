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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class jqb extends View {
    public static final vpb U = new vpb(0);
    public static final vpb V = new vpb(1);
    public static final vpb W = new vpb(3);
    public static final vpb a0 = new vpb(4);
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
    public final iqb Q;
    public final ArrayList R;
    public boolean S;
    public final hqb T;
    public final mtb a;
    public int b;
    public final zpb c;
    public final zpb d;
    public int e;
    public boolean f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public jqb(Context context, iqb iqbVar, mtb mtbVar) {
        super(context);
        this.c = new zpb(this, true);
        this.d = new zpb(this, false);
        this.e = 0;
        this.f = false;
        this.h = 1;
        this.n = 0;
        this.r = pl.M(8.0f);
        this.s = pl.M(9.0f);
        this.w = pl.M(12.0f);
        this.y = true;
        this.G = new int[0];
        this.K = new ArrayList();
        this.L = new ArrayList();
        this.M = new Path();
        this.N = new Path();
        this.O = new RectF();
        this.P = new float[8];
        this.R = new ArrayList();
        this.a = mtbVar;
        setRowCount(TLObject.FLAG_31);
        setColumnCount(TLObject.FLAG_31);
        setOrientation(0);
        setUseDefaultMargins(false);
        setAlignmentMode(1);
        setRowOrderPreserved(true);
        setColumnOrderPreserved(true);
        this.Q = iqbVar;
        hqb hqbVar = new hqb(this, this);
        this.T = hqbVar;
        zoc.l(this, hqbVar);
    }

    public static void h(String str) {
        throw new IllegalArgumentException(str.concat(". "));
    }

    public static void l(eqb eqbVar, int i, int i2, int i3, int i4) {
        dqb dqbVar = new dqb(i, i2 + i);
        gqb gqbVar = eqbVar.a;
        eqbVar.a = new gqb(gqbVar.a, dqbVar, gqbVar.c, gqbVar.d);
        dqb dqbVar2 = new dqb(i3, i4 + i3);
        gqb gqbVar2 = eqbVar.b;
        eqbVar.b = new gqb(gqbVar2.a, dqbVar2, gqbVar2.c, gqbVar2.d);
    }

    public final void b(int i, int i2, int i3, int i4) {
        ArrayList arrayList = this.R;
        cqb cqbVar = new cqb(this, arrayList.size());
        eqb eqbVar = new eqb();
        dqb dqbVar = new dqb(i2, i4 + i2);
        vpb vpbVar = a0;
        eqbVar.a = new gqb(false, dqbVar, vpbVar, 0.0f);
        eqbVar.b = new gqb(false, new dqb(i, i3 + i), vpbVar, 0.0f);
        cqbVar.a = eqbVar;
        cqbVar.j = i2;
        arrayList.add(cqbVar);
        i();
    }

    public final void c(TL_iv.pageTableCell pagetablecell, int i, int i2, int i3) {
        if (i3 == 0) {
            i3 = 1;
        }
        ArrayList arrayList = this.R;
        cqb cqbVar = new cqb(this, arrayList.size());
        cqbVar.c = pagetablecell;
        eqb eqbVar = new eqb();
        int i4 = pagetablecell.rowspan;
        if (i4 == 0) {
            i4 = 1;
        }
        dqb dqbVar = new dqb(i2, i4 + i2);
        vpb vpbVar = a0;
        eqbVar.a = new gqb(false, dqbVar, vpbVar, 0.0f);
        eqbVar.b = new gqb(false, new dqb(i, i3 + i), vpbVar, 1.0f);
        cqbVar.a = eqbVar;
        cqbVar.j = i2;
        arrayList.add(cqbVar);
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
            eqb eqbVar = e(i7).a;
            gqb gqbVar = z ? eqbVar.a : eqbVar.b;
            dqb dqbVar = gqbVar.b;
            boolean z2 = gqbVar.a;
            int a = dqbVar.a();
            if (a <= 0 || a > 1024) {
                h("Table row or column span out of bounds");
                throw null;
            }
            if (z2) {
                i5 = dqbVar.a;
            }
            gqb gqbVar2 = z ? eqbVar.b : eqbVar.a;
            dqb dqbVar2 = gqbVar2.b;
            int a2 = dqbVar2.a();
            int i8 = dqbVar2.a;
            if (a2 > 0) {
                th = null;
                if (dqbVar2.a() <= 1024) {
                    boolean z3 = gqbVar2.a;
                    int a3 = dqbVar2.a();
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
                        l(eqbVar, i5, a, i6, a3);
                    } else {
                        l(eqbVar, i6, a3, i5, a);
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
        hqb hqbVar = this.T;
        if (hqbVar == null || !hqbVar.f(motionEvent)) {
            return super.dispatchHoverEvent(motionEvent);
        }
        return true;
    }

    public final cqb e(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.R;
        if (i < arrayList.size()) {
            return (cqb) arrayList.get(i);
        }
        return null;
    }

    public final int f(cqb cqbVar, boolean z, boolean z2) {
        int[] iArr;
        if (this.h == 1) {
            return g(cqbVar, z, z2);
        }
        zpb zpbVar = z ? this.c : this.d;
        if (z2) {
            if (zpbVar.j == null) {
                zpbVar.j = new int[zpbVar.e() + 1];
            }
            if (!zpbVar.k) {
                zpbVar.b(true);
                zpbVar.k = true;
            }
            iArr = zpbVar.j;
        } else {
            if (zpbVar.l == null) {
                zpbVar.l = new int[zpbVar.e() + 1];
            }
            if (!zpbVar.m) {
                zpbVar.b(false);
                zpbVar.m = true;
            }
            iArr = zpbVar.l;
        }
        eqb eqbVar = cqbVar.a;
        dqb dqbVar = (z ? eqbVar.b : eqbVar.a).b;
        return iArr[z2 ? dqbVar.a : dqbVar.b];
    }

    public final int g(cqb cqbVar, boolean z, boolean z2) {
        gqb gqbVar;
        zpb zpbVar;
        eqb eqbVar = cqbVar.a;
        int i = z ? z2 ? ((ViewGroup.MarginLayoutParams) eqbVar).leftMargin : ((ViewGroup.MarginLayoutParams) eqbVar).rightMargin : z2 ? ((ViewGroup.MarginLayoutParams) eqbVar).topMargin : ((ViewGroup.MarginLayoutParams) eqbVar).bottomMargin;
        if (i != Integer.MIN_VALUE) {
            return i;
        }
        if (!this.f) {
            return 0;
        }
        if (z) {
            gqbVar = eqbVar.b;
            zpbVar = this.c;
        } else {
            gqbVar = eqbVar.a;
            zpbVar = this.d;
        }
        dqb dqbVar = gqbVar.b;
        if ((z && this.J) != z2) {
            return 0;
        }
        zpbVar.e();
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
        zpb zpbVar = this.c;
        zpbVar.k();
        zpb zpbVar2 = this.d;
        zpbVar2.k();
        if (zpbVar == null || zpbVar2 == null) {
            return;
        }
        zpbVar.l();
        zpbVar2.l();
    }

    public final void j(cqb cqbVar, int i, int i2, boolean z) {
        cqbVar.d(f(cqbVar, true, false) + f(cqbVar, true, true) + i, f(cqbVar, false, false) + f(cqbVar, false, true) + i2, z);
    }

    public final void k(int i, boolean z) {
        int i2;
        int i3;
        TextPaint textPaint;
        CharSequence charSequence;
        tpb b;
        iqb iqbVar = this.Q;
        int i4 = 0;
        if (!z || !this.S || this.e != 0) {
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                cqb e = e(i5);
                eqb eqbVar = e.a;
                if (z) {
                    float size = View.MeasureSpec.getSize(i);
                    e.e(iqbVar.c(e.c, this.b == 2 ? ((int) (size / 2.0f)) - (this.w << 2) : (int) (size / 1.5f)));
                    if (e.b != null) {
                        ((ViewGroup.MarginLayoutParams) eqbVar).height = Math.max(this.x, e.f + this.r + this.s);
                        int b2 = e.b.b();
                        i2 = b2 > 0 ? ((ViewGroup.MarginLayoutParams) eqbVar).height * b2 : e.e + (this.w << 1);
                        ((ViewGroup.MarginLayoutParams) eqbVar).width = i2;
                    } else {
                        ((ViewGroup.MarginLayoutParams) eqbVar).width = 0;
                        ((ViewGroup.MarginLayoutParams) eqbVar).height = 0;
                        i2 = 0;
                    }
                    j(e, i2, ((ViewGroup.MarginLayoutParams) eqbVar).height, true);
                } else {
                    boolean z2 = this.e == 0;
                    gqb gqbVar = z2 ? eqbVar.b : eqbVar.a;
                    gqb gqbVar2 = gqb.e;
                    if (gqbVar.a(z2) == a0) {
                        dqb dqbVar = gqbVar.b;
                        int[] g = (z2 ? this.c : this.d).g();
                        int f = (g[dqbVar.b] - g[dqbVar.a]) - (f(e, z2, false) + f(e, z2, true));
                        if (z2) {
                            bqb bqbVar = e.b;
                            int b3 = bqbVar != null ? bqbVar.b() : 0;
                            if (b3 > 0) {
                                int max = Math.max(1, Math.round(f / b3));
                                ((ViewGroup.MarginLayoutParams) eqbVar).height = max;
                                e.m = max;
                            }
                            j(e, f, ((ViewGroup.MarginLayoutParams) eqbVar).height, false);
                        } else {
                            j(e, ((ViewGroup.MarginLayoutParams) eqbVar).width, f, false);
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
        tpb[] tpbVarArr = new tpb[childCount2];
        int i7 = 0;
        while (i7 < childCount2) {
            cqb e2 = e(i7);
            eqb eqbVar2 = e2.a;
            dqb dqbVar2 = eqbVar2.b.b;
            e2.e(iqbVar.c(e2.c, max2));
            if (e2.b == null) {
                ((ViewGroup.MarginLayoutParams) eqbVar2).width = i4;
                ((ViewGroup.MarginLayoutParams) eqbVar2).height = i4;
                j(e2, i4, i4, true);
            } else {
                ((ViewGroup.MarginLayoutParams) eqbVar2).height = Math.max(this.x, e2.f + this.r + this.s);
                int b4 = e2.b.b();
                if (b4 > 0) {
                    int i8 = dqbVar2.a;
                    int a = dqbVar2.a();
                    int i9 = ((ViewGroup.MarginLayoutParams) eqbVar2).height * b4;
                    b = new tpb();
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
                    b = f8f.b(charSequence, textPaint, dqbVar2.a, dqbVar2.a(), i6, max2, e2.e);
                }
                tpbVarArr[i7] = b;
                arrayList.add(b);
            }
            i7++;
            i4 = 0;
        }
        int[] a3 = f8f.a(this.b, size2, 0, arrayList);
        for (int i10 = 0; i10 < childCount2; i10++) {
            cqb e3 = e(i10);
            tpb tpbVar = tpbVarArr[i10];
            if (tpbVar != null) {
                eqb eqbVar3 = e3.a;
                if (e3.b.b() > 0) {
                    i3 = tpbVar.e;
                    ((ViewGroup.MarginLayoutParams) eqbVar3).width = i3;
                } else {
                    dqb dqbVar3 = eqbVar3.b.b;
                    int i11 = 0;
                    for (int max4 = Math.max(0, dqbVar3.a); max4 < Math.min(this.b, dqbVar3.b); max4++) {
                        i11 += a3[max4];
                    }
                    int max5 = Math.max(1, i11 - i6);
                    if (e3.e > max5) {
                        e3.e(iqbVar.c(e3.c, max5));
                        ((ViewGroup.MarginLayoutParams) eqbVar3).height = Math.max(this.x, e3.f + this.r + this.s);
                    }
                    i3 = e3.e + i6;
                    ((ViewGroup.MarginLayoutParams) eqbVar3).width = i3;
                }
                j(e3, i3, ((ViewGroup.MarginLayoutParams) eqbVar3).height, true);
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
        jqb jqbVar = this;
        jqbVar.d();
        zpb zpbVar = jqbVar.d;
        zpb zpbVar2 = jqbVar.c;
        if (zpbVar2 != null && zpbVar != null) {
            zpbVar2.l();
            zpbVar.l();
        }
        jqbVar.b = 0;
        int childCount = jqbVar.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            jqbVar.b = Math.max(jqbVar.b, jqbVar.e(i7).a.b.b.b);
        }
        jqbVar.k(i, true);
        if (jqbVar.e == 0) {
            i3 = zpbVar2.i(i);
            if (jqbVar.y) {
                i3 = Math.max(i3, View.MeasureSpec.getSize(i));
                zpbVar2.v.a = i3;
                zpbVar2.w.a = -i3;
                zpbVar2.q = false;
                zpbVar2.g();
            }
            jqbVar.k(i, false);
            i4 = zpbVar.i(i2);
        } else {
            int i8 = zpbVar.i(i2);
            jqbVar.k(i, false);
            i3 = zpbVar2.i(i);
            i4 = i8;
        }
        int max = Math.max(i4, jqbVar.getSuggestedMinimumHeight());
        jqbVar.setMeasuredDimension(i3, max);
        zpbVar2.v.a = i3;
        zpbVar2.w.a = -i3;
        zpbVar2.q = false;
        zpbVar2.g();
        zpbVar.v.a = max;
        zpbVar.w.a = -max;
        zpbVar.q = false;
        zpbVar.g();
        int[] g = zpbVar2.g();
        int[] g2 = zpbVar.g();
        int[] copyOf = Arrays.copyOf(g2, g2.length);
        ArrayList arrayList = jqbVar.K;
        arrayList.clear();
        int i9 = g[g.length - 1];
        int childCount2 = jqbVar.getChildCount();
        int i10 = 0;
        while (i10 < childCount2) {
            int i11 = i10;
            cqb e = jqbVar.e(i11);
            eqb eqbVar = e.a;
            gqb gqbVar = eqbVar.b;
            gqb gqbVar2 = eqbVar.a;
            dqb dqbVar = gqbVar.b;
            dqb dqbVar2 = gqbVar2.b;
            int i12 = childCount2;
            int i13 = g[dqbVar.a];
            int i14 = g2[dqbVar2.a];
            int i15 = g[dqbVar.b];
            int i16 = g2[dqbVar2.b];
            int i17 = i15 - i13;
            int i18 = i16 - i14;
            int i19 = e.k;
            zpb zpbVar3 = zpbVar;
            int i20 = e.l;
            vpb a = gqbVar.a(true);
            vpb a2 = gqbVar2.a(false);
            du9 f = zpbVar2.f();
            aqb aqbVar = (aqb) ((Object[]) f.d)[((int[]) f.b)[i11]];
            du9 f2 = zpbVar3.f();
            zpb zpbVar4 = zpbVar2;
            aqb aqbVar2 = (aqb) ((Object[]) f2.d)[((int[]) f2.b)[i11]];
            int b = a.b(e, i17 - aqbVar.d(true));
            int b2 = a2.b(e, i18 - aqbVar2.d(true));
            int f3 = jqbVar.f(e, true, true);
            int f4 = jqbVar.f(e, false, true);
            int f5 = jqbVar.f(e, true, false);
            int i21 = f3 + f5;
            int f6 = f4 + jqbVar.f(e, false, false);
            int a3 = aqbVar.a(jqbVar, e, a, i19 + i21, true);
            jqbVar = this;
            int a4 = aqbVar2.a(jqbVar, e, a2, i20 + f6, false);
            int c = a.c(i19, i17 - i21);
            int c2 = a2.c(i20, i18 - f6);
            int i22 = i13 + b + a3;
            int f7 = !jqbVar.J ? f3 + i22 : tg4.f(i9, c, f5, i22);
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
                    dqb dqbVar3 = e.a.a.b;
                    if (dqbVar3.b - dqbVar3.a <= 1) {
                        ArrayList arrayList2 = jqbVar.L;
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
            zpbVar = zpbVar3;
            childCount2 = i12;
            zpbVar2 = zpbVar4;
        }
        int size2 = arrayList.size();
        int i26 = 0;
        while (i26 < size2) {
            cqb cqbVar = (cqb) arrayList.get(i26);
            int i27 = cqbVar.l;
            int i28 = cqbVar.d;
            int i29 = i27 - cqbVar.m;
            ArrayList arrayList3 = jqbVar.R;
            int size3 = arrayList3.size();
            for (int i30 = i28 + 1; i30 < size3; i30++) {
                cqb cqbVar2 = (cqb) arrayList3.get(i30);
                if (cqbVar.a.a.b.a != cqbVar2.a.a.b.a) {
                    break;
                }
                int i31 = cqbVar.m;
                int i32 = cqbVar2.m;
                if (i31 < i32) {
                    z = true;
                    break;
                }
                int i33 = cqbVar2.l - i32;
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
                    cqb cqbVar3 = (cqb) arrayList3.get(i34);
                    if (cqbVar.a.a.b.a != cqbVar3.a.a.b.a) {
                        break;
                    }
                    int i35 = cqbVar.m;
                    int i36 = cqbVar3.m;
                    if (i35 < i36) {
                        z = true;
                        break;
                    }
                    int i37 = cqbVar3.l - i36;
                    if (i37 > 0) {
                        i29 = Math.min(i29, i37);
                    }
                    i34--;
                }
            }
            if (!z) {
                cqbVar.l = cqbVar.m;
                cqbVar.g();
                max -= i29;
                int i38 = cqbVar.a.a.b.a;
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
                    cqb cqbVar4 = (cqb) arrayList3.get(i41);
                    if (cqbVar == cqbVar4) {
                        i5 = i41;
                    } else {
                        int i42 = cqbVar.a.a.b.a;
                        int i43 = cqbVar4.a.a.b.a;
                        if (i42 == i43) {
                            if (cqbVar4.m != cqbVar4.l) {
                                arrayList.remove(cqbVar4);
                                if (cqbVar4.d < i28) {
                                    i40--;
                                }
                                i39--;
                            }
                            int i44 = cqbVar4.l - i29;
                            cqbVar4.l = i44;
                            i5 = i41;
                            cqbVar4.d(cqbVar4.k, i44, true);
                        } else {
                            i5 = i41;
                            if (i42 < i43) {
                                cqbVar4.q -= i29;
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
        int childCount3 = jqbVar.getChildCount();
        for (int i45 = 0; i45 < childCount3; i45++) {
            cqb e2 = jqbVar.e(i45);
            jqbVar.Q.j(e2.b, e2.c());
            e2.n = e2.p;
            e2.o = e2.k;
        }
        jqbVar.E = i9;
        jqbVar.F = max;
        jqbVar.G = copyOf;
        jqbVar.setMeasuredDimension(i9, max);
    }

    @Override // android.view.View
    public final void requestLayout() {
        zpb zpbVar;
        super.requestLayout();
        zpb zpbVar2 = this.c;
        if (zpbVar2 == null || (zpbVar = this.d) == null) {
            return;
        }
        zpbVar2.l();
        zpbVar.l();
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
        zpb zpbVar = this.c;
        zpbVar.u = z;
        zpbVar.k();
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
            cqb e = e(i3);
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
                cqb e2 = e(i9);
                bqb bqbVar = e2.b;
                int b = bqbVar != null ? bqbVar.b() : 0;
                if (b > 0) {
                    dqb dqbVar = e2.a.a.b;
                    int max = Math.max(0, dqbVar.a);
                    int min = Math.min(i6, dqbVar.b);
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
                cqb e3 = e(i16);
                dqb dqbVar2 = e3.a.a.b;
                int max3 = Math.max(0, Math.min(i6, dqbVar2.a));
                int max4 = Math.max(max3, Math.min(i6, dqbVar2.b));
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
        zpb zpbVar = this.d;
        zpbVar.u = z;
        zpbVar.k();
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
