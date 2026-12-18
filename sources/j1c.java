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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class j1c extends View {
    public static final v0c a0 = new v0c(0);
    public static final v0c b0 = new v0c(1);
    public static final v0c c0 = new v0c(3);
    public static final v0c d0 = new v0c(4);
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
    public final i1c T;
    public final ArrayList U;
    public boolean V;
    public final h1c W;
    public final k4c a;
    public int b;
    public final z0c c;
    public final z0c d;
    public int e;
    public boolean f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public j1c(Context context, i1c i1cVar, k4c k4cVar) {
        super(context);
        this.c = new z0c(this, true);
        this.d = new z0c(this, false);
        this.e = 0;
        this.f = false;
        this.h = 1;
        this.n = 0;
        this.r = cm.M(8.0f);
        this.s = cm.M(9.0f);
        this.w = cm.M(12.0f);
        this.y = true;
        this.J = new int[0];
        this.N = new ArrayList();
        this.O = new ArrayList();
        this.P = new Path();
        this.Q = new Path();
        this.R = new RectF();
        this.S = new float[8];
        this.U = new ArrayList();
        this.a = k4cVar;
        setRowCount(TLObject.FLAG_31);
        setColumnCount(TLObject.FLAG_31);
        setOrientation(0);
        setUseDefaultMargins(false);
        setAlignmentMode(1);
        setRowOrderPreserved(true);
        setColumnOrderPreserved(true);
        this.T = i1cVar;
        h1c h1cVar = new h1c(this, this);
        this.W = h1cVar;
        c2d.l(this, h1cVar);
    }

    public static void h(String str) {
        throw new IllegalArgumentException(str.concat(". "));
    }

    public static void l(e1c e1cVar, int i, int i2, int i3, int i4) {
        d1c d1cVar = new d1c(i, i2 + i);
        g1c g1cVar = e1cVar.a;
        e1cVar.a = new g1c(g1cVar.a, d1cVar, g1cVar.c, g1cVar.d);
        d1c d1cVar2 = new d1c(i3, i4 + i3);
        g1c g1cVar2 = e1cVar.b;
        e1cVar.b = new g1c(g1cVar2.a, d1cVar2, g1cVar2.c, g1cVar2.d);
    }

    public final void b(int i, int i2, int i3, int i4) {
        ArrayList arrayList = this.U;
        c1c c1cVar = new c1c(this, arrayList.size());
        e1c e1cVar = new e1c();
        d1c d1cVar = new d1c(i2, i4 + i2);
        v0c v0cVar = d0;
        e1cVar.a = new g1c(false, d1cVar, v0cVar, 0.0f);
        e1cVar.b = new g1c(false, new d1c(i, i3 + i), v0cVar, 0.0f);
        c1cVar.a = e1cVar;
        c1cVar.j = i2;
        arrayList.add(c1cVar);
        i();
    }

    public final void c(TL_iv.pageTableCell pagetablecell, int i, int i2, int i3) {
        if (i3 == 0) {
            i3 = 1;
        }
        ArrayList arrayList = this.U;
        c1c c1cVar = new c1c(this, arrayList.size());
        c1cVar.c = pagetablecell;
        e1c e1cVar = new e1c();
        int i4 = pagetablecell.rowspan;
        if (i4 == 0) {
            i4 = 1;
        }
        d1c d1cVar = new d1c(i2, i4 + i2);
        v0c v0cVar = d0;
        e1cVar.a = new g1c(false, d1cVar, v0cVar, 0.0f);
        e1cVar.b = new g1c(false, new d1c(i, i3 + i), v0cVar, 1.0f);
        c1cVar.a = e1cVar;
        c1cVar.j = i2;
        arrayList.add(c1cVar);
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
            e1c e1cVar = e(i7).a;
            g1c g1cVar = z ? e1cVar.a : e1cVar.b;
            d1c d1cVar = g1cVar.b;
            boolean z2 = g1cVar.a;
            int a = d1cVar.a();
            if (a <= 0 || a > 1024) {
                h("Table row or column span out of bounds");
                throw null;
            }
            if (z2) {
                i5 = d1cVar.a;
            }
            g1c g1cVar2 = z ? e1cVar.b : e1cVar.a;
            d1c d1cVar2 = g1cVar2.b;
            int a2 = d1cVar2.a();
            int i8 = d1cVar2.a;
            if (a2 > 0) {
                th = null;
                if (d1cVar2.a() <= 1024) {
                    boolean z3 = g1cVar2.a;
                    int a3 = d1cVar2.a();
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
                        l(e1cVar, i5, a, i6, a3);
                    } else {
                        l(e1cVar, i6, a3, i5, a);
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
        h1c h1cVar = this.W;
        if (h1cVar == null || !h1cVar.f(motionEvent)) {
            return super.dispatchHoverEvent(motionEvent);
        }
        return true;
    }

    public final c1c e(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.U;
        if (i < arrayList.size()) {
            return (c1c) arrayList.get(i);
        }
        return null;
    }

    public final int f(c1c c1cVar, boolean z, boolean z2) {
        int[] iArr;
        if (this.h == 1) {
            return g(c1cVar, z, z2);
        }
        z0c z0cVar = z ? this.c : this.d;
        if (z2) {
            if (z0cVar.j == null) {
                z0cVar.j = new int[z0cVar.e() + 1];
            }
            if (!z0cVar.k) {
                z0cVar.b(true);
                z0cVar.k = true;
            }
            iArr = z0cVar.j;
        } else {
            if (z0cVar.l == null) {
                z0cVar.l = new int[z0cVar.e() + 1];
            }
            if (!z0cVar.m) {
                z0cVar.b(false);
                z0cVar.m = true;
            }
            iArr = z0cVar.l;
        }
        e1c e1cVar = c1cVar.a;
        d1c d1cVar = (z ? e1cVar.b : e1cVar.a).b;
        return iArr[z2 ? d1cVar.a : d1cVar.b];
    }

    public final int g(c1c c1cVar, boolean z, boolean z2) {
        g1c g1cVar;
        z0c z0cVar;
        e1c e1cVar = c1cVar.a;
        int i = z ? z2 ? ((ViewGroup.MarginLayoutParams) e1cVar).leftMargin : ((ViewGroup.MarginLayoutParams) e1cVar).rightMargin : z2 ? ((ViewGroup.MarginLayoutParams) e1cVar).topMargin : ((ViewGroup.MarginLayoutParams) e1cVar).bottomMargin;
        if (i != Integer.MIN_VALUE) {
            return i;
        }
        if (!this.f) {
            return 0;
        }
        if (z) {
            g1cVar = e1cVar.b;
            z0cVar = this.c;
        } else {
            g1cVar = e1cVar.a;
            z0cVar = this.d;
        }
        d1c d1cVar = g1cVar.b;
        if ((z && this.M) != z2) {
            return 0;
        }
        z0cVar.e();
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
        z0c z0cVar = this.c;
        z0cVar.k();
        z0c z0cVar2 = this.d;
        z0cVar2.k();
        if (z0cVar == null || z0cVar2 == null) {
            return;
        }
        z0cVar.l();
        z0cVar2.l();
    }

    public final void j(c1c c1cVar, int i, int i2, boolean z) {
        c1cVar.d(f(c1cVar, true, false) + f(c1cVar, true, true) + i, f(c1cVar, false, false) + f(c1cVar, false, true) + i2, z);
    }

    public final void k(int i, boolean z) {
        int i2;
        int i3;
        TextPaint textPaint;
        CharSequence charSequence;
        t0c b;
        i1c i1cVar = this.T;
        int i4 = 0;
        if (!z || !this.V || this.e != 0) {
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                c1c e = e(i5);
                e1c e1cVar = e.a;
                if (z) {
                    float size = View.MeasureSpec.getSize(i);
                    e.e(i1cVar.c(e.c, this.b == 2 ? ((int) (size / 2.0f)) - (this.w << 2) : (int) (size / 1.5f)));
                    if (e.b != null) {
                        ((ViewGroup.MarginLayoutParams) e1cVar).height = Math.max(this.x, e.f + this.r + this.s);
                        int b2 = e.b.b();
                        i2 = b2 > 0 ? ((ViewGroup.MarginLayoutParams) e1cVar).height * b2 : e.e + (this.w << 1);
                        ((ViewGroup.MarginLayoutParams) e1cVar).width = i2;
                    } else {
                        ((ViewGroup.MarginLayoutParams) e1cVar).width = 0;
                        ((ViewGroup.MarginLayoutParams) e1cVar).height = 0;
                        i2 = 0;
                    }
                    j(e, i2, ((ViewGroup.MarginLayoutParams) e1cVar).height, true);
                } else {
                    boolean z2 = this.e == 0;
                    g1c g1cVar = z2 ? e1cVar.b : e1cVar.a;
                    g1c g1cVar2 = g1c.e;
                    if (g1cVar.a(z2) == d0) {
                        d1c d1cVar = g1cVar.b;
                        int[] g = (z2 ? this.c : this.d).g();
                        int f = (g[d1cVar.b] - g[d1cVar.a]) - (f(e, z2, false) + f(e, z2, true));
                        if (z2) {
                            b1c b1cVar = e.b;
                            int b3 = b1cVar != null ? b1cVar.b() : 0;
                            if (b3 > 0) {
                                int f2 = le9.f(f, b3, 1);
                                ((ViewGroup.MarginLayoutParams) e1cVar).height = f2;
                                e.m = f2;
                            }
                            j(e, f, ((ViewGroup.MarginLayoutParams) e1cVar).height, false);
                        } else {
                            j(e, ((ViewGroup.MarginLayoutParams) e1cVar).width, f, false);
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
        t0c[] t0cVarArr = new t0c[childCount2];
        int i7 = 0;
        while (i7 < childCount2) {
            c1c e2 = e(i7);
            e1c e1cVar2 = e2.a;
            d1c d1cVar2 = e1cVar2.b.b;
            e2.e(i1cVar.c(e2.c, max));
            if (e2.b == null) {
                ((ViewGroup.MarginLayoutParams) e1cVar2).width = i4;
                ((ViewGroup.MarginLayoutParams) e1cVar2).height = i4;
                j(e2, i4, i4, true);
            } else {
                ((ViewGroup.MarginLayoutParams) e1cVar2).height = Math.max(this.x, e2.f + this.r + this.s);
                int b4 = e2.b.b();
                if (b4 > 0) {
                    int i8 = d1cVar2.a;
                    int a = d1cVar2.a();
                    int i9 = ((ViewGroup.MarginLayoutParams) e1cVar2).height * b4;
                    b = new t0c();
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
                    b = wlf.b(charSequence, textPaint, d1cVar2.a, d1cVar2.a(), i6, max, e2.e);
                }
                t0cVarArr[i7] = b;
                arrayList.add(b);
            }
            i7++;
            i4 = 0;
        }
        int[] a3 = wlf.a(this.b, size2, 0, arrayList);
        for (int i10 = 0; i10 < childCount2; i10++) {
            c1c e3 = e(i10);
            t0c t0cVar = t0cVarArr[i10];
            if (t0cVar != null) {
                e1c e1cVar3 = e3.a;
                if (e3.b.b() > 0) {
                    i3 = t0cVar.e;
                    ((ViewGroup.MarginLayoutParams) e1cVar3).width = i3;
                } else {
                    d1c d1cVar3 = e1cVar3.b.b;
                    int i11 = 0;
                    for (int max3 = Math.max(0, d1cVar3.a); max3 < Math.min(this.b, d1cVar3.b); max3++) {
                        i11 += a3[max3];
                    }
                    int max4 = Math.max(1, i11 - i6);
                    if (e3.e > max4) {
                        e3.e(i1cVar.c(e3.c, max4));
                        ((ViewGroup.MarginLayoutParams) e1cVar3).height = Math.max(this.x, e3.f + this.r + this.s);
                    }
                    i3 = e3.e + i6;
                    ((ViewGroup.MarginLayoutParams) e1cVar3).width = i3;
                }
                j(e3, i3, ((ViewGroup.MarginLayoutParams) e1cVar3).height, true);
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
        j1c j1cVar = this;
        j1cVar.d();
        z0c z0cVar = j1cVar.d;
        z0c z0cVar2 = j1cVar.c;
        if (z0cVar2 != null && z0cVar != null) {
            z0cVar2.l();
            z0cVar.l();
        }
        j1cVar.b = 0;
        int childCount = j1cVar.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            j1cVar.b = Math.max(j1cVar.b, j1cVar.e(i7).a.b.b.b);
        }
        j1cVar.k(i, true);
        if (j1cVar.e == 0) {
            i3 = z0cVar2.i(i);
            if (j1cVar.y) {
                i3 = Math.max(i3, View.MeasureSpec.getSize(i));
                z0cVar2.v.a = i3;
                z0cVar2.w.a = -i3;
                z0cVar2.q = false;
                z0cVar2.g();
            }
            j1cVar.k(i, false);
            i4 = z0cVar.i(i2);
        } else {
            int i8 = z0cVar.i(i2);
            j1cVar.k(i, false);
            i3 = z0cVar2.i(i);
            i4 = i8;
        }
        int max = Math.max(i4, j1cVar.getSuggestedMinimumHeight());
        j1cVar.setMeasuredDimension(i3, max);
        z0cVar2.v.a = i3;
        z0cVar2.w.a = -i3;
        z0cVar2.q = false;
        z0cVar2.g();
        z0cVar.v.a = max;
        z0cVar.w.a = -max;
        z0cVar.q = false;
        z0cVar.g();
        int[] g = z0cVar2.g();
        int[] g2 = z0cVar.g();
        int[] copyOf = Arrays.copyOf(g2, g2.length);
        ArrayList arrayList = j1cVar.N;
        arrayList.clear();
        int i9 = g[g.length - 1];
        int childCount2 = j1cVar.getChildCount();
        int i10 = 0;
        while (i10 < childCount2) {
            int i11 = i10;
            c1c e = j1cVar.e(i11);
            e1c e1cVar = e.a;
            g1c g1cVar = e1cVar.b;
            g1c g1cVar2 = e1cVar.a;
            d1c d1cVar = g1cVar.b;
            d1c d1cVar2 = g1cVar2.b;
            int i12 = childCount2;
            int i13 = g[d1cVar.a];
            int i14 = g2[d1cVar2.a];
            int i15 = g[d1cVar.b];
            int i16 = g2[d1cVar2.b];
            int i17 = i15 - i13;
            int i18 = i16 - i14;
            int i19 = e.k;
            z0c z0cVar3 = z0cVar;
            int i20 = e.l;
            v0c a = g1cVar.a(true);
            v0c a2 = g1cVar2.a(false);
            e29 f = z0cVar2.f();
            a1c a1cVar = (a1c) ((Object[]) f.d)[((int[]) f.b)[i11]];
            e29 f2 = z0cVar3.f();
            z0c z0cVar4 = z0cVar2;
            a1c a1cVar2 = (a1c) ((Object[]) f2.d)[((int[]) f2.b)[i11]];
            int b = a.b(e, i17 - a1cVar.d(true));
            int b2 = a2.b(e, i18 - a1cVar2.d(true));
            int f3 = j1cVar.f(e, true, true);
            int f4 = j1cVar.f(e, false, true);
            int f5 = j1cVar.f(e, true, false);
            int i21 = f3 + f5;
            int f6 = f4 + j1cVar.f(e, false, false);
            int a3 = a1cVar.a(j1cVar, e, a, i19 + i21, true);
            j1cVar = this;
            int a4 = a1cVar2.a(j1cVar, e, a2, i20 + f6, false);
            int c = a.c(i19, i17 - i21);
            int c2 = a2.c(i20, i18 - f6);
            int i22 = i13 + b + a3;
            int i23 = !j1cVar.M ? f3 + i22 : ((i9 - c) - f5) - i22;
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
                    d1c d1cVar3 = e.a.a.b;
                    if (d1cVar3.b - d1cVar3.a <= 1) {
                        ArrayList arrayList2 = j1cVar.O;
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
            z0cVar = z0cVar3;
            childCount2 = i12;
            z0cVar2 = z0cVar4;
        }
        int size2 = arrayList.size();
        int i27 = 0;
        while (i27 < size2) {
            c1c c1cVar = (c1c) arrayList.get(i27);
            int i28 = c1cVar.l;
            int i29 = c1cVar.d;
            int i30 = i28 - c1cVar.m;
            ArrayList arrayList3 = j1cVar.U;
            int size3 = arrayList3.size();
            for (int i31 = i29 + 1; i31 < size3; i31++) {
                c1c c1cVar2 = (c1c) arrayList3.get(i31);
                if (c1cVar.a.a.b.a != c1cVar2.a.a.b.a) {
                    break;
                }
                int i32 = c1cVar.m;
                int i33 = c1cVar2.m;
                if (i32 < i33) {
                    z = true;
                    break;
                }
                int i34 = c1cVar2.l - i33;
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
                    c1c c1cVar3 = (c1c) arrayList3.get(i35);
                    if (c1cVar.a.a.b.a != c1cVar3.a.a.b.a) {
                        break;
                    }
                    int i36 = c1cVar.m;
                    int i37 = c1cVar3.m;
                    if (i36 < i37) {
                        z = true;
                        break;
                    }
                    int i38 = c1cVar3.l - i37;
                    if (i38 > 0) {
                        i30 = Math.min(i30, i38);
                    }
                    i35--;
                }
            }
            if (!z) {
                c1cVar.l = c1cVar.m;
                c1cVar.g();
                max -= i30;
                int i39 = c1cVar.a.a.b.a;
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
                    c1c c1cVar4 = (c1c) arrayList3.get(i42);
                    if (c1cVar == c1cVar4) {
                        i5 = i42;
                    } else {
                        int i43 = c1cVar.a.a.b.a;
                        int i44 = c1cVar4.a.a.b.a;
                        if (i43 == i44) {
                            if (c1cVar4.m != c1cVar4.l) {
                                arrayList.remove(c1cVar4);
                                if (c1cVar4.d < i29) {
                                    i41--;
                                }
                                i40--;
                            }
                            int i45 = c1cVar4.l - i30;
                            c1cVar4.l = i45;
                            i5 = i42;
                            c1cVar4.d(c1cVar4.k, i45, true);
                        } else {
                            i5 = i42;
                            if (i43 < i44) {
                                c1cVar4.q -= i30;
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
        int childCount3 = j1cVar.getChildCount();
        for (int i46 = 0; i46 < childCount3; i46++) {
            c1c e2 = j1cVar.e(i46);
            j1cVar.T.k(e2.b, e2.c());
            e2.n = e2.p;
            e2.o = e2.k;
        }
        j1cVar.H = i9;
        j1cVar.I = max;
        j1cVar.J = copyOf;
        j1cVar.setMeasuredDimension(i9, max);
    }

    @Override // android.view.View
    public final void requestLayout() {
        z0c z0cVar;
        super.requestLayout();
        z0c z0cVar2 = this.c;
        if (z0cVar2 == null || (z0cVar = this.d) == null) {
            return;
        }
        z0cVar2.l();
        z0cVar.l();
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
        z0c z0cVar = this.c;
        z0cVar.u = z;
        z0cVar.k();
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
            c1c e = e(i3);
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
                c1c e2 = e(i9);
                b1c b1cVar = e2.b;
                int b = b1cVar != null ? b1cVar.b() : 0;
                if (b > 0) {
                    d1c d1cVar = e2.a.a.b;
                    int max = Math.max(0, d1cVar.a);
                    int min = Math.min(i6, d1cVar.b);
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
                c1c e3 = e(i16);
                d1c d1cVar2 = e3.a.a.b;
                int max3 = Math.max(0, Math.min(i6, d1cVar2.a));
                int max4 = Math.max(max3, Math.min(i6, d1cVar2.b));
                int i17 = iArr4[max3];
                int i18 = iArr4[max4];
                e3.q = i17;
                e3.l = Math.max(0, i18 - i17);
                if (e3.c != null) {
                    e3.g();
                }
                this.T.k(e3.b, e3.c());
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
        z0c z0cVar = this.d;
        z0cVar.u = z;
        z0cVar.k();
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
