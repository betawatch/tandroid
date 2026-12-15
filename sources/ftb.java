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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ftb extends View {
    public static final rsb U = new rsb(0);
    public static final rsb V = new rsb(1);
    public static final rsb W = new rsb(3);
    public static final rsb a0 = new rsb(4);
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
    public final etb Q;
    public final ArrayList R;
    public boolean S;
    public final dtb T;
    public final hwb a;
    public int b;
    public final vsb c;
    public final vsb d;
    public int e;
    public boolean f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public ftb(Context context, etb etbVar, hwb hwbVar) {
        super(context);
        this.c = new vsb(this, true);
        this.d = new vsb(this, false);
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
        this.a = hwbVar;
        setRowCount(TLObject.FLAG_31);
        setColumnCount(TLObject.FLAG_31);
        setOrientation(0);
        setUseDefaultMargins(false);
        setAlignmentMode(1);
        setRowOrderPreserved(true);
        setColumnOrderPreserved(true);
        this.Q = etbVar;
        dtb dtbVar = new dtb(this, this);
        this.T = dtbVar;
        trc.l(this, dtbVar);
    }

    public static void h(String str) {
        throw new IllegalArgumentException(str.concat(". "));
    }

    public static void l(atb atbVar, int i, int i2, int i3, int i4) {
        zsb zsbVar = new zsb(i, i2 + i);
        ctb ctbVar = atbVar.a;
        atbVar.a = new ctb(ctbVar.a, zsbVar, ctbVar.c, ctbVar.d);
        zsb zsbVar2 = new zsb(i3, i4 + i3);
        ctb ctbVar2 = atbVar.b;
        atbVar.b = new ctb(ctbVar2.a, zsbVar2, ctbVar2.c, ctbVar2.d);
    }

    public final void b(int i, int i2, int i3, int i4) {
        ArrayList arrayList = this.R;
        ysb ysbVar = new ysb(this, arrayList.size());
        atb atbVar = new atb();
        zsb zsbVar = new zsb(i2, i4 + i2);
        rsb rsbVar = a0;
        atbVar.a = new ctb(false, zsbVar, rsbVar, 0.0f);
        atbVar.b = new ctb(false, new zsb(i, i3 + i), rsbVar, 0.0f);
        ysbVar.a = atbVar;
        ysbVar.j = i2;
        arrayList.add(ysbVar);
        i();
    }

    public final void c(TL_iv.pageTableCell pagetablecell, int i, int i2, int i3) {
        if (i3 == 0) {
            i3 = 1;
        }
        ArrayList arrayList = this.R;
        ysb ysbVar = new ysb(this, arrayList.size());
        ysbVar.c = pagetablecell;
        atb atbVar = new atb();
        int i4 = pagetablecell.rowspan;
        if (i4 == 0) {
            i4 = 1;
        }
        zsb zsbVar = new zsb(i2, i4 + i2);
        rsb rsbVar = a0;
        atbVar.a = new ctb(false, zsbVar, rsbVar, 0.0f);
        atbVar.b = new ctb(false, new zsb(i, i3 + i), rsbVar, 1.0f);
        ysbVar.a = atbVar;
        ysbVar.j = i2;
        arrayList.add(ysbVar);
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
            atb atbVar = e(i7).a;
            ctb ctbVar = z ? atbVar.a : atbVar.b;
            zsb zsbVar = ctbVar.b;
            boolean z2 = ctbVar.a;
            int a = zsbVar.a();
            if (a <= 0 || a > 1024) {
                h("Table row or column span out of bounds");
                throw null;
            }
            if (z2) {
                i5 = zsbVar.a;
            }
            ctb ctbVar2 = z ? atbVar.b : atbVar.a;
            zsb zsbVar2 = ctbVar2.b;
            int a2 = zsbVar2.a();
            int i8 = zsbVar2.a;
            if (a2 > 0) {
                th = null;
                if (zsbVar2.a() <= 1024) {
                    boolean z3 = ctbVar2.a;
                    int a3 = zsbVar2.a();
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
                        l(atbVar, i5, a, i6, a3);
                    } else {
                        l(atbVar, i6, a3, i5, a);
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
        dtb dtbVar = this.T;
        if (dtbVar == null || !dtbVar.f(motionEvent)) {
            return super.dispatchHoverEvent(motionEvent);
        }
        return true;
    }

    public final ysb e(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.R;
        if (i < arrayList.size()) {
            return (ysb) arrayList.get(i);
        }
        return null;
    }

    public final int f(ysb ysbVar, boolean z, boolean z2) {
        int[] iArr;
        if (this.h == 1) {
            return g(ysbVar, z, z2);
        }
        vsb vsbVar = z ? this.c : this.d;
        if (z2) {
            if (vsbVar.j == null) {
                vsbVar.j = new int[vsbVar.e() + 1];
            }
            if (!vsbVar.k) {
                vsbVar.b(true);
                vsbVar.k = true;
            }
            iArr = vsbVar.j;
        } else {
            if (vsbVar.l == null) {
                vsbVar.l = new int[vsbVar.e() + 1];
            }
            if (!vsbVar.m) {
                vsbVar.b(false);
                vsbVar.m = true;
            }
            iArr = vsbVar.l;
        }
        atb atbVar = ysbVar.a;
        zsb zsbVar = (z ? atbVar.b : atbVar.a).b;
        return iArr[z2 ? zsbVar.a : zsbVar.b];
    }

    public final int g(ysb ysbVar, boolean z, boolean z2) {
        ctb ctbVar;
        vsb vsbVar;
        atb atbVar = ysbVar.a;
        int i = z ? z2 ? ((ViewGroup.MarginLayoutParams) atbVar).leftMargin : ((ViewGroup.MarginLayoutParams) atbVar).rightMargin : z2 ? ((ViewGroup.MarginLayoutParams) atbVar).topMargin : ((ViewGroup.MarginLayoutParams) atbVar).bottomMargin;
        if (i != Integer.MIN_VALUE) {
            return i;
        }
        if (!this.f) {
            return 0;
        }
        if (z) {
            ctbVar = atbVar.b;
            vsbVar = this.c;
        } else {
            ctbVar = atbVar.a;
            vsbVar = this.d;
        }
        zsb zsbVar = ctbVar.b;
        if ((z && this.J) != z2) {
            return 0;
        }
        vsbVar.e();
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
        vsb vsbVar = this.c;
        vsbVar.k();
        vsb vsbVar2 = this.d;
        vsbVar2.k();
        if (vsbVar == null || vsbVar2 == null) {
            return;
        }
        vsbVar.l();
        vsbVar2.l();
    }

    public final void j(ysb ysbVar, int i, int i2, boolean z) {
        ysbVar.d(f(ysbVar, true, false) + f(ysbVar, true, true) + i, f(ysbVar, false, false) + f(ysbVar, false, true) + i2, z);
    }

    public final void k(int i, boolean z) {
        int i2;
        int i3;
        TextPaint textPaint;
        CharSequence charSequence;
        psb b;
        etb etbVar = this.Q;
        int i4 = 0;
        if (!z || !this.S || this.e != 0) {
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                ysb e = e(i5);
                atb atbVar = e.a;
                if (z) {
                    float size = View.MeasureSpec.getSize(i);
                    e.e(etbVar.c(e.c, this.b == 2 ? ((int) (size / 2.0f)) - (this.w << 2) : (int) (size / 1.5f)));
                    if (e.b != null) {
                        ((ViewGroup.MarginLayoutParams) atbVar).height = Math.max(this.x, e.f + this.r + this.s);
                        int b2 = e.b.b();
                        i2 = b2 > 0 ? ((ViewGroup.MarginLayoutParams) atbVar).height * b2 : e.e + (this.w << 1);
                        ((ViewGroup.MarginLayoutParams) atbVar).width = i2;
                    } else {
                        ((ViewGroup.MarginLayoutParams) atbVar).width = 0;
                        ((ViewGroup.MarginLayoutParams) atbVar).height = 0;
                        i2 = 0;
                    }
                    j(e, i2, ((ViewGroup.MarginLayoutParams) atbVar).height, true);
                } else {
                    boolean z2 = this.e == 0;
                    ctb ctbVar = z2 ? atbVar.b : atbVar.a;
                    ctb ctbVar2 = ctb.e;
                    if (ctbVar.a(z2) == a0) {
                        zsb zsbVar = ctbVar.b;
                        int[] g = (z2 ? this.c : this.d).g();
                        int f = (g[zsbVar.b] - g[zsbVar.a]) - (f(e, z2, false) + f(e, z2, true));
                        if (z2) {
                            xsb xsbVar = e.b;
                            int b3 = xsbVar != null ? xsbVar.b() : 0;
                            if (b3 > 0) {
                                int max = Math.max(1, Math.round(f / b3));
                                ((ViewGroup.MarginLayoutParams) atbVar).height = max;
                                e.m = max;
                            }
                            j(e, f, ((ViewGroup.MarginLayoutParams) atbVar).height, false);
                        } else {
                            j(e, ((ViewGroup.MarginLayoutParams) atbVar).width, f, false);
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
        psb[] psbVarArr = new psb[childCount2];
        int i7 = 0;
        while (i7 < childCount2) {
            ysb e2 = e(i7);
            atb atbVar2 = e2.a;
            zsb zsbVar2 = atbVar2.b.b;
            e2.e(etbVar.c(e2.c, max2));
            if (e2.b == null) {
                ((ViewGroup.MarginLayoutParams) atbVar2).width = i4;
                ((ViewGroup.MarginLayoutParams) atbVar2).height = i4;
                j(e2, i4, i4, true);
            } else {
                ((ViewGroup.MarginLayoutParams) atbVar2).height = Math.max(this.x, e2.f + this.r + this.s);
                int b4 = e2.b.b();
                if (b4 > 0) {
                    int i8 = zsbVar2.a;
                    int a = zsbVar2.a();
                    int i9 = ((ViewGroup.MarginLayoutParams) atbVar2).height * b4;
                    b = new psb();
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
                    b = dbf.b(charSequence, textPaint, zsbVar2.a, zsbVar2.a(), i6, max2, e2.e);
                }
                psbVarArr[i7] = b;
                arrayList.add(b);
            }
            i7++;
            i4 = 0;
        }
        int[] a3 = dbf.a(this.b, size2, 0, arrayList);
        for (int i10 = 0; i10 < childCount2; i10++) {
            ysb e3 = e(i10);
            psb psbVar = psbVarArr[i10];
            if (psbVar != null) {
                atb atbVar3 = e3.a;
                if (e3.b.b() > 0) {
                    i3 = psbVar.e;
                    ((ViewGroup.MarginLayoutParams) atbVar3).width = i3;
                } else {
                    zsb zsbVar3 = atbVar3.b.b;
                    int i11 = 0;
                    for (int max4 = Math.max(0, zsbVar3.a); max4 < Math.min(this.b, zsbVar3.b); max4++) {
                        i11 += a3[max4];
                    }
                    int max5 = Math.max(1, i11 - i6);
                    if (e3.e > max5) {
                        e3.e(etbVar.c(e3.c, max5));
                        ((ViewGroup.MarginLayoutParams) atbVar3).height = Math.max(this.x, e3.f + this.r + this.s);
                    }
                    i3 = e3.e + i6;
                    ((ViewGroup.MarginLayoutParams) atbVar3).width = i3;
                }
                j(e3, i3, ((ViewGroup.MarginLayoutParams) atbVar3).height, true);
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
        ftb ftbVar = this;
        ftbVar.d();
        vsb vsbVar = ftbVar.d;
        vsb vsbVar2 = ftbVar.c;
        if (vsbVar2 != null && vsbVar != null) {
            vsbVar2.l();
            vsbVar.l();
        }
        ftbVar.b = 0;
        int childCount = ftbVar.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            ftbVar.b = Math.max(ftbVar.b, ftbVar.e(i7).a.b.b.b);
        }
        ftbVar.k(i, true);
        if (ftbVar.e == 0) {
            i3 = vsbVar2.i(i);
            if (ftbVar.y) {
                i3 = Math.max(i3, View.MeasureSpec.getSize(i));
                vsbVar2.v.a = i3;
                vsbVar2.w.a = -i3;
                vsbVar2.q = false;
                vsbVar2.g();
            }
            ftbVar.k(i, false);
            i4 = vsbVar.i(i2);
        } else {
            int i8 = vsbVar.i(i2);
            ftbVar.k(i, false);
            i3 = vsbVar2.i(i);
            i4 = i8;
        }
        int max = Math.max(i4, ftbVar.getSuggestedMinimumHeight());
        ftbVar.setMeasuredDimension(i3, max);
        vsbVar2.v.a = i3;
        vsbVar2.w.a = -i3;
        vsbVar2.q = false;
        vsbVar2.g();
        vsbVar.v.a = max;
        vsbVar.w.a = -max;
        vsbVar.q = false;
        vsbVar.g();
        int[] g = vsbVar2.g();
        int[] g2 = vsbVar.g();
        int[] copyOf = Arrays.copyOf(g2, g2.length);
        ArrayList arrayList = ftbVar.K;
        arrayList.clear();
        int i9 = g[g.length - 1];
        int childCount2 = ftbVar.getChildCount();
        int i10 = 0;
        while (i10 < childCount2) {
            int i11 = i10;
            ysb e = ftbVar.e(i11);
            atb atbVar = e.a;
            ctb ctbVar = atbVar.b;
            ctb ctbVar2 = atbVar.a;
            zsb zsbVar = ctbVar.b;
            zsb zsbVar2 = ctbVar2.b;
            int i12 = childCount2;
            int i13 = g[zsbVar.a];
            int i14 = g2[zsbVar2.a];
            int i15 = g[zsbVar.b];
            int i16 = g2[zsbVar2.b];
            int i17 = i15 - i13;
            int i18 = i16 - i14;
            int i19 = e.k;
            vsb vsbVar3 = vsbVar;
            int i20 = e.l;
            rsb a = ctbVar.a(true);
            rsb a2 = ctbVar2.a(false);
            cn9 f = vsbVar2.f();
            wsb wsbVar = (wsb) ((Object[]) f.d)[((int[]) f.b)[i11]];
            cn9 f2 = vsbVar3.f();
            vsb vsbVar4 = vsbVar2;
            wsb wsbVar2 = (wsb) ((Object[]) f2.d)[((int[]) f2.b)[i11]];
            int b = a.b(e, i17 - wsbVar.d(true));
            int b2 = a2.b(e, i18 - wsbVar2.d(true));
            int f3 = ftbVar.f(e, true, true);
            int f4 = ftbVar.f(e, false, true);
            int f5 = ftbVar.f(e, true, false);
            int i21 = f3 + f5;
            int f6 = f4 + ftbVar.f(e, false, false);
            int a3 = wsbVar.a(ftbVar, e, a, i19 + i21, true);
            ftbVar = this;
            int a4 = wsbVar2.a(ftbVar, e, a2, i20 + f6, false);
            int c = a.c(i19, i17 - i21);
            int c2 = a2.c(i20, i18 - f6);
            int i22 = i13 + b + a3;
            int i23 = !ftbVar.J ? f3 + i22 : ((i9 - c) - f5) - i22;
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
                    zsb zsbVar3 = e.a.a.b;
                    if (zsbVar3.b - zsbVar3.a <= 1) {
                        ArrayList arrayList2 = ftbVar.L;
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
            vsbVar = vsbVar3;
            childCount2 = i12;
            vsbVar2 = vsbVar4;
        }
        int size2 = arrayList.size();
        int i27 = 0;
        while (i27 < size2) {
            ysb ysbVar = (ysb) arrayList.get(i27);
            int i28 = ysbVar.l;
            int i29 = ysbVar.d;
            int i30 = i28 - ysbVar.m;
            ArrayList arrayList3 = ftbVar.R;
            int size3 = arrayList3.size();
            for (int i31 = i29 + 1; i31 < size3; i31++) {
                ysb ysbVar2 = (ysb) arrayList3.get(i31);
                if (ysbVar.a.a.b.a != ysbVar2.a.a.b.a) {
                    break;
                }
                int i32 = ysbVar.m;
                int i33 = ysbVar2.m;
                if (i32 < i33) {
                    z = true;
                    break;
                }
                int i34 = ysbVar2.l - i33;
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
                    ysb ysbVar3 = (ysb) arrayList3.get(i35);
                    if (ysbVar.a.a.b.a != ysbVar3.a.a.b.a) {
                        break;
                    }
                    int i36 = ysbVar.m;
                    int i37 = ysbVar3.m;
                    if (i36 < i37) {
                        z = true;
                        break;
                    }
                    int i38 = ysbVar3.l - i37;
                    if (i38 > 0) {
                        i30 = Math.min(i30, i38);
                    }
                    i35--;
                }
            }
            if (!z) {
                ysbVar.l = ysbVar.m;
                ysbVar.g();
                max -= i30;
                int i39 = ysbVar.a.a.b.a;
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
                    ysb ysbVar4 = (ysb) arrayList3.get(i42);
                    if (ysbVar == ysbVar4) {
                        i5 = i42;
                    } else {
                        int i43 = ysbVar.a.a.b.a;
                        int i44 = ysbVar4.a.a.b.a;
                        if (i43 == i44) {
                            if (ysbVar4.m != ysbVar4.l) {
                                arrayList.remove(ysbVar4);
                                if (ysbVar4.d < i29) {
                                    i41--;
                                }
                                i40--;
                            }
                            int i45 = ysbVar4.l - i30;
                            ysbVar4.l = i45;
                            i5 = i42;
                            ysbVar4.d(ysbVar4.k, i45, true);
                        } else {
                            i5 = i42;
                            if (i43 < i44) {
                                ysbVar4.q -= i30;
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
        int childCount3 = ftbVar.getChildCount();
        for (int i46 = 0; i46 < childCount3; i46++) {
            ysb e2 = ftbVar.e(i46);
            ftbVar.Q.k(e2.b, e2.c());
            e2.n = e2.p;
            e2.o = e2.k;
        }
        ftbVar.E = i9;
        ftbVar.F = max;
        ftbVar.G = copyOf;
        ftbVar.setMeasuredDimension(i9, max);
    }

    @Override // android.view.View
    public final void requestLayout() {
        vsb vsbVar;
        super.requestLayout();
        vsb vsbVar2 = this.c;
        if (vsbVar2 == null || (vsbVar = this.d) == null) {
            return;
        }
        vsbVar2.l();
        vsbVar.l();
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
        vsb vsbVar = this.c;
        vsbVar.u = z;
        vsbVar.k();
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
            ysb e = e(i3);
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
                ysb e2 = e(i9);
                xsb xsbVar = e2.b;
                int b = xsbVar != null ? xsbVar.b() : 0;
                if (b > 0) {
                    zsb zsbVar = e2.a.a.b;
                    int max = Math.max(0, zsbVar.a);
                    int min = Math.min(i6, zsbVar.b);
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
                ysb e3 = e(i16);
                zsb zsbVar2 = e3.a.a.b;
                int max3 = Math.max(0, Math.min(i6, zsbVar2.a));
                int max4 = Math.max(max3, Math.min(i6, zsbVar2.b));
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
        vsb vsbVar = this.d;
        vsbVar.u = z;
        vsbVar.k();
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
