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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class olb extends View {
    public static final alb U = new alb(0);
    public static final alb V = new alb(1);
    public static final alb W = new alb(3);
    public static final alb a0 = new alb(4);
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
    public final nlb Q;
    public final ArrayList R;
    public boolean S;
    public final mlb T;
    public final qob a;
    public int b;
    public final elb c;
    public final elb d;
    public int e;
    public boolean f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public olb(Context context, nlb nlbVar, qob qobVar) {
        super(context);
        this.c = new elb(this, true);
        this.d = new elb(this, false);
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
        this.a = qobVar;
        setRowCount(TLObject.FLAG_31);
        setColumnCount(TLObject.FLAG_31);
        setOrientation(0);
        setUseDefaultMargins(false);
        setAlignmentMode(1);
        setRowOrderPreserved(true);
        setColumnOrderPreserved(true);
        this.Q = nlbVar;
        mlb mlbVar = new mlb(this, this);
        this.T = mlbVar;
        zjc.l(this, mlbVar);
    }

    public static void h(String str) {
        throw new IllegalArgumentException(str.concat(". "));
    }

    public static void l(jlb jlbVar, int i, int i2, int i3, int i4) {
        ilb ilbVar = new ilb(i, i2 + i);
        llb llbVar = jlbVar.a;
        jlbVar.a = new llb(llbVar.a, ilbVar, llbVar.c, llbVar.d);
        ilb ilbVar2 = new ilb(i3, i4 + i3);
        llb llbVar2 = jlbVar.b;
        jlbVar.b = new llb(llbVar2.a, ilbVar2, llbVar2.c, llbVar2.d);
    }

    public final void b(int i, int i2, int i3, int i4) {
        ArrayList arrayList = this.R;
        hlb hlbVar = new hlb(this, arrayList.size());
        jlb jlbVar = new jlb();
        ilb ilbVar = new ilb(i2, i4 + i2);
        alb albVar = a0;
        jlbVar.a = new llb(false, ilbVar, albVar, 0.0f);
        jlbVar.b = new llb(false, new ilb(i, i3 + i), albVar, 0.0f);
        hlbVar.a = jlbVar;
        hlbVar.j = i2;
        arrayList.add(hlbVar);
        i();
    }

    public final void c(TL_iv.pageTableCell pagetablecell, int i, int i2, int i3) {
        if (i3 == 0) {
            i3 = 1;
        }
        ArrayList arrayList = this.R;
        hlb hlbVar = new hlb(this, arrayList.size());
        hlbVar.c = pagetablecell;
        jlb jlbVar = new jlb();
        int i4 = pagetablecell.rowspan;
        if (i4 == 0) {
            i4 = 1;
        }
        ilb ilbVar = new ilb(i2, i4 + i2);
        alb albVar = a0;
        jlbVar.a = new llb(false, ilbVar, albVar, 0.0f);
        jlbVar.b = new llb(false, new ilb(i, i3 + i), albVar, 1.0f);
        hlbVar.a = jlbVar;
        hlbVar.j = i2;
        arrayList.add(hlbVar);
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
            jlb jlbVar = e(i7).a;
            llb llbVar = z ? jlbVar.a : jlbVar.b;
            ilb ilbVar = llbVar.b;
            boolean z2 = llbVar.a;
            int a = ilbVar.a();
            if (a <= 0 || a > 1024) {
                h("Table row or column span out of bounds");
                throw null;
            }
            if (z2) {
                i5 = ilbVar.a;
            }
            llb llbVar2 = z ? jlbVar.b : jlbVar.a;
            ilb ilbVar2 = llbVar2.b;
            int a2 = ilbVar2.a();
            int i8 = ilbVar2.a;
            if (a2 > 0) {
                th = null;
                if (ilbVar2.a() <= 1024) {
                    boolean z3 = llbVar2.a;
                    int a3 = ilbVar2.a();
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
                        l(jlbVar, i5, a, i6, a3);
                    } else {
                        l(jlbVar, i6, a3, i5, a);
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
        mlb mlbVar = this.T;
        if (mlbVar == null || !mlbVar.f(motionEvent)) {
            return super.dispatchHoverEvent(motionEvent);
        }
        return true;
    }

    public final hlb e(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.R;
        if (i < arrayList.size()) {
            return (hlb) arrayList.get(i);
        }
        return null;
    }

    public final int f(hlb hlbVar, boolean z, boolean z2) {
        int[] iArr;
        if (this.h == 1) {
            return g(hlbVar, z, z2);
        }
        elb elbVar = z ? this.c : this.d;
        if (z2) {
            if (elbVar.j == null) {
                elbVar.j = new int[elbVar.e() + 1];
            }
            if (!elbVar.k) {
                elbVar.b(true);
                elbVar.k = true;
            }
            iArr = elbVar.j;
        } else {
            if (elbVar.l == null) {
                elbVar.l = new int[elbVar.e() + 1];
            }
            if (!elbVar.m) {
                elbVar.b(false);
                elbVar.m = true;
            }
            iArr = elbVar.l;
        }
        jlb jlbVar = hlbVar.a;
        ilb ilbVar = (z ? jlbVar.b : jlbVar.a).b;
        return iArr[z2 ? ilbVar.a : ilbVar.b];
    }

    public final int g(hlb hlbVar, boolean z, boolean z2) {
        llb llbVar;
        elb elbVar;
        jlb jlbVar = hlbVar.a;
        int i = z ? z2 ? ((ViewGroup.MarginLayoutParams) jlbVar).leftMargin : ((ViewGroup.MarginLayoutParams) jlbVar).rightMargin : z2 ? ((ViewGroup.MarginLayoutParams) jlbVar).topMargin : ((ViewGroup.MarginLayoutParams) jlbVar).bottomMargin;
        if (i != Integer.MIN_VALUE) {
            return i;
        }
        if (!this.f) {
            return 0;
        }
        if (z) {
            llbVar = jlbVar.b;
            elbVar = this.c;
        } else {
            llbVar = jlbVar.a;
            elbVar = this.d;
        }
        ilb ilbVar = llbVar.b;
        if ((z && this.J) != z2) {
            return 0;
        }
        elbVar.e();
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
        elb elbVar = this.c;
        elbVar.k();
        elb elbVar2 = this.d;
        elbVar2.k();
        if (elbVar == null || elbVar2 == null) {
            return;
        }
        elbVar.l();
        elbVar2.l();
    }

    public final void j(hlb hlbVar, int i, int i2, boolean z) {
        hlbVar.d(f(hlbVar, true, false) + f(hlbVar, true, true) + i, f(hlbVar, false, false) + f(hlbVar, false, true) + i2, z);
    }

    public final void k(int i, boolean z) {
        int i2;
        int i3;
        TextPaint textPaint;
        CharSequence charSequence;
        ykb b;
        nlb nlbVar = this.Q;
        int i4 = 0;
        if (!z || !this.S || this.e != 0) {
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                hlb e = e(i5);
                jlb jlbVar = e.a;
                if (z) {
                    float size = View.MeasureSpec.getSize(i);
                    e.e(nlbVar.c(e.c, this.b == 2 ? ((int) (size / 2.0f)) - (this.w << 2) : (int) (size / 1.5f)));
                    if (e.b != null) {
                        ((ViewGroup.MarginLayoutParams) jlbVar).height = Math.max(this.x, e.f + this.r + this.s);
                        int b2 = e.b.b();
                        i2 = b2 > 0 ? ((ViewGroup.MarginLayoutParams) jlbVar).height * b2 : e.e + (this.w << 1);
                        ((ViewGroup.MarginLayoutParams) jlbVar).width = i2;
                    } else {
                        ((ViewGroup.MarginLayoutParams) jlbVar).width = 0;
                        ((ViewGroup.MarginLayoutParams) jlbVar).height = 0;
                        i2 = 0;
                    }
                    j(e, i2, ((ViewGroup.MarginLayoutParams) jlbVar).height, true);
                } else {
                    boolean z2 = this.e == 0;
                    llb llbVar = z2 ? jlbVar.b : jlbVar.a;
                    llb llbVar2 = llb.e;
                    if (llbVar.a(z2) == a0) {
                        ilb ilbVar = llbVar.b;
                        int[] g = (z2 ? this.c : this.d).g();
                        int f = (g[ilbVar.b] - g[ilbVar.a]) - (f(e, z2, false) + f(e, z2, true));
                        if (z2) {
                            glb glbVar = e.b;
                            int b3 = glbVar != null ? glbVar.b() : 0;
                            if (b3 > 0) {
                                int max = Math.max(1, Math.round(f / b3));
                                ((ViewGroup.MarginLayoutParams) jlbVar).height = max;
                                e.m = max;
                            }
                            j(e, f, ((ViewGroup.MarginLayoutParams) jlbVar).height, false);
                        } else {
                            j(e, ((ViewGroup.MarginLayoutParams) jlbVar).width, f, false);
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
        ykb[] ykbVarArr = new ykb[childCount2];
        int i7 = 0;
        while (i7 < childCount2) {
            hlb e2 = e(i7);
            jlb jlbVar2 = e2.a;
            ilb ilbVar2 = jlbVar2.b.b;
            e2.e(nlbVar.c(e2.c, max2));
            if (e2.b == null) {
                ((ViewGroup.MarginLayoutParams) jlbVar2).width = i4;
                ((ViewGroup.MarginLayoutParams) jlbVar2).height = i4;
                j(e2, i4, i4, true);
            } else {
                ((ViewGroup.MarginLayoutParams) jlbVar2).height = Math.max(this.x, e2.f + this.r + this.s);
                int b4 = e2.b.b();
                if (b4 > 0) {
                    int i8 = ilbVar2.a;
                    int a = ilbVar2.a();
                    int i9 = ((ViewGroup.MarginLayoutParams) jlbVar2).height * b4;
                    b = new ykb();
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
                    b = q2f.b(charSequence, textPaint, ilbVar2.a, ilbVar2.a(), i6, max2, e2.e);
                }
                ykbVarArr[i7] = b;
                arrayList.add(b);
            }
            i7++;
            i4 = 0;
        }
        int[] a3 = q2f.a(this.b, size2, 0, arrayList);
        for (int i10 = 0; i10 < childCount2; i10++) {
            hlb e3 = e(i10);
            ykb ykbVar = ykbVarArr[i10];
            if (ykbVar != null) {
                jlb jlbVar3 = e3.a;
                if (e3.b.b() > 0) {
                    i3 = ykbVar.e;
                    ((ViewGroup.MarginLayoutParams) jlbVar3).width = i3;
                } else {
                    ilb ilbVar3 = jlbVar3.b.b;
                    int i11 = 0;
                    for (int max4 = Math.max(0, ilbVar3.a); max4 < Math.min(this.b, ilbVar3.b); max4++) {
                        i11 += a3[max4];
                    }
                    int max5 = Math.max(1, i11 - i6);
                    if (e3.e > max5) {
                        e3.e(nlbVar.c(e3.c, max5));
                        ((ViewGroup.MarginLayoutParams) jlbVar3).height = Math.max(this.x, e3.f + this.r + this.s);
                    }
                    i3 = e3.e + i6;
                    ((ViewGroup.MarginLayoutParams) jlbVar3).width = i3;
                }
                j(e3, i3, ((ViewGroup.MarginLayoutParams) jlbVar3).height, true);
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
        olb olbVar = this;
        olbVar.d();
        elb elbVar = olbVar.d;
        elb elbVar2 = olbVar.c;
        if (elbVar2 != null && elbVar != null) {
            elbVar2.l();
            elbVar.l();
        }
        olbVar.b = 0;
        int childCount = olbVar.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            olbVar.b = Math.max(olbVar.b, olbVar.e(i7).a.b.b.b);
        }
        olbVar.k(i, true);
        if (olbVar.e == 0) {
            i3 = elbVar2.i(i);
            if (olbVar.y) {
                i3 = Math.max(i3, View.MeasureSpec.getSize(i));
                elbVar2.v.a = i3;
                elbVar2.w.a = -i3;
                elbVar2.q = false;
                elbVar2.g();
            }
            olbVar.k(i, false);
            i4 = elbVar.i(i2);
        } else {
            int i8 = elbVar.i(i2);
            olbVar.k(i, false);
            i3 = elbVar2.i(i);
            i4 = i8;
        }
        int max = Math.max(i4, olbVar.getSuggestedMinimumHeight());
        olbVar.setMeasuredDimension(i3, max);
        elbVar2.v.a = i3;
        elbVar2.w.a = -i3;
        elbVar2.q = false;
        elbVar2.g();
        elbVar.v.a = max;
        elbVar.w.a = -max;
        elbVar.q = false;
        elbVar.g();
        int[] g = elbVar2.g();
        int[] g2 = elbVar.g();
        int[] copyOf = Arrays.copyOf(g2, g2.length);
        ArrayList arrayList = olbVar.K;
        arrayList.clear();
        int i9 = g[g.length - 1];
        int childCount2 = olbVar.getChildCount();
        int i10 = 0;
        while (i10 < childCount2) {
            int i11 = i10;
            hlb e = olbVar.e(i11);
            jlb jlbVar = e.a;
            llb llbVar = jlbVar.b;
            llb llbVar2 = jlbVar.a;
            ilb ilbVar = llbVar.b;
            ilb ilbVar2 = llbVar2.b;
            int i12 = childCount2;
            int i13 = g[ilbVar.a];
            int i14 = g2[ilbVar2.a];
            int i15 = g[ilbVar.b];
            int i16 = g2[ilbVar2.b];
            int i17 = i15 - i13;
            int i18 = i16 - i14;
            int i19 = e.k;
            elb elbVar3 = elbVar;
            int i20 = e.l;
            alb a = llbVar.a(true);
            alb a2 = llbVar2.a(false);
            uq9 f = elbVar2.f();
            flb flbVar = (flb) ((Object[]) f.d)[((int[]) f.b)[i11]];
            uq9 f2 = elbVar3.f();
            elb elbVar4 = elbVar2;
            flb flbVar2 = (flb) ((Object[]) f2.d)[((int[]) f2.b)[i11]];
            int b = a.b(e, i17 - flbVar.d(true));
            int b2 = a2.b(e, i18 - flbVar2.d(true));
            int f3 = olbVar.f(e, true, true);
            int f4 = olbVar.f(e, false, true);
            int f5 = olbVar.f(e, true, false);
            int i21 = f3 + f5;
            int f6 = f4 + olbVar.f(e, false, false);
            int a3 = flbVar.a(olbVar, e, a, i19 + i21, true);
            olbVar = this;
            int a4 = flbVar2.a(olbVar, e, a2, i20 + f6, false);
            int c = a.c(i19, i17 - i21);
            int c2 = a2.c(i20, i18 - f6);
            int i22 = i13 + b + a3;
            int f7 = !olbVar.J ? f3 + i22 : me4.f(i9, c, f5, i22);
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
                    ilb ilbVar3 = e.a.a.b;
                    if (ilbVar3.b - ilbVar3.a <= 1) {
                        ArrayList arrayList2 = olbVar.L;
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
            elbVar = elbVar3;
            childCount2 = i12;
            elbVar2 = elbVar4;
        }
        int size2 = arrayList.size();
        int i26 = 0;
        while (i26 < size2) {
            hlb hlbVar = (hlb) arrayList.get(i26);
            int i27 = hlbVar.l;
            int i28 = hlbVar.d;
            int i29 = i27 - hlbVar.m;
            ArrayList arrayList3 = olbVar.R;
            int size3 = arrayList3.size();
            for (int i30 = i28 + 1; i30 < size3; i30++) {
                hlb hlbVar2 = (hlb) arrayList3.get(i30);
                if (hlbVar.a.a.b.a != hlbVar2.a.a.b.a) {
                    break;
                }
                int i31 = hlbVar.m;
                int i32 = hlbVar2.m;
                if (i31 < i32) {
                    z = true;
                    break;
                }
                int i33 = hlbVar2.l - i32;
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
                    hlb hlbVar3 = (hlb) arrayList3.get(i34);
                    if (hlbVar.a.a.b.a != hlbVar3.a.a.b.a) {
                        break;
                    }
                    int i35 = hlbVar.m;
                    int i36 = hlbVar3.m;
                    if (i35 < i36) {
                        z = true;
                        break;
                    }
                    int i37 = hlbVar3.l - i36;
                    if (i37 > 0) {
                        i29 = Math.min(i29, i37);
                    }
                    i34--;
                }
            }
            if (!z) {
                hlbVar.l = hlbVar.m;
                hlbVar.g();
                max -= i29;
                int i38 = hlbVar.a.a.b.a;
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
                    hlb hlbVar4 = (hlb) arrayList3.get(i41);
                    if (hlbVar == hlbVar4) {
                        i5 = i41;
                    } else {
                        int i42 = hlbVar.a.a.b.a;
                        int i43 = hlbVar4.a.a.b.a;
                        if (i42 == i43) {
                            if (hlbVar4.m != hlbVar4.l) {
                                arrayList.remove(hlbVar4);
                                if (hlbVar4.d < i28) {
                                    i40--;
                                }
                                i39--;
                            }
                            int i44 = hlbVar4.l - i29;
                            hlbVar4.l = i44;
                            i5 = i41;
                            hlbVar4.d(hlbVar4.k, i44, true);
                        } else {
                            i5 = i41;
                            if (i42 < i43) {
                                hlbVar4.q -= i29;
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
        int childCount3 = olbVar.getChildCount();
        for (int i45 = 0; i45 < childCount3; i45++) {
            hlb e2 = olbVar.e(i45);
            olbVar.Q.g(e2.b, e2.c());
            e2.n = e2.p;
            e2.o = e2.k;
        }
        olbVar.E = i9;
        olbVar.F = max;
        olbVar.G = copyOf;
        olbVar.setMeasuredDimension(i9, max);
    }

    @Override // android.view.View
    public final void requestLayout() {
        elb elbVar;
        super.requestLayout();
        elb elbVar2 = this.c;
        if (elbVar2 == null || (elbVar = this.d) == null) {
            return;
        }
        elbVar2.l();
        elbVar.l();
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
        elb elbVar = this.c;
        elbVar.u = z;
        elbVar.k();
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
            hlb e = e(i3);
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
                hlb e2 = e(i9);
                glb glbVar = e2.b;
                int b = glbVar != null ? glbVar.b() : 0;
                if (b > 0) {
                    ilb ilbVar = e2.a.a.b;
                    int max = Math.max(0, ilbVar.a);
                    int min = Math.min(i6, ilbVar.b);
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
                hlb e3 = e(i16);
                ilb ilbVar2 = e3.a.a.b;
                int max3 = Math.max(0, Math.min(i6, ilbVar2.a));
                int max4 = Math.max(max3, Math.min(i6, ilbVar2.b));
                int i17 = iArr4[max3];
                int i18 = iArr4[max4];
                e3.q = i17;
                e3.l = Math.max(0, i18 - i17);
                if (e3.c != null) {
                    e3.g();
                }
                this.Q.g(e3.b, e3.c());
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
        elb elbVar = this.d;
        elbVar.u = z;
        elbVar.k();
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
