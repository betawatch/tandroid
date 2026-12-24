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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class k3c extends View {
    public static final w2c a0 = new w2c(0);
    public static final w2c b0 = new w2c(1);
    public static final w2c c0 = new w2c(3);
    public static final w2c d0 = new w2c(4);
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
    public final j3c T;
    public final ArrayList U;
    public boolean V;
    public final i3c W;
    public final m6c a;
    public int b;
    public final a3c c;
    public final a3c d;
    public int e;
    public boolean f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public k3c(Context context, j3c j3cVar, m6c m6cVar) {
        super(context);
        this.c = new a3c(this, true);
        this.d = new a3c(this, false);
        this.e = 0;
        this.f = false;
        this.h = 1;
        this.n = 0;
        this.r = cn.M(8.0f);
        this.s = cn.M(9.0f);
        this.w = cn.M(12.0f);
        this.y = true;
        this.J = new int[0];
        this.N = new ArrayList();
        this.O = new ArrayList();
        this.P = new Path();
        this.Q = new Path();
        this.R = new RectF();
        this.S = new float[8];
        this.U = new ArrayList();
        this.a = m6cVar;
        setRowCount(TLObject.FLAG_31);
        setColumnCount(TLObject.FLAG_31);
        setOrientation(0);
        setUseDefaultMargins(false);
        setAlignmentMode(1);
        setRowOrderPreserved(true);
        setColumnOrderPreserved(true);
        this.T = j3cVar;
        i3c i3cVar = new i3c(this, this);
        this.W = i3cVar;
        m4d.l(this, i3cVar);
    }

    public static void h(String str) {
        throw new IllegalArgumentException(str.concat(". "));
    }

    public static void l(f3c f3cVar, int i, int i2, int i3, int i4) {
        e3c e3cVar = new e3c(i, i2 + i);
        h3c h3cVar = f3cVar.a;
        f3cVar.a = new h3c(h3cVar.a, e3cVar, h3cVar.c, h3cVar.d);
        e3c e3cVar2 = new e3c(i3, i4 + i3);
        h3c h3cVar2 = f3cVar.b;
        f3cVar.b = new h3c(h3cVar2.a, e3cVar2, h3cVar2.c, h3cVar2.d);
    }

    public final void b(int i, int i2, int i3, int i4) {
        ArrayList arrayList = this.U;
        d3c d3cVar = new d3c(this, arrayList.size());
        f3c f3cVar = new f3c();
        e3c e3cVar = new e3c(i2, i4 + i2);
        w2c w2cVar = d0;
        f3cVar.a = new h3c(false, e3cVar, w2cVar, 0.0f);
        f3cVar.b = new h3c(false, new e3c(i, i3 + i), w2cVar, 0.0f);
        d3cVar.a = f3cVar;
        d3cVar.j = i2;
        arrayList.add(d3cVar);
        i();
    }

    public final void c(TL_iv.pageTableCell pagetablecell, int i, int i2, int i3) {
        if (i3 == 0) {
            i3 = 1;
        }
        ArrayList arrayList = this.U;
        d3c d3cVar = new d3c(this, arrayList.size());
        d3cVar.c = pagetablecell;
        f3c f3cVar = new f3c();
        int i4 = pagetablecell.rowspan;
        if (i4 == 0) {
            i4 = 1;
        }
        e3c e3cVar = new e3c(i2, i4 + i2);
        w2c w2cVar = d0;
        f3cVar.a = new h3c(false, e3cVar, w2cVar, 0.0f);
        f3cVar.b = new h3c(false, new e3c(i, i3 + i), w2cVar, 1.0f);
        d3cVar.a = f3cVar;
        d3cVar.j = i2;
        arrayList.add(d3cVar);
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
            f3c f3cVar = e(i7).a;
            h3c h3cVar = z ? f3cVar.a : f3cVar.b;
            e3c e3cVar = h3cVar.b;
            boolean z2 = h3cVar.a;
            int a = e3cVar.a();
            if (a <= 0 || a > 1024) {
                h("Table row or column span out of bounds");
                throw null;
            }
            if (z2) {
                i5 = e3cVar.a;
            }
            h3c h3cVar2 = z ? f3cVar.b : f3cVar.a;
            e3c e3cVar2 = h3cVar2.b;
            int a2 = e3cVar2.a();
            int i8 = e3cVar2.a;
            if (a2 > 0) {
                th = null;
                if (e3cVar2.a() <= 1024) {
                    boolean z3 = h3cVar2.a;
                    int a3 = e3cVar2.a();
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
                        l(f3cVar, i5, a, i6, a3);
                    } else {
                        l(f3cVar, i6, a3, i5, a);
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
        i3c i3cVar = this.W;
        if (i3cVar == null || !i3cVar.f(motionEvent)) {
            return super.dispatchHoverEvent(motionEvent);
        }
        return true;
    }

    public final d3c e(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.U;
        if (i < arrayList.size()) {
            return (d3c) arrayList.get(i);
        }
        return null;
    }

    public final int f(d3c d3cVar, boolean z, boolean z2) {
        int[] iArr;
        if (this.h == 1) {
            return g(d3cVar, z, z2);
        }
        a3c a3cVar = z ? this.c : this.d;
        if (z2) {
            if (a3cVar.j == null) {
                a3cVar.j = new int[a3cVar.e() + 1];
            }
            if (!a3cVar.k) {
                a3cVar.b(true);
                a3cVar.k = true;
            }
            iArr = a3cVar.j;
        } else {
            if (a3cVar.l == null) {
                a3cVar.l = new int[a3cVar.e() + 1];
            }
            if (!a3cVar.m) {
                a3cVar.b(false);
                a3cVar.m = true;
            }
            iArr = a3cVar.l;
        }
        f3c f3cVar = d3cVar.a;
        e3c e3cVar = (z ? f3cVar.b : f3cVar.a).b;
        return iArr[z2 ? e3cVar.a : e3cVar.b];
    }

    public final int g(d3c d3cVar, boolean z, boolean z2) {
        h3c h3cVar;
        a3c a3cVar;
        f3c f3cVar = d3cVar.a;
        int i = z ? z2 ? ((ViewGroup.MarginLayoutParams) f3cVar).leftMargin : ((ViewGroup.MarginLayoutParams) f3cVar).rightMargin : z2 ? ((ViewGroup.MarginLayoutParams) f3cVar).topMargin : ((ViewGroup.MarginLayoutParams) f3cVar).bottomMargin;
        if (i != Integer.MIN_VALUE) {
            return i;
        }
        if (!this.f) {
            return 0;
        }
        if (z) {
            h3cVar = f3cVar.b;
            a3cVar = this.c;
        } else {
            h3cVar = f3cVar.a;
            a3cVar = this.d;
        }
        e3c e3cVar = h3cVar.b;
        if ((z && this.M) != z2) {
            return 0;
        }
        a3cVar.e();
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
        a3c a3cVar = this.c;
        a3cVar.k();
        a3c a3cVar2 = this.d;
        a3cVar2.k();
        if (a3cVar == null || a3cVar2 == null) {
            return;
        }
        a3cVar.l();
        a3cVar2.l();
    }

    public final void j(d3c d3cVar, int i, int i2, boolean z) {
        d3cVar.d(f(d3cVar, true, false) + f(d3cVar, true, true) + i, f(d3cVar, false, false) + f(d3cVar, false, true) + i2, z);
    }

    public final void k(int i, boolean z) {
        int i2;
        int i3;
        TextPaint textPaint;
        CharSequence charSequence;
        u2c b;
        j3c j3cVar = this.T;
        int i4 = 0;
        if (!z || !this.V || this.e != 0) {
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                d3c e = e(i5);
                f3c f3cVar = e.a;
                if (z) {
                    float size = View.MeasureSpec.getSize(i);
                    e.e(j3cVar.c(e.c, this.b == 2 ? ((int) (size / 2.0f)) - (this.w << 2) : (int) (size / 1.5f)));
                    if (e.b != null) {
                        ((ViewGroup.MarginLayoutParams) f3cVar).height = Math.max(this.x, e.f + this.r + this.s);
                        int b2 = e.b.b();
                        i2 = b2 > 0 ? ((ViewGroup.MarginLayoutParams) f3cVar).height * b2 : e.e + (this.w << 1);
                        ((ViewGroup.MarginLayoutParams) f3cVar).width = i2;
                    } else {
                        ((ViewGroup.MarginLayoutParams) f3cVar).width = 0;
                        ((ViewGroup.MarginLayoutParams) f3cVar).height = 0;
                        i2 = 0;
                    }
                    j(e, i2, ((ViewGroup.MarginLayoutParams) f3cVar).height, true);
                } else {
                    boolean z2 = this.e == 0;
                    h3c h3cVar = z2 ? f3cVar.b : f3cVar.a;
                    h3c h3cVar2 = h3c.e;
                    if (h3cVar.a(z2) == d0) {
                        e3c e3cVar = h3cVar.b;
                        int[] g = (z2 ? this.c : this.d).g();
                        int f = (g[e3cVar.b] - g[e3cVar.a]) - (f(e, z2, false) + f(e, z2, true));
                        if (z2) {
                            c3c c3cVar = e.b;
                            int b3 = c3cVar != null ? c3cVar.b() : 0;
                            if (b3 > 0) {
                                int e2 = dg9.e(f, b3, 1);
                                ((ViewGroup.MarginLayoutParams) f3cVar).height = e2;
                                e.m = e2;
                            }
                            j(e, f, ((ViewGroup.MarginLayoutParams) f3cVar).height, false);
                        } else {
                            j(e, ((ViewGroup.MarginLayoutParams) f3cVar).width, f, false);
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
        u2c[] u2cVarArr = new u2c[childCount2];
        int i7 = 0;
        while (i7 < childCount2) {
            d3c e3 = e(i7);
            f3c f3cVar2 = e3.a;
            e3c e3cVar2 = f3cVar2.b.b;
            e3.e(j3cVar.c(e3.c, max));
            if (e3.b == null) {
                ((ViewGroup.MarginLayoutParams) f3cVar2).width = i4;
                ((ViewGroup.MarginLayoutParams) f3cVar2).height = i4;
                j(e3, i4, i4, true);
            } else {
                ((ViewGroup.MarginLayoutParams) f3cVar2).height = Math.max(this.x, e3.f + this.r + this.s);
                int b4 = e3.b.b();
                if (b4 > 0) {
                    int i8 = e3cVar2.a;
                    int a = e3cVar2.a();
                    int i9 = ((ViewGroup.MarginLayoutParams) f3cVar2).height * b4;
                    b = new u2c();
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
                    b = jof.b(charSequence, textPaint, e3cVar2.a, e3cVar2.a(), i6, max, e3.e);
                }
                u2cVarArr[i7] = b;
                arrayList.add(b);
            }
            i7++;
            i4 = 0;
        }
        int[] a3 = jof.a(this.b, size2, 0, arrayList);
        for (int i10 = 0; i10 < childCount2; i10++) {
            d3c e4 = e(i10);
            u2c u2cVar = u2cVarArr[i10];
            if (u2cVar != null) {
                f3c f3cVar3 = e4.a;
                if (e4.b.b() > 0) {
                    i3 = u2cVar.e;
                    ((ViewGroup.MarginLayoutParams) f3cVar3).width = i3;
                } else {
                    e3c e3cVar3 = f3cVar3.b.b;
                    int i11 = 0;
                    for (int max3 = Math.max(0, e3cVar3.a); max3 < Math.min(this.b, e3cVar3.b); max3++) {
                        i11 += a3[max3];
                    }
                    int max4 = Math.max(1, i11 - i6);
                    if (e4.e > max4) {
                        e4.e(j3cVar.c(e4.c, max4));
                        ((ViewGroup.MarginLayoutParams) f3cVar3).height = Math.max(this.x, e4.f + this.r + this.s);
                    }
                    i3 = e4.e + i6;
                    ((ViewGroup.MarginLayoutParams) f3cVar3).width = i3;
                }
                j(e4, i3, ((ViewGroup.MarginLayoutParams) f3cVar3).height, true);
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
        k3c k3cVar = this;
        k3cVar.d();
        a3c a3cVar = k3cVar.d;
        a3c a3cVar2 = k3cVar.c;
        if (a3cVar2 != null && a3cVar != null) {
            a3cVar2.l();
            a3cVar.l();
        }
        k3cVar.b = 0;
        int childCount = k3cVar.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            k3cVar.b = Math.max(k3cVar.b, k3cVar.e(i7).a.b.b.b);
        }
        k3cVar.k(i, true);
        if (k3cVar.e == 0) {
            i3 = a3cVar2.i(i);
            if (k3cVar.y) {
                i3 = Math.max(i3, View.MeasureSpec.getSize(i));
                a3cVar2.v.a = i3;
                a3cVar2.w.a = -i3;
                a3cVar2.q = false;
                a3cVar2.g();
            }
            k3cVar.k(i, false);
            i4 = a3cVar.i(i2);
        } else {
            int i8 = a3cVar.i(i2);
            k3cVar.k(i, false);
            i3 = a3cVar2.i(i);
            i4 = i8;
        }
        int max = Math.max(i4, k3cVar.getSuggestedMinimumHeight());
        k3cVar.setMeasuredDimension(i3, max);
        a3cVar2.v.a = i3;
        a3cVar2.w.a = -i3;
        a3cVar2.q = false;
        a3cVar2.g();
        a3cVar.v.a = max;
        a3cVar.w.a = -max;
        a3cVar.q = false;
        a3cVar.g();
        int[] g = a3cVar2.g();
        int[] g2 = a3cVar.g();
        int[] copyOf = Arrays.copyOf(g2, g2.length);
        ArrayList arrayList = k3cVar.N;
        arrayList.clear();
        int i9 = g[g.length - 1];
        int childCount2 = k3cVar.getChildCount();
        int i10 = 0;
        while (i10 < childCount2) {
            int i11 = i10;
            d3c e = k3cVar.e(i11);
            f3c f3cVar = e.a;
            h3c h3cVar = f3cVar.b;
            h3c h3cVar2 = f3cVar.a;
            e3c e3cVar = h3cVar.b;
            e3c e3cVar2 = h3cVar2.b;
            int i12 = childCount2;
            int i13 = g[e3cVar.a];
            int i14 = g2[e3cVar2.a];
            int i15 = g[e3cVar.b];
            int i16 = g2[e3cVar2.b];
            int i17 = i15 - i13;
            int i18 = i16 - i14;
            int i19 = e.k;
            a3c a3cVar3 = a3cVar;
            int i20 = e.l;
            w2c a = h3cVar.a(true);
            w2c a2 = h3cVar2.a(false);
            xh8 f = a3cVar2.f();
            b3c b3cVar = (b3c) ((Object[]) f.d)[((int[]) f.b)[i11]];
            xh8 f2 = a3cVar3.f();
            a3c a3cVar4 = a3cVar2;
            b3c b3cVar2 = (b3c) ((Object[]) f2.d)[((int[]) f2.b)[i11]];
            int b = a.b(e, i17 - b3cVar.d(true));
            int b2 = a2.b(e, i18 - b3cVar2.d(true));
            int f3 = k3cVar.f(e, true, true);
            int f4 = k3cVar.f(e, false, true);
            int f5 = k3cVar.f(e, true, false);
            int i21 = f3 + f5;
            int f6 = f4 + k3cVar.f(e, false, false);
            int a3 = b3cVar.a(k3cVar, e, a, i19 + i21, true);
            k3cVar = this;
            int a4 = b3cVar2.a(k3cVar, e, a2, i20 + f6, false);
            int c = a.c(i19, i17 - i21);
            int c2 = a2.c(i20, i18 - f6);
            int i22 = i13 + b + a3;
            int i23 = !k3cVar.M ? f3 + i22 : ((i9 - c) - f5) - i22;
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
                    e3c e3cVar3 = e.a.a.b;
                    if (e3cVar3.b - e3cVar3.a <= 1) {
                        ArrayList arrayList2 = k3cVar.O;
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
            a3cVar = a3cVar3;
            childCount2 = i12;
            a3cVar2 = a3cVar4;
        }
        int size2 = arrayList.size();
        int i27 = 0;
        while (i27 < size2) {
            d3c d3cVar = (d3c) arrayList.get(i27);
            int i28 = d3cVar.l;
            int i29 = d3cVar.d;
            int i30 = i28 - d3cVar.m;
            ArrayList arrayList3 = k3cVar.U;
            int size3 = arrayList3.size();
            for (int i31 = i29 + 1; i31 < size3; i31++) {
                d3c d3cVar2 = (d3c) arrayList3.get(i31);
                if (d3cVar.a.a.b.a != d3cVar2.a.a.b.a) {
                    break;
                }
                int i32 = d3cVar.m;
                int i33 = d3cVar2.m;
                if (i32 < i33) {
                    z = true;
                    break;
                }
                int i34 = d3cVar2.l - i33;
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
                    d3c d3cVar3 = (d3c) arrayList3.get(i35);
                    if (d3cVar.a.a.b.a != d3cVar3.a.a.b.a) {
                        break;
                    }
                    int i36 = d3cVar.m;
                    int i37 = d3cVar3.m;
                    if (i36 < i37) {
                        z = true;
                        break;
                    }
                    int i38 = d3cVar3.l - i37;
                    if (i38 > 0) {
                        i30 = Math.min(i30, i38);
                    }
                    i35--;
                }
            }
            if (!z) {
                d3cVar.l = d3cVar.m;
                d3cVar.g();
                max -= i30;
                int i39 = d3cVar.a.a.b.a;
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
                    d3c d3cVar4 = (d3c) arrayList3.get(i42);
                    if (d3cVar == d3cVar4) {
                        i5 = i42;
                    } else {
                        int i43 = d3cVar.a.a.b.a;
                        int i44 = d3cVar4.a.a.b.a;
                        if (i43 == i44) {
                            if (d3cVar4.m != d3cVar4.l) {
                                arrayList.remove(d3cVar4);
                                if (d3cVar4.d < i29) {
                                    i41--;
                                }
                                i40--;
                            }
                            int i45 = d3cVar4.l - i30;
                            d3cVar4.l = i45;
                            i5 = i42;
                            d3cVar4.d(d3cVar4.k, i45, true);
                        } else {
                            i5 = i42;
                            if (i43 < i44) {
                                d3cVar4.q -= i30;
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
        int childCount3 = k3cVar.getChildCount();
        for (int i46 = 0; i46 < childCount3; i46++) {
            d3c e2 = k3cVar.e(i46);
            k3cVar.T.j(e2.b, e2.c());
            e2.n = e2.p;
            e2.o = e2.k;
        }
        k3cVar.H = i9;
        k3cVar.I = max;
        k3cVar.J = copyOf;
        k3cVar.setMeasuredDimension(i9, max);
    }

    @Override // android.view.View
    public final void requestLayout() {
        a3c a3cVar;
        super.requestLayout();
        a3c a3cVar2 = this.c;
        if (a3cVar2 == null || (a3cVar = this.d) == null) {
            return;
        }
        a3cVar2.l();
        a3cVar.l();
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
        a3c a3cVar = this.c;
        a3cVar.u = z;
        a3cVar.k();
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
            d3c e = e(i3);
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
                d3c e2 = e(i9);
                c3c c3cVar = e2.b;
                int b = c3cVar != null ? c3cVar.b() : 0;
                if (b > 0) {
                    e3c e3cVar = e2.a.a.b;
                    int max = Math.max(0, e3cVar.a);
                    int min = Math.min(i6, e3cVar.b);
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
                d3c e3 = e(i16);
                e3c e3cVar2 = e3.a.a.b;
                int max3 = Math.max(0, Math.min(i6, e3cVar2.a));
                int max4 = Math.max(max3, Math.min(i6, e3cVar2.b));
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
        a3c a3cVar = this.d;
        a3cVar.u = z;
        a3cVar.k();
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
