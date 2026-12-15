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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ctb extends View {
    public static final osb U = new osb(0);
    public static final osb V = new osb(1);
    public static final osb W = new osb(3);
    public static final osb a0 = new osb(4);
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
    public final btb Q;
    public final ArrayList R;
    public boolean S;
    public final atb T;
    public final fwb a;
    public int b;
    public final ssb c;
    public final ssb d;
    public int e;
    public boolean f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public ctb(Context context, btb btbVar, fwb fwbVar) {
        super(context);
        this.c = new ssb(this, true);
        this.d = new ssb(this, false);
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
        this.a = fwbVar;
        setRowCount(TLObject.FLAG_31);
        setColumnCount(TLObject.FLAG_31);
        setOrientation(0);
        setUseDefaultMargins(false);
        setAlignmentMode(1);
        setRowOrderPreserved(true);
        setColumnOrderPreserved(true);
        this.Q = btbVar;
        atb atbVar = new atb(this, this);
        this.T = atbVar;
        rrc.l(this, atbVar);
    }

    public static void h(String str) {
        throw new IllegalArgumentException(str.concat(". "));
    }

    public static void l(xsb xsbVar, int i, int i2, int i3, int i4) {
        wsb wsbVar = new wsb(i, i2 + i);
        zsb zsbVar = xsbVar.a;
        xsbVar.a = new zsb(zsbVar.a, wsbVar, zsbVar.c, zsbVar.d);
        wsb wsbVar2 = new wsb(i3, i4 + i3);
        zsb zsbVar2 = xsbVar.b;
        xsbVar.b = new zsb(zsbVar2.a, wsbVar2, zsbVar2.c, zsbVar2.d);
    }

    public final void b(int i, int i2, int i3, int i4) {
        ArrayList arrayList = this.R;
        vsb vsbVar = new vsb(this, arrayList.size());
        xsb xsbVar = new xsb();
        wsb wsbVar = new wsb(i2, i4 + i2);
        osb osbVar = a0;
        xsbVar.a = new zsb(false, wsbVar, osbVar, 0.0f);
        xsbVar.b = new zsb(false, new wsb(i, i3 + i), osbVar, 0.0f);
        vsbVar.a = xsbVar;
        vsbVar.j = i2;
        arrayList.add(vsbVar);
        i();
    }

    public final void c(TL_iv.pageTableCell pagetablecell, int i, int i2, int i3) {
        if (i3 == 0) {
            i3 = 1;
        }
        ArrayList arrayList = this.R;
        vsb vsbVar = new vsb(this, arrayList.size());
        vsbVar.c = pagetablecell;
        xsb xsbVar = new xsb();
        int i4 = pagetablecell.rowspan;
        if (i4 == 0) {
            i4 = 1;
        }
        wsb wsbVar = new wsb(i2, i4 + i2);
        osb osbVar = a0;
        xsbVar.a = new zsb(false, wsbVar, osbVar, 0.0f);
        xsbVar.b = new zsb(false, new wsb(i, i3 + i), osbVar, 1.0f);
        vsbVar.a = xsbVar;
        vsbVar.j = i2;
        arrayList.add(vsbVar);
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
            xsb xsbVar = e(i7).a;
            zsb zsbVar = z ? xsbVar.a : xsbVar.b;
            wsb wsbVar = zsbVar.b;
            boolean z2 = zsbVar.a;
            int a = wsbVar.a();
            if (a <= 0 || a > 1024) {
                h("Table row or column span out of bounds");
                throw null;
            }
            if (z2) {
                i5 = wsbVar.a;
            }
            zsb zsbVar2 = z ? xsbVar.b : xsbVar.a;
            wsb wsbVar2 = zsbVar2.b;
            int a2 = wsbVar2.a();
            int i8 = wsbVar2.a;
            if (a2 > 0) {
                th = null;
                if (wsbVar2.a() <= 1024) {
                    boolean z3 = zsbVar2.a;
                    int a3 = wsbVar2.a();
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
                        l(xsbVar, i5, a, i6, a3);
                    } else {
                        l(xsbVar, i6, a3, i5, a);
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
        atb atbVar = this.T;
        if (atbVar == null || !atbVar.f(motionEvent)) {
            return super.dispatchHoverEvent(motionEvent);
        }
        return true;
    }

    public final vsb e(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.R;
        if (i < arrayList.size()) {
            return (vsb) arrayList.get(i);
        }
        return null;
    }

    public final int f(vsb vsbVar, boolean z, boolean z2) {
        int[] iArr;
        if (this.h == 1) {
            return g(vsbVar, z, z2);
        }
        ssb ssbVar = z ? this.c : this.d;
        if (z2) {
            if (ssbVar.j == null) {
                ssbVar.j = new int[ssbVar.e() + 1];
            }
            if (!ssbVar.k) {
                ssbVar.b(true);
                ssbVar.k = true;
            }
            iArr = ssbVar.j;
        } else {
            if (ssbVar.l == null) {
                ssbVar.l = new int[ssbVar.e() + 1];
            }
            if (!ssbVar.m) {
                ssbVar.b(false);
                ssbVar.m = true;
            }
            iArr = ssbVar.l;
        }
        xsb xsbVar = vsbVar.a;
        wsb wsbVar = (z ? xsbVar.b : xsbVar.a).b;
        return iArr[z2 ? wsbVar.a : wsbVar.b];
    }

    public final int g(vsb vsbVar, boolean z, boolean z2) {
        zsb zsbVar;
        ssb ssbVar;
        xsb xsbVar = vsbVar.a;
        int i = z ? z2 ? ((ViewGroup.MarginLayoutParams) xsbVar).leftMargin : ((ViewGroup.MarginLayoutParams) xsbVar).rightMargin : z2 ? ((ViewGroup.MarginLayoutParams) xsbVar).topMargin : ((ViewGroup.MarginLayoutParams) xsbVar).bottomMargin;
        if (i != Integer.MIN_VALUE) {
            return i;
        }
        if (!this.f) {
            return 0;
        }
        if (z) {
            zsbVar = xsbVar.b;
            ssbVar = this.c;
        } else {
            zsbVar = xsbVar.a;
            ssbVar = this.d;
        }
        wsb wsbVar = zsbVar.b;
        if ((z && this.J) != z2) {
            return 0;
        }
        ssbVar.e();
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
        ssb ssbVar = this.c;
        ssbVar.k();
        ssb ssbVar2 = this.d;
        ssbVar2.k();
        if (ssbVar == null || ssbVar2 == null) {
            return;
        }
        ssbVar.l();
        ssbVar2.l();
    }

    public final void j(vsb vsbVar, int i, int i2, boolean z) {
        vsbVar.d(f(vsbVar, true, false) + f(vsbVar, true, true) + i, f(vsbVar, false, false) + f(vsbVar, false, true) + i2, z);
    }

    public final void k(int i, boolean z) {
        int i2;
        int i3;
        TextPaint textPaint;
        CharSequence charSequence;
        msb b;
        btb btbVar = this.Q;
        int i4 = 0;
        if (!z || !this.S || this.e != 0) {
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                vsb e = e(i5);
                xsb xsbVar = e.a;
                if (z) {
                    float size = View.MeasureSpec.getSize(i);
                    e.e(btbVar.c(e.c, this.b == 2 ? ((int) (size / 2.0f)) - (this.w << 2) : (int) (size / 1.5f)));
                    if (e.b != null) {
                        ((ViewGroup.MarginLayoutParams) xsbVar).height = Math.max(this.x, e.f + this.r + this.s);
                        int b2 = e.b.b();
                        i2 = b2 > 0 ? ((ViewGroup.MarginLayoutParams) xsbVar).height * b2 : e.e + (this.w << 1);
                        ((ViewGroup.MarginLayoutParams) xsbVar).width = i2;
                    } else {
                        ((ViewGroup.MarginLayoutParams) xsbVar).width = 0;
                        ((ViewGroup.MarginLayoutParams) xsbVar).height = 0;
                        i2 = 0;
                    }
                    j(e, i2, ((ViewGroup.MarginLayoutParams) xsbVar).height, true);
                } else {
                    boolean z2 = this.e == 0;
                    zsb zsbVar = z2 ? xsbVar.b : xsbVar.a;
                    zsb zsbVar2 = zsb.e;
                    if (zsbVar.a(z2) == a0) {
                        wsb wsbVar = zsbVar.b;
                        int[] g = (z2 ? this.c : this.d).g();
                        int f = (g[wsbVar.b] - g[wsbVar.a]) - (f(e, z2, false) + f(e, z2, true));
                        if (z2) {
                            usb usbVar = e.b;
                            int b3 = usbVar != null ? usbVar.b() : 0;
                            if (b3 > 0) {
                                int max = Math.max(1, Math.round(f / b3));
                                ((ViewGroup.MarginLayoutParams) xsbVar).height = max;
                                e.m = max;
                            }
                            j(e, f, ((ViewGroup.MarginLayoutParams) xsbVar).height, false);
                        } else {
                            j(e, ((ViewGroup.MarginLayoutParams) xsbVar).width, f, false);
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
        msb[] msbVarArr = new msb[childCount2];
        int i7 = 0;
        while (i7 < childCount2) {
            vsb e2 = e(i7);
            xsb xsbVar2 = e2.a;
            wsb wsbVar2 = xsbVar2.b.b;
            e2.e(btbVar.c(e2.c, max2));
            if (e2.b == null) {
                ((ViewGroup.MarginLayoutParams) xsbVar2).width = i4;
                ((ViewGroup.MarginLayoutParams) xsbVar2).height = i4;
                j(e2, i4, i4, true);
            } else {
                ((ViewGroup.MarginLayoutParams) xsbVar2).height = Math.max(this.x, e2.f + this.r + this.s);
                int b4 = e2.b.b();
                if (b4 > 0) {
                    int i8 = wsbVar2.a;
                    int a = wsbVar2.a();
                    int i9 = ((ViewGroup.MarginLayoutParams) xsbVar2).height * b4;
                    b = new msb();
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
                    b = bbf.b(charSequence, textPaint, wsbVar2.a, wsbVar2.a(), i6, max2, e2.e);
                }
                msbVarArr[i7] = b;
                arrayList.add(b);
            }
            i7++;
            i4 = 0;
        }
        int[] a3 = bbf.a(this.b, size2, 0, arrayList);
        for (int i10 = 0; i10 < childCount2; i10++) {
            vsb e3 = e(i10);
            msb msbVar = msbVarArr[i10];
            if (msbVar != null) {
                xsb xsbVar3 = e3.a;
                if (e3.b.b() > 0) {
                    i3 = msbVar.e;
                    ((ViewGroup.MarginLayoutParams) xsbVar3).width = i3;
                } else {
                    wsb wsbVar3 = xsbVar3.b.b;
                    int i11 = 0;
                    for (int max4 = Math.max(0, wsbVar3.a); max4 < Math.min(this.b, wsbVar3.b); max4++) {
                        i11 += a3[max4];
                    }
                    int max5 = Math.max(1, i11 - i6);
                    if (e3.e > max5) {
                        e3.e(btbVar.c(e3.c, max5));
                        ((ViewGroup.MarginLayoutParams) xsbVar3).height = Math.max(this.x, e3.f + this.r + this.s);
                    }
                    i3 = e3.e + i6;
                    ((ViewGroup.MarginLayoutParams) xsbVar3).width = i3;
                }
                j(e3, i3, ((ViewGroup.MarginLayoutParams) xsbVar3).height, true);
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
        ctb ctbVar = this;
        ctbVar.d();
        ssb ssbVar = ctbVar.d;
        ssb ssbVar2 = ctbVar.c;
        if (ssbVar2 != null && ssbVar != null) {
            ssbVar2.l();
            ssbVar.l();
        }
        ctbVar.b = 0;
        int childCount = ctbVar.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            ctbVar.b = Math.max(ctbVar.b, ctbVar.e(i7).a.b.b.b);
        }
        ctbVar.k(i, true);
        if (ctbVar.e == 0) {
            i3 = ssbVar2.i(i);
            if (ctbVar.y) {
                i3 = Math.max(i3, View.MeasureSpec.getSize(i));
                ssbVar2.v.a = i3;
                ssbVar2.w.a = -i3;
                ssbVar2.q = false;
                ssbVar2.g();
            }
            ctbVar.k(i, false);
            i4 = ssbVar.i(i2);
        } else {
            int i8 = ssbVar.i(i2);
            ctbVar.k(i, false);
            i3 = ssbVar2.i(i);
            i4 = i8;
        }
        int max = Math.max(i4, ctbVar.getSuggestedMinimumHeight());
        ctbVar.setMeasuredDimension(i3, max);
        ssbVar2.v.a = i3;
        ssbVar2.w.a = -i3;
        ssbVar2.q = false;
        ssbVar2.g();
        ssbVar.v.a = max;
        ssbVar.w.a = -max;
        ssbVar.q = false;
        ssbVar.g();
        int[] g = ssbVar2.g();
        int[] g2 = ssbVar.g();
        int[] copyOf = Arrays.copyOf(g2, g2.length);
        ArrayList arrayList = ctbVar.K;
        arrayList.clear();
        int i9 = g[g.length - 1];
        int childCount2 = ctbVar.getChildCount();
        int i10 = 0;
        while (i10 < childCount2) {
            int i11 = i10;
            vsb e = ctbVar.e(i11);
            xsb xsbVar = e.a;
            zsb zsbVar = xsbVar.b;
            zsb zsbVar2 = xsbVar.a;
            wsb wsbVar = zsbVar.b;
            wsb wsbVar2 = zsbVar2.b;
            int i12 = childCount2;
            int i13 = g[wsbVar.a];
            int i14 = g2[wsbVar2.a];
            int i15 = g[wsbVar.b];
            int i16 = g2[wsbVar2.b];
            int i17 = i15 - i13;
            int i18 = i16 - i14;
            int i19 = e.k;
            ssb ssbVar3 = ssbVar;
            int i20 = e.l;
            osb a = zsbVar.a(true);
            osb a2 = zsbVar2.a(false);
            bn9 f = ssbVar2.f();
            tsb tsbVar = (tsb) ((Object[]) f.d)[((int[]) f.b)[i11]];
            bn9 f2 = ssbVar3.f();
            ssb ssbVar4 = ssbVar2;
            tsb tsbVar2 = (tsb) ((Object[]) f2.d)[((int[]) f2.b)[i11]];
            int b = a.b(e, i17 - tsbVar.d(true));
            int b2 = a2.b(e, i18 - tsbVar2.d(true));
            int f3 = ctbVar.f(e, true, true);
            int f4 = ctbVar.f(e, false, true);
            int f5 = ctbVar.f(e, true, false);
            int i21 = f3 + f5;
            int f6 = f4 + ctbVar.f(e, false, false);
            int a3 = tsbVar.a(ctbVar, e, a, i19 + i21, true);
            ctbVar = this;
            int a4 = tsbVar2.a(ctbVar, e, a2, i20 + f6, false);
            int c = a.c(i19, i17 - i21);
            int c2 = a2.c(i20, i18 - f6);
            int i22 = i13 + b + a3;
            int i23 = !ctbVar.J ? f3 + i22 : ((i9 - c) - f5) - i22;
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
                    wsb wsbVar3 = e.a.a.b;
                    if (wsbVar3.b - wsbVar3.a <= 1) {
                        ArrayList arrayList2 = ctbVar.L;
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
            ssbVar = ssbVar3;
            childCount2 = i12;
            ssbVar2 = ssbVar4;
        }
        int size2 = arrayList.size();
        int i27 = 0;
        while (i27 < size2) {
            vsb vsbVar = (vsb) arrayList.get(i27);
            int i28 = vsbVar.l;
            int i29 = vsbVar.d;
            int i30 = i28 - vsbVar.m;
            ArrayList arrayList3 = ctbVar.R;
            int size3 = arrayList3.size();
            for (int i31 = i29 + 1; i31 < size3; i31++) {
                vsb vsbVar2 = (vsb) arrayList3.get(i31);
                if (vsbVar.a.a.b.a != vsbVar2.a.a.b.a) {
                    break;
                }
                int i32 = vsbVar.m;
                int i33 = vsbVar2.m;
                if (i32 < i33) {
                    z = true;
                    break;
                }
                int i34 = vsbVar2.l - i33;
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
                    vsb vsbVar3 = (vsb) arrayList3.get(i35);
                    if (vsbVar.a.a.b.a != vsbVar3.a.a.b.a) {
                        break;
                    }
                    int i36 = vsbVar.m;
                    int i37 = vsbVar3.m;
                    if (i36 < i37) {
                        z = true;
                        break;
                    }
                    int i38 = vsbVar3.l - i37;
                    if (i38 > 0) {
                        i30 = Math.min(i30, i38);
                    }
                    i35--;
                }
            }
            if (!z) {
                vsbVar.l = vsbVar.m;
                vsbVar.g();
                max -= i30;
                int i39 = vsbVar.a.a.b.a;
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
                    vsb vsbVar4 = (vsb) arrayList3.get(i42);
                    if (vsbVar == vsbVar4) {
                        i5 = i42;
                    } else {
                        int i43 = vsbVar.a.a.b.a;
                        int i44 = vsbVar4.a.a.b.a;
                        if (i43 == i44) {
                            if (vsbVar4.m != vsbVar4.l) {
                                arrayList.remove(vsbVar4);
                                if (vsbVar4.d < i29) {
                                    i41--;
                                }
                                i40--;
                            }
                            int i45 = vsbVar4.l - i30;
                            vsbVar4.l = i45;
                            i5 = i42;
                            vsbVar4.d(vsbVar4.k, i45, true);
                        } else {
                            i5 = i42;
                            if (i43 < i44) {
                                vsbVar4.q -= i30;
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
        int childCount3 = ctbVar.getChildCount();
        for (int i46 = 0; i46 < childCount3; i46++) {
            vsb e2 = ctbVar.e(i46);
            ctbVar.Q.k(e2.b, e2.c());
            e2.n = e2.p;
            e2.o = e2.k;
        }
        ctbVar.E = i9;
        ctbVar.F = max;
        ctbVar.G = copyOf;
        ctbVar.setMeasuredDimension(i9, max);
    }

    @Override // android.view.View
    public final void requestLayout() {
        ssb ssbVar;
        super.requestLayout();
        ssb ssbVar2 = this.c;
        if (ssbVar2 == null || (ssbVar = this.d) == null) {
            return;
        }
        ssbVar2.l();
        ssbVar.l();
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
        ssb ssbVar = this.c;
        ssbVar.u = z;
        ssbVar.k();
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
            vsb e = e(i3);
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
                vsb e2 = e(i9);
                usb usbVar = e2.b;
                int b = usbVar != null ? usbVar.b() : 0;
                if (b > 0) {
                    wsb wsbVar = e2.a.a.b;
                    int max = Math.max(0, wsbVar.a);
                    int min = Math.min(i6, wsbVar.b);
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
                vsb e3 = e(i16);
                wsb wsbVar2 = e3.a.a.b;
                int max3 = Math.max(0, Math.min(i6, wsbVar2.a));
                int max4 = Math.max(max3, Math.min(i6, wsbVar2.b));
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
        ssb ssbVar = this.d;
        ssbVar.u = z;
        ssbVar.k();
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
