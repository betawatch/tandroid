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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class e2c extends View {
    public static final q1c a0 = new q1c(0);
    public static final q1c b0 = new q1c(1);
    public static final q1c c0 = new q1c(3);
    public static final q1c d0 = new q1c(4);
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
    public final d2c T;
    public final ArrayList U;
    public boolean V;
    public final c2c W;
    public final f5c a;
    public int b;
    public final u1c c;
    public final u1c d;
    public int e;
    public boolean f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public e2c(Context context, d2c d2cVar, f5c f5cVar) {
        super(context);
        this.c = new u1c(this, true);
        this.d = new u1c(this, false);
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
        this.a = f5cVar;
        setRowCount(TLObject.FLAG_31);
        setColumnCount(TLObject.FLAG_31);
        setOrientation(0);
        setUseDefaultMargins(false);
        setAlignmentMode(1);
        setRowOrderPreserved(true);
        setColumnOrderPreserved(true);
        this.T = d2cVar;
        c2c c2cVar = new c2c(this, this);
        this.W = c2cVar;
        b3d.l(this, c2cVar);
    }

    public static void h(String str) {
        throw new IllegalArgumentException(str.concat(". "));
    }

    public static void l(z1c z1cVar, int i, int i2, int i3, int i4) {
        y1c y1cVar = new y1c(i, i2 + i);
        b2c b2cVar = z1cVar.a;
        z1cVar.a = new b2c(b2cVar.a, y1cVar, b2cVar.c, b2cVar.d);
        y1c y1cVar2 = new y1c(i3, i4 + i3);
        b2c b2cVar2 = z1cVar.b;
        z1cVar.b = new b2c(b2cVar2.a, y1cVar2, b2cVar2.c, b2cVar2.d);
    }

    public final void b(int i, int i2, int i3, int i4) {
        ArrayList arrayList = this.U;
        x1c x1cVar = new x1c(this, arrayList.size());
        z1c z1cVar = new z1c();
        y1c y1cVar = new y1c(i2, i4 + i2);
        q1c q1cVar = d0;
        z1cVar.a = new b2c(false, y1cVar, q1cVar, 0.0f);
        z1cVar.b = new b2c(false, new y1c(i, i3 + i), q1cVar, 0.0f);
        x1cVar.a = z1cVar;
        x1cVar.j = i2;
        arrayList.add(x1cVar);
        i();
    }

    public final void c(TL_iv.pageTableCell pagetablecell, int i, int i2, int i3) {
        if (i3 == 0) {
            i3 = 1;
        }
        ArrayList arrayList = this.U;
        x1c x1cVar = new x1c(this, arrayList.size());
        x1cVar.c = pagetablecell;
        z1c z1cVar = new z1c();
        int i4 = pagetablecell.rowspan;
        if (i4 == 0) {
            i4 = 1;
        }
        y1c y1cVar = new y1c(i2, i4 + i2);
        q1c q1cVar = d0;
        z1cVar.a = new b2c(false, y1cVar, q1cVar, 0.0f);
        z1cVar.b = new b2c(false, new y1c(i, i3 + i), q1cVar, 1.0f);
        x1cVar.a = z1cVar;
        x1cVar.j = i2;
        arrayList.add(x1cVar);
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
            z1c z1cVar = e(i7).a;
            b2c b2cVar = z ? z1cVar.a : z1cVar.b;
            y1c y1cVar = b2cVar.b;
            boolean z2 = b2cVar.a;
            int a = y1cVar.a();
            if (a <= 0 || a > 1024) {
                h("Table row or column span out of bounds");
                throw null;
            }
            if (z2) {
                i5 = y1cVar.a;
            }
            b2c b2cVar2 = z ? z1cVar.b : z1cVar.a;
            y1c y1cVar2 = b2cVar2.b;
            int a2 = y1cVar2.a();
            int i8 = y1cVar2.a;
            if (a2 > 0) {
                th = null;
                if (y1cVar2.a() <= 1024) {
                    boolean z3 = b2cVar2.a;
                    int a3 = y1cVar2.a();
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
                        l(z1cVar, i5, a, i6, a3);
                    } else {
                        l(z1cVar, i6, a3, i5, a);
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
        c2c c2cVar = this.W;
        if (c2cVar == null || !c2cVar.f(motionEvent)) {
            return super.dispatchHoverEvent(motionEvent);
        }
        return true;
    }

    public final x1c e(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.U;
        if (i < arrayList.size()) {
            return (x1c) arrayList.get(i);
        }
        return null;
    }

    public final int f(x1c x1cVar, boolean z, boolean z2) {
        int[] iArr;
        if (this.h == 1) {
            return g(x1cVar, z, z2);
        }
        u1c u1cVar = z ? this.c : this.d;
        if (z2) {
            if (u1cVar.j == null) {
                u1cVar.j = new int[u1cVar.e() + 1];
            }
            if (!u1cVar.k) {
                u1cVar.b(true);
                u1cVar.k = true;
            }
            iArr = u1cVar.j;
        } else {
            if (u1cVar.l == null) {
                u1cVar.l = new int[u1cVar.e() + 1];
            }
            if (!u1cVar.m) {
                u1cVar.b(false);
                u1cVar.m = true;
            }
            iArr = u1cVar.l;
        }
        z1c z1cVar = x1cVar.a;
        y1c y1cVar = (z ? z1cVar.b : z1cVar.a).b;
        return iArr[z2 ? y1cVar.a : y1cVar.b];
    }

    public final int g(x1c x1cVar, boolean z, boolean z2) {
        b2c b2cVar;
        u1c u1cVar;
        z1c z1cVar = x1cVar.a;
        int i = z ? z2 ? ((ViewGroup.MarginLayoutParams) z1cVar).leftMargin : ((ViewGroup.MarginLayoutParams) z1cVar).rightMargin : z2 ? ((ViewGroup.MarginLayoutParams) z1cVar).topMargin : ((ViewGroup.MarginLayoutParams) z1cVar).bottomMargin;
        if (i != Integer.MIN_VALUE) {
            return i;
        }
        if (!this.f) {
            return 0;
        }
        if (z) {
            b2cVar = z1cVar.b;
            u1cVar = this.c;
        } else {
            b2cVar = z1cVar.a;
            u1cVar = this.d;
        }
        y1c y1cVar = b2cVar.b;
        if ((z && this.M) != z2) {
            return 0;
        }
        u1cVar.e();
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
        u1c u1cVar = this.c;
        u1cVar.k();
        u1c u1cVar2 = this.d;
        u1cVar2.k();
        if (u1cVar == null || u1cVar2 == null) {
            return;
        }
        u1cVar.l();
        u1cVar2.l();
    }

    public final void j(x1c x1cVar, int i, int i2, boolean z) {
        x1cVar.d(f(x1cVar, true, false) + f(x1cVar, true, true) + i, f(x1cVar, false, false) + f(x1cVar, false, true) + i2, z);
    }

    public final void k(int i, boolean z) {
        int i2;
        int i3;
        TextPaint textPaint;
        CharSequence charSequence;
        o1c b;
        d2c d2cVar = this.T;
        int i4 = 0;
        if (!z || !this.V || this.e != 0) {
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                x1c e = e(i5);
                z1c z1cVar = e.a;
                if (z) {
                    float size = View.MeasureSpec.getSize(i);
                    e.e(d2cVar.c(e.c, this.b == 2 ? ((int) (size / 2.0f)) - (this.w << 2) : (int) (size / 1.5f)));
                    if (e.b != null) {
                        ((ViewGroup.MarginLayoutParams) z1cVar).height = Math.max(this.x, e.f + this.r + this.s);
                        int b2 = e.b.b();
                        i2 = b2 > 0 ? ((ViewGroup.MarginLayoutParams) z1cVar).height * b2 : e.e + (this.w << 1);
                        ((ViewGroup.MarginLayoutParams) z1cVar).width = i2;
                    } else {
                        ((ViewGroup.MarginLayoutParams) z1cVar).width = 0;
                        ((ViewGroup.MarginLayoutParams) z1cVar).height = 0;
                        i2 = 0;
                    }
                    j(e, i2, ((ViewGroup.MarginLayoutParams) z1cVar).height, true);
                } else {
                    boolean z2 = this.e == 0;
                    b2c b2cVar = z2 ? z1cVar.b : z1cVar.a;
                    b2c b2cVar2 = b2c.e;
                    if (b2cVar.a(z2) == d0) {
                        y1c y1cVar = b2cVar.b;
                        int[] g = (z2 ? this.c : this.d).g();
                        int f = (g[y1cVar.b] - g[y1cVar.a]) - (f(e, z2, false) + f(e, z2, true));
                        if (z2) {
                            w1c w1cVar = e.b;
                            int b3 = w1cVar != null ? w1cVar.b() : 0;
                            if (b3 > 0) {
                                int e2 = hd9.e(f, b3, 1);
                                ((ViewGroup.MarginLayoutParams) z1cVar).height = e2;
                                e.m = e2;
                            }
                            j(e, f, ((ViewGroup.MarginLayoutParams) z1cVar).height, false);
                        } else {
                            j(e, ((ViewGroup.MarginLayoutParams) z1cVar).width, f, false);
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
        o1c[] o1cVarArr = new o1c[childCount2];
        int i7 = 0;
        while (i7 < childCount2) {
            x1c e3 = e(i7);
            z1c z1cVar2 = e3.a;
            y1c y1cVar2 = z1cVar2.b.b;
            e3.e(d2cVar.c(e3.c, max));
            if (e3.b == null) {
                ((ViewGroup.MarginLayoutParams) z1cVar2).width = i4;
                ((ViewGroup.MarginLayoutParams) z1cVar2).height = i4;
                j(e3, i4, i4, true);
            } else {
                ((ViewGroup.MarginLayoutParams) z1cVar2).height = Math.max(this.x, e3.f + this.r + this.s);
                int b4 = e3.b.b();
                if (b4 > 0) {
                    int i8 = y1cVar2.a;
                    int a = y1cVar2.a();
                    int i9 = ((ViewGroup.MarginLayoutParams) z1cVar2).height * b4;
                    b = new o1c();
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
                    b = bnf.b(charSequence, textPaint, y1cVar2.a, y1cVar2.a(), i6, max, e3.e);
                }
                o1cVarArr[i7] = b;
                arrayList.add(b);
            }
            i7++;
            i4 = 0;
        }
        int[] a3 = bnf.a(this.b, size2, 0, arrayList);
        for (int i10 = 0; i10 < childCount2; i10++) {
            x1c e4 = e(i10);
            o1c o1cVar = o1cVarArr[i10];
            if (o1cVar != null) {
                z1c z1cVar3 = e4.a;
                if (e4.b.b() > 0) {
                    i3 = o1cVar.e;
                    ((ViewGroup.MarginLayoutParams) z1cVar3).width = i3;
                } else {
                    y1c y1cVar3 = z1cVar3.b.b;
                    int i11 = 0;
                    for (int max3 = Math.max(0, y1cVar3.a); max3 < Math.min(this.b, y1cVar3.b); max3++) {
                        i11 += a3[max3];
                    }
                    int max4 = Math.max(1, i11 - i6);
                    if (e4.e > max4) {
                        e4.e(d2cVar.c(e4.c, max4));
                        ((ViewGroup.MarginLayoutParams) z1cVar3).height = Math.max(this.x, e4.f + this.r + this.s);
                    }
                    i3 = e4.e + i6;
                    ((ViewGroup.MarginLayoutParams) z1cVar3).width = i3;
                }
                j(e4, i3, ((ViewGroup.MarginLayoutParams) z1cVar3).height, true);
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
        e2c e2cVar = this;
        e2cVar.d();
        u1c u1cVar = e2cVar.d;
        u1c u1cVar2 = e2cVar.c;
        if (u1cVar2 != null && u1cVar != null) {
            u1cVar2.l();
            u1cVar.l();
        }
        e2cVar.b = 0;
        int childCount = e2cVar.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            e2cVar.b = Math.max(e2cVar.b, e2cVar.e(i7).a.b.b.b);
        }
        e2cVar.k(i, true);
        if (e2cVar.e == 0) {
            i3 = u1cVar2.i(i);
            if (e2cVar.y) {
                i3 = Math.max(i3, View.MeasureSpec.getSize(i));
                u1cVar2.v.a = i3;
                u1cVar2.w.a = -i3;
                u1cVar2.q = false;
                u1cVar2.g();
            }
            e2cVar.k(i, false);
            i4 = u1cVar.i(i2);
        } else {
            int i8 = u1cVar.i(i2);
            e2cVar.k(i, false);
            i3 = u1cVar2.i(i);
            i4 = i8;
        }
        int max = Math.max(i4, e2cVar.getSuggestedMinimumHeight());
        e2cVar.setMeasuredDimension(i3, max);
        u1cVar2.v.a = i3;
        u1cVar2.w.a = -i3;
        u1cVar2.q = false;
        u1cVar2.g();
        u1cVar.v.a = max;
        u1cVar.w.a = -max;
        u1cVar.q = false;
        u1cVar.g();
        int[] g = u1cVar2.g();
        int[] g2 = u1cVar.g();
        int[] copyOf = Arrays.copyOf(g2, g2.length);
        ArrayList arrayList = e2cVar.N;
        arrayList.clear();
        int i9 = g[g.length - 1];
        int childCount2 = e2cVar.getChildCount();
        int i10 = 0;
        while (i10 < childCount2) {
            int i11 = i10;
            x1c e = e2cVar.e(i11);
            z1c z1cVar = e.a;
            b2c b2cVar = z1cVar.b;
            b2c b2cVar2 = z1cVar.a;
            y1c y1cVar = b2cVar.b;
            y1c y1cVar2 = b2cVar2.b;
            int i12 = childCount2;
            int i13 = g[y1cVar.a];
            int i14 = g2[y1cVar2.a];
            int i15 = g[y1cVar.b];
            int i16 = g2[y1cVar2.b];
            int i17 = i15 - i13;
            int i18 = i16 - i14;
            int i19 = e.k;
            u1c u1cVar3 = u1cVar;
            int i20 = e.l;
            q1c a = b2cVar.a(true);
            q1c a2 = b2cVar2.a(false);
            xg8 f = u1cVar2.f();
            v1c v1cVar = (v1c) ((Object[]) f.d)[((int[]) f.b)[i11]];
            xg8 f2 = u1cVar3.f();
            u1c u1cVar4 = u1cVar2;
            v1c v1cVar2 = (v1c) ((Object[]) f2.d)[((int[]) f2.b)[i11]];
            int b = a.b(e, i17 - v1cVar.d(true));
            int b2 = a2.b(e, i18 - v1cVar2.d(true));
            int f3 = e2cVar.f(e, true, true);
            int f4 = e2cVar.f(e, false, true);
            int f5 = e2cVar.f(e, true, false);
            int i21 = f3 + f5;
            int f6 = f4 + e2cVar.f(e, false, false);
            int a3 = v1cVar.a(e2cVar, e, a, i19 + i21, true);
            e2cVar = this;
            int a4 = v1cVar2.a(e2cVar, e, a2, i20 + f6, false);
            int c = a.c(i19, i17 - i21);
            int c2 = a2.c(i20, i18 - f6);
            int i22 = i13 + b + a3;
            int i23 = !e2cVar.M ? f3 + i22 : ((i9 - c) - f5) - i22;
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
                    y1c y1cVar3 = e.a.a.b;
                    if (y1cVar3.b - y1cVar3.a <= 1) {
                        ArrayList arrayList2 = e2cVar.O;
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
            u1cVar = u1cVar3;
            childCount2 = i12;
            u1cVar2 = u1cVar4;
        }
        int size2 = arrayList.size();
        int i27 = 0;
        while (i27 < size2) {
            x1c x1cVar = (x1c) arrayList.get(i27);
            int i28 = x1cVar.l;
            int i29 = x1cVar.d;
            int i30 = i28 - x1cVar.m;
            ArrayList arrayList3 = e2cVar.U;
            int size3 = arrayList3.size();
            for (int i31 = i29 + 1; i31 < size3; i31++) {
                x1c x1cVar2 = (x1c) arrayList3.get(i31);
                if (x1cVar.a.a.b.a != x1cVar2.a.a.b.a) {
                    break;
                }
                int i32 = x1cVar.m;
                int i33 = x1cVar2.m;
                if (i32 < i33) {
                    z = true;
                    break;
                }
                int i34 = x1cVar2.l - i33;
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
                    x1c x1cVar3 = (x1c) arrayList3.get(i35);
                    if (x1cVar.a.a.b.a != x1cVar3.a.a.b.a) {
                        break;
                    }
                    int i36 = x1cVar.m;
                    int i37 = x1cVar3.m;
                    if (i36 < i37) {
                        z = true;
                        break;
                    }
                    int i38 = x1cVar3.l - i37;
                    if (i38 > 0) {
                        i30 = Math.min(i30, i38);
                    }
                    i35--;
                }
            }
            if (!z) {
                x1cVar.l = x1cVar.m;
                x1cVar.g();
                max -= i30;
                int i39 = x1cVar.a.a.b.a;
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
                    x1c x1cVar4 = (x1c) arrayList3.get(i42);
                    if (x1cVar == x1cVar4) {
                        i5 = i42;
                    } else {
                        int i43 = x1cVar.a.a.b.a;
                        int i44 = x1cVar4.a.a.b.a;
                        if (i43 == i44) {
                            if (x1cVar4.m != x1cVar4.l) {
                                arrayList.remove(x1cVar4);
                                if (x1cVar4.d < i29) {
                                    i41--;
                                }
                                i40--;
                            }
                            int i45 = x1cVar4.l - i30;
                            x1cVar4.l = i45;
                            i5 = i42;
                            x1cVar4.d(x1cVar4.k, i45, true);
                        } else {
                            i5 = i42;
                            if (i43 < i44) {
                                x1cVar4.q -= i30;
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
        int childCount3 = e2cVar.getChildCount();
        for (int i46 = 0; i46 < childCount3; i46++) {
            x1c e2 = e2cVar.e(i46);
            e2cVar.T.j(e2.b, e2.c());
            e2.n = e2.p;
            e2.o = e2.k;
        }
        e2cVar.H = i9;
        e2cVar.I = max;
        e2cVar.J = copyOf;
        e2cVar.setMeasuredDimension(i9, max);
    }

    @Override // android.view.View
    public final void requestLayout() {
        u1c u1cVar;
        super.requestLayout();
        u1c u1cVar2 = this.c;
        if (u1cVar2 == null || (u1cVar = this.d) == null) {
            return;
        }
        u1cVar2.l();
        u1cVar.l();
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
        u1c u1cVar = this.c;
        u1cVar.u = z;
        u1cVar.k();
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
            x1c e = e(i3);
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
                x1c e2 = e(i9);
                w1c w1cVar = e2.b;
                int b = w1cVar != null ? w1cVar.b() : 0;
                if (b > 0) {
                    y1c y1cVar = e2.a.a.b;
                    int max = Math.max(0, y1cVar.a);
                    int min = Math.min(i6, y1cVar.b);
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
                x1c e3 = e(i16);
                y1c y1cVar2 = e3.a.a.b;
                int max3 = Math.max(0, Math.min(i6, y1cVar2.a));
                int max4 = Math.max(max3, Math.min(i6, y1cVar2.b));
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
        u1c u1cVar = this.d;
        u1cVar.u = z;
        u1cVar.k();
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
