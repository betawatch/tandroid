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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class gld extends View {
    public static final skd a0 = new skd(0);
    public static final skd b0 = new skd(1);
    public static final skd c0 = new skd(3);
    public static final skd d0 = new skd(4);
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
    public final fld T;
    public final ArrayList U;
    public boolean V;
    public final eld W;
    public final hod a;
    public int b;
    public final wkd c;
    public final wkd d;
    public int e;
    public boolean f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public gld(Context context, fld fldVar, hod hodVar) {
        super(context);
        this.c = new wkd(this, true);
        this.d = new wkd(this, false);
        this.e = 0;
        this.f = false;
        this.h = 1;
        this.n = 0;
        this.r = an.M(8.0f);
        this.s = an.M(9.0f);
        this.w = an.M(12.0f);
        this.y = true;
        this.J = new int[0];
        this.N = new ArrayList();
        this.O = new ArrayList();
        this.P = new Path();
        this.Q = new Path();
        this.R = new RectF();
        this.S = new float[8];
        this.U = new ArrayList();
        this.a = hodVar;
        setRowCount(TLObject.FLAG_31);
        setColumnCount(TLObject.FLAG_31);
        setOrientation(0);
        setUseDefaultMargins(false);
        setAlignmentMode(1);
        setRowOrderPreserved(true);
        setColumnOrderPreserved(true);
        this.T = fldVar;
        eld eldVar = new eld(this, this);
        this.W = eldVar;
        dme.l(this, eldVar);
    }

    public static void h(String str) {
        throw new IllegalArgumentException(str.concat(". "));
    }

    public static void l(bld bldVar, int i, int i2, int i3, int i4) {
        ald aldVar = new ald(i, i2 + i);
        dld dldVar = bldVar.a;
        bldVar.a = new dld(dldVar.a, aldVar, dldVar.c, dldVar.d);
        ald aldVar2 = new ald(i3, i4 + i3);
        dld dldVar2 = bldVar.b;
        bldVar.b = new dld(dldVar2.a, aldVar2, dldVar2.c, dldVar2.d);
    }

    public final void b(int i, int i2, int i3, int i4) {
        ArrayList arrayList = this.U;
        zkd zkdVar = new zkd(this, arrayList.size());
        bld bldVar = new bld();
        ald aldVar = new ald(i2, i4 + i2);
        skd skdVar = d0;
        bldVar.a = new dld(false, aldVar, skdVar, 0.0f);
        bldVar.b = new dld(false, new ald(i, i3 + i), skdVar, 0.0f);
        zkdVar.a = bldVar;
        zkdVar.j = i2;
        arrayList.add(zkdVar);
        i();
    }

    public final void c(TL_iv.pageTableCell pagetablecell, int i, int i2, int i3) {
        if (i3 == 0) {
            i3 = 1;
        }
        ArrayList arrayList = this.U;
        zkd zkdVar = new zkd(this, arrayList.size());
        zkdVar.c = pagetablecell;
        bld bldVar = new bld();
        int i4 = pagetablecell.rowspan;
        if (i4 == 0) {
            i4 = 1;
        }
        ald aldVar = new ald(i2, i4 + i2);
        skd skdVar = d0;
        bldVar.a = new dld(false, aldVar, skdVar, 0.0f);
        bldVar.b = new dld(false, new ald(i, i3 + i), skdVar, 1.0f);
        zkdVar.a = bldVar;
        zkdVar.j = i2;
        arrayList.add(zkdVar);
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
            bld bldVar = e(i7).a;
            dld dldVar = z ? bldVar.a : bldVar.b;
            ald aldVar = dldVar.b;
            boolean z2 = dldVar.a;
            int a = aldVar.a();
            if (a <= 0 || a > 1024) {
                h("Table row or column span out of bounds");
                throw null;
            }
            if (z2) {
                i5 = aldVar.a;
            }
            dld dldVar2 = z ? bldVar.b : bldVar.a;
            ald aldVar2 = dldVar2.b;
            int a2 = aldVar2.a();
            int i8 = aldVar2.a;
            if (a2 > 0) {
                th = null;
                if (aldVar2.a() <= 1024) {
                    boolean z3 = dldVar2.a;
                    int a3 = aldVar2.a();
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
                        l(bldVar, i5, a, i6, a3);
                    } else {
                        l(bldVar, i6, a3, i5, a);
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
        eld eldVar = this.W;
        if (eldVar == null || !eldVar.f(motionEvent)) {
            return super.dispatchHoverEvent(motionEvent);
        }
        return true;
    }

    public final zkd e(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.U;
        if (i < arrayList.size()) {
            return (zkd) arrayList.get(i);
        }
        return null;
    }

    public final int f(zkd zkdVar, boolean z, boolean z2) {
        int[] iArr;
        if (this.h == 1) {
            return g(zkdVar, z, z2);
        }
        wkd wkdVar = z ? this.c : this.d;
        if (z2) {
            if (wkdVar.j == null) {
                wkdVar.j = new int[wkdVar.e() + 1];
            }
            if (!wkdVar.k) {
                wkdVar.b(true);
                wkdVar.k = true;
            }
            iArr = wkdVar.j;
        } else {
            if (wkdVar.l == null) {
                wkdVar.l = new int[wkdVar.e() + 1];
            }
            if (!wkdVar.m) {
                wkdVar.b(false);
                wkdVar.m = true;
            }
            iArr = wkdVar.l;
        }
        bld bldVar = zkdVar.a;
        ald aldVar = (z ? bldVar.b : bldVar.a).b;
        return iArr[z2 ? aldVar.a : aldVar.b];
    }

    public final int g(zkd zkdVar, boolean z, boolean z2) {
        dld dldVar;
        wkd wkdVar;
        bld bldVar = zkdVar.a;
        int i = z ? z2 ? ((ViewGroup.MarginLayoutParams) bldVar).leftMargin : ((ViewGroup.MarginLayoutParams) bldVar).rightMargin : z2 ? ((ViewGroup.MarginLayoutParams) bldVar).topMargin : ((ViewGroup.MarginLayoutParams) bldVar).bottomMargin;
        if (i != Integer.MIN_VALUE) {
            return i;
        }
        if (!this.f) {
            return 0;
        }
        if (z) {
            dldVar = bldVar.b;
            wkdVar = this.c;
        } else {
            dldVar = bldVar.a;
            wkdVar = this.d;
        }
        ald aldVar = dldVar.b;
        if ((z && this.M) != z2) {
            return 0;
        }
        wkdVar.e();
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
        wkd wkdVar = this.c;
        wkdVar.k();
        wkd wkdVar2 = this.d;
        wkdVar2.k();
        if (wkdVar == null || wkdVar2 == null) {
            return;
        }
        wkdVar.l();
        wkdVar2.l();
    }

    public final void j(zkd zkdVar, int i, int i2, boolean z) {
        zkdVar.d(f(zkdVar, true, false) + f(zkdVar, true, true) + i, f(zkdVar, false, false) + f(zkdVar, false, true) + i2, z);
    }

    public final void k(int i, boolean z) {
        int i2;
        int i3;
        TextPaint textPaint;
        CharSequence charSequence;
        qkd b;
        fld fldVar = this.T;
        int i4 = 0;
        if (!z || !this.V || this.e != 0) {
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                zkd e = e(i5);
                bld bldVar = e.a;
                if (z) {
                    float size = View.MeasureSpec.getSize(i);
                    e.e(fldVar.c(e.c, this.b == 2 ? ((int) (size / 2.0f)) - (this.w << 2) : (int) (size / 1.5f)));
                    if (e.b != null) {
                        ((ViewGroup.MarginLayoutParams) bldVar).height = Math.max(this.x, e.f + this.r + this.s);
                        int b2 = e.b.b();
                        i2 = b2 > 0 ? ((ViewGroup.MarginLayoutParams) bldVar).height * b2 : e.e + (this.w << 1);
                        ((ViewGroup.MarginLayoutParams) bldVar).width = i2;
                    } else {
                        ((ViewGroup.MarginLayoutParams) bldVar).width = 0;
                        ((ViewGroup.MarginLayoutParams) bldVar).height = 0;
                        i2 = 0;
                    }
                    j(e, i2, ((ViewGroup.MarginLayoutParams) bldVar).height, true);
                } else {
                    boolean z2 = this.e == 0;
                    dld dldVar = z2 ? bldVar.b : bldVar.a;
                    dld dldVar2 = dld.e;
                    if (dldVar.a(z2) == d0) {
                        ald aldVar = dldVar.b;
                        int[] g = (z2 ? this.c : this.d).g();
                        int f = (g[aldVar.b] - g[aldVar.a]) - (f(e, z2, false) + f(e, z2, true));
                        if (z2) {
                            ykd ykdVar = e.b;
                            int b3 = ykdVar != null ? ykdVar.b() : 0;
                            if (b3 > 0) {
                                int e2 = dd9.e(f, b3, 1);
                                ((ViewGroup.MarginLayoutParams) bldVar).height = e2;
                                e.m = e2;
                            }
                            j(e, f, ((ViewGroup.MarginLayoutParams) bldVar).height, false);
                        } else {
                            j(e, ((ViewGroup.MarginLayoutParams) bldVar).width, f, false);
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
        qkd[] qkdVarArr = new qkd[childCount2];
        int i7 = 0;
        while (i7 < childCount2) {
            zkd e3 = e(i7);
            bld bldVar2 = e3.a;
            ald aldVar2 = bldVar2.b.b;
            e3.e(fldVar.c(e3.c, max));
            if (e3.b == null) {
                ((ViewGroup.MarginLayoutParams) bldVar2).width = i4;
                ((ViewGroup.MarginLayoutParams) bldVar2).height = i4;
                j(e3, i4, i4, true);
            } else {
                ((ViewGroup.MarginLayoutParams) bldVar2).height = Math.max(this.x, e3.f + this.r + this.s);
                int b4 = e3.b.b();
                if (b4 > 0) {
                    int i8 = aldVar2.a;
                    int a = aldVar2.a();
                    int i9 = ((ViewGroup.MarginLayoutParams) bldVar2).height * b4;
                    b = new qkd();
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
                    b = a7h.b(charSequence, textPaint, aldVar2.a, aldVar2.a(), i6, max, e3.e);
                }
                qkdVarArr[i7] = b;
                arrayList.add(b);
            }
            i7++;
            i4 = 0;
        }
        int[] a3 = a7h.a(this.b, size2, 0, arrayList);
        for (int i10 = 0; i10 < childCount2; i10++) {
            zkd e4 = e(i10);
            qkd qkdVar = qkdVarArr[i10];
            if (qkdVar != null) {
                bld bldVar3 = e4.a;
                if (e4.b.b() > 0) {
                    i3 = qkdVar.e;
                    ((ViewGroup.MarginLayoutParams) bldVar3).width = i3;
                } else {
                    ald aldVar3 = bldVar3.b.b;
                    int i11 = 0;
                    for (int max3 = Math.max(0, aldVar3.a); max3 < Math.min(this.b, aldVar3.b); max3++) {
                        i11 += a3[max3];
                    }
                    int max4 = Math.max(1, i11 - i6);
                    if (e4.e > max4) {
                        e4.e(fldVar.c(e4.c, max4));
                        ((ViewGroup.MarginLayoutParams) bldVar3).height = Math.max(this.x, e4.f + this.r + this.s);
                    }
                    i3 = e4.e + i6;
                    ((ViewGroup.MarginLayoutParams) bldVar3).width = i3;
                }
                j(e4, i3, ((ViewGroup.MarginLayoutParams) bldVar3).height, true);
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
        gld gldVar = this;
        gldVar.d();
        wkd wkdVar = gldVar.d;
        wkd wkdVar2 = gldVar.c;
        if (wkdVar2 != null && wkdVar != null) {
            wkdVar2.l();
            wkdVar.l();
        }
        gldVar.b = 0;
        int childCount = gldVar.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            gldVar.b = Math.max(gldVar.b, gldVar.e(i7).a.b.b.b);
        }
        gldVar.k(i, true);
        if (gldVar.e == 0) {
            i3 = wkdVar2.i(i);
            if (gldVar.y) {
                i3 = Math.max(i3, View.MeasureSpec.getSize(i));
                wkdVar2.v.a = i3;
                wkdVar2.w.a = -i3;
                wkdVar2.q = false;
                wkdVar2.g();
            }
            gldVar.k(i, false);
            i4 = wkdVar.i(i2);
        } else {
            int i8 = wkdVar.i(i2);
            gldVar.k(i, false);
            i3 = wkdVar2.i(i);
            i4 = i8;
        }
        int max = Math.max(i4, gldVar.getSuggestedMinimumHeight());
        gldVar.setMeasuredDimension(i3, max);
        wkdVar2.v.a = i3;
        wkdVar2.w.a = -i3;
        wkdVar2.q = false;
        wkdVar2.g();
        wkdVar.v.a = max;
        wkdVar.w.a = -max;
        wkdVar.q = false;
        wkdVar.g();
        int[] g = wkdVar2.g();
        int[] g2 = wkdVar.g();
        int[] copyOf = Arrays.copyOf(g2, g2.length);
        ArrayList arrayList = gldVar.N;
        arrayList.clear();
        int i9 = g[g.length - 1];
        int childCount2 = gldVar.getChildCount();
        int i10 = 0;
        while (i10 < childCount2) {
            int i11 = i10;
            zkd e = gldVar.e(i11);
            bld bldVar = e.a;
            dld dldVar = bldVar.b;
            dld dldVar2 = bldVar.a;
            ald aldVar = dldVar.b;
            ald aldVar2 = dldVar2.b;
            int i12 = childCount2;
            int i13 = g[aldVar.a];
            int i14 = g2[aldVar2.a];
            int i15 = g[aldVar.b];
            int i16 = g2[aldVar2.b];
            int i17 = i15 - i13;
            int i18 = i16 - i14;
            int i19 = e.k;
            wkd wkdVar3 = wkdVar;
            int i20 = e.l;
            skd a = dldVar.a(true);
            skd a2 = dldVar2.a(false);
            sg8 f = wkdVar2.f();
            xkd xkdVar = (xkd) ((Object[]) f.d)[((int[]) f.b)[i11]];
            sg8 f2 = wkdVar3.f();
            wkd wkdVar4 = wkdVar2;
            xkd xkdVar2 = (xkd) ((Object[]) f2.d)[((int[]) f2.b)[i11]];
            int b = a.b(e, i17 - xkdVar.d(true));
            int b2 = a2.b(e, i18 - xkdVar2.d(true));
            int f3 = gldVar.f(e, true, true);
            int f4 = gldVar.f(e, false, true);
            int f5 = gldVar.f(e, true, false);
            int i21 = f3 + f5;
            int f6 = f4 + gldVar.f(e, false, false);
            int a3 = xkdVar.a(gldVar, e, a, i19 + i21, true);
            gldVar = this;
            int a4 = xkdVar2.a(gldVar, e, a2, i20 + f6, false);
            int c = a.c(i19, i17 - i21);
            int c2 = a2.c(i20, i18 - f6);
            int i22 = i13 + b + a3;
            int i23 = !gldVar.M ? f3 + i22 : ((i9 - c) - f5) - i22;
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
                    ald aldVar3 = e.a.a.b;
                    if (aldVar3.b - aldVar3.a <= 1) {
                        ArrayList arrayList2 = gldVar.O;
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
            wkdVar = wkdVar3;
            childCount2 = i12;
            wkdVar2 = wkdVar4;
        }
        int size2 = arrayList.size();
        int i27 = 0;
        while (i27 < size2) {
            zkd zkdVar = (zkd) arrayList.get(i27);
            int i28 = zkdVar.l;
            int i29 = zkdVar.d;
            int i30 = i28 - zkdVar.m;
            ArrayList arrayList3 = gldVar.U;
            int size3 = arrayList3.size();
            for (int i31 = i29 + 1; i31 < size3; i31++) {
                zkd zkdVar2 = (zkd) arrayList3.get(i31);
                if (zkdVar.a.a.b.a != zkdVar2.a.a.b.a) {
                    break;
                }
                int i32 = zkdVar.m;
                int i33 = zkdVar2.m;
                if (i32 < i33) {
                    z = true;
                    break;
                }
                int i34 = zkdVar2.l - i33;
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
                    zkd zkdVar3 = (zkd) arrayList3.get(i35);
                    if (zkdVar.a.a.b.a != zkdVar3.a.a.b.a) {
                        break;
                    }
                    int i36 = zkdVar.m;
                    int i37 = zkdVar3.m;
                    if (i36 < i37) {
                        z = true;
                        break;
                    }
                    int i38 = zkdVar3.l - i37;
                    if (i38 > 0) {
                        i30 = Math.min(i30, i38);
                    }
                    i35--;
                }
            }
            if (!z) {
                zkdVar.l = zkdVar.m;
                zkdVar.g();
                max -= i30;
                int i39 = zkdVar.a.a.b.a;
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
                    zkd zkdVar4 = (zkd) arrayList3.get(i42);
                    if (zkdVar == zkdVar4) {
                        i5 = i42;
                    } else {
                        int i43 = zkdVar.a.a.b.a;
                        int i44 = zkdVar4.a.a.b.a;
                        if (i43 == i44) {
                            if (zkdVar4.m != zkdVar4.l) {
                                arrayList.remove(zkdVar4);
                                if (zkdVar4.d < i29) {
                                    i41--;
                                }
                                i40--;
                            }
                            int i45 = zkdVar4.l - i30;
                            zkdVar4.l = i45;
                            i5 = i42;
                            zkdVar4.d(zkdVar4.k, i45, true);
                        } else {
                            i5 = i42;
                            if (i43 < i44) {
                                zkdVar4.q -= i30;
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
        int childCount3 = gldVar.getChildCount();
        for (int i46 = 0; i46 < childCount3; i46++) {
            zkd e2 = gldVar.e(i46);
            gldVar.T.j(e2.b, e2.c());
            e2.n = e2.p;
            e2.o = e2.k;
        }
        gldVar.H = i9;
        gldVar.I = max;
        gldVar.J = copyOf;
        gldVar.setMeasuredDimension(i9, max);
    }

    @Override // android.view.View
    public final void requestLayout() {
        wkd wkdVar;
        super.requestLayout();
        wkd wkdVar2 = this.c;
        if (wkdVar2 == null || (wkdVar = this.d) == null) {
            return;
        }
        wkdVar2.l();
        wkdVar.l();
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
        wkd wkdVar = this.c;
        wkdVar.u = z;
        wkdVar.k();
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
            zkd e = e(i3);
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
                zkd e2 = e(i9);
                ykd ykdVar = e2.b;
                int b = ykdVar != null ? ykdVar.b() : 0;
                if (b > 0) {
                    ald aldVar = e2.a.a.b;
                    int max = Math.max(0, aldVar.a);
                    int min = Math.min(i6, aldVar.b);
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
                zkd e3 = e(i16);
                ald aldVar2 = e3.a.a.b;
                int max3 = Math.max(0, Math.min(i6, aldVar2.a));
                int max4 = Math.max(max3, Math.min(i6, aldVar2.b));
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
        wkd wkdVar = this.d;
        wkdVar.u = z;
        wkdVar.k();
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
