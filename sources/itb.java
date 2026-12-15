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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class itb extends View {
    public static final usb U = new usb(0);
    public static final usb V = new usb(1);
    public static final usb W = new usb(3);
    public static final usb a0 = new usb(4);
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
    public final htb Q;
    public final ArrayList R;
    public boolean S;
    public final gtb T;
    public final jwb a;
    public int b;
    public final ysb c;
    public final ysb d;
    public int e;
    public boolean f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public itb(Context context, htb htbVar, jwb jwbVar) {
        super(context);
        this.c = new ysb(this, true);
        this.d = new ysb(this, false);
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
        this.a = jwbVar;
        setRowCount(TLObject.FLAG_31);
        setColumnCount(TLObject.FLAG_31);
        setOrientation(0);
        setUseDefaultMargins(false);
        setAlignmentMode(1);
        setRowOrderPreserved(true);
        setColumnOrderPreserved(true);
        this.Q = htbVar;
        gtb gtbVar = new gtb(this, this);
        this.T = gtbVar;
        vrc.l(this, gtbVar);
    }

    public static void h(String str) {
        throw new IllegalArgumentException(str.concat(". "));
    }

    public static void l(dtb dtbVar, int i, int i2, int i3, int i4) {
        ctb ctbVar = new ctb(i, i2 + i);
        ftb ftbVar = dtbVar.a;
        dtbVar.a = new ftb(ftbVar.a, ctbVar, ftbVar.c, ftbVar.d);
        ctb ctbVar2 = new ctb(i3, i4 + i3);
        ftb ftbVar2 = dtbVar.b;
        dtbVar.b = new ftb(ftbVar2.a, ctbVar2, ftbVar2.c, ftbVar2.d);
    }

    public final void b(int i, int i2, int i3, int i4) {
        ArrayList arrayList = this.R;
        btb btbVar = new btb(this, arrayList.size());
        dtb dtbVar = new dtb();
        ctb ctbVar = new ctb(i2, i4 + i2);
        usb usbVar = a0;
        dtbVar.a = new ftb(false, ctbVar, usbVar, 0.0f);
        dtbVar.b = new ftb(false, new ctb(i, i3 + i), usbVar, 0.0f);
        btbVar.a = dtbVar;
        btbVar.j = i2;
        arrayList.add(btbVar);
        i();
    }

    public final void c(TL_iv.pageTableCell pagetablecell, int i, int i2, int i3) {
        if (i3 == 0) {
            i3 = 1;
        }
        ArrayList arrayList = this.R;
        btb btbVar = new btb(this, arrayList.size());
        btbVar.c = pagetablecell;
        dtb dtbVar = new dtb();
        int i4 = pagetablecell.rowspan;
        if (i4 == 0) {
            i4 = 1;
        }
        ctb ctbVar = new ctb(i2, i4 + i2);
        usb usbVar = a0;
        dtbVar.a = new ftb(false, ctbVar, usbVar, 0.0f);
        dtbVar.b = new ftb(false, new ctb(i, i3 + i), usbVar, 1.0f);
        btbVar.a = dtbVar;
        btbVar.j = i2;
        arrayList.add(btbVar);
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
            dtb dtbVar = e(i7).a;
            ftb ftbVar = z ? dtbVar.a : dtbVar.b;
            ctb ctbVar = ftbVar.b;
            boolean z2 = ftbVar.a;
            int a = ctbVar.a();
            if (a <= 0 || a > 1024) {
                h("Table row or column span out of bounds");
                throw null;
            }
            if (z2) {
                i5 = ctbVar.a;
            }
            ftb ftbVar2 = z ? dtbVar.b : dtbVar.a;
            ctb ctbVar2 = ftbVar2.b;
            int a2 = ctbVar2.a();
            int i8 = ctbVar2.a;
            if (a2 > 0) {
                th = null;
                if (ctbVar2.a() <= 1024) {
                    boolean z3 = ftbVar2.a;
                    int a3 = ctbVar2.a();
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
                        l(dtbVar, i5, a, i6, a3);
                    } else {
                        l(dtbVar, i6, a3, i5, a);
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
        gtb gtbVar = this.T;
        if (gtbVar == null || !gtbVar.f(motionEvent)) {
            return super.dispatchHoverEvent(motionEvent);
        }
        return true;
    }

    public final btb e(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.R;
        if (i < arrayList.size()) {
            return (btb) arrayList.get(i);
        }
        return null;
    }

    public final int f(btb btbVar, boolean z, boolean z2) {
        int[] iArr;
        if (this.h == 1) {
            return g(btbVar, z, z2);
        }
        ysb ysbVar = z ? this.c : this.d;
        if (z2) {
            if (ysbVar.j == null) {
                ysbVar.j = new int[ysbVar.e() + 1];
            }
            if (!ysbVar.k) {
                ysbVar.b(true);
                ysbVar.k = true;
            }
            iArr = ysbVar.j;
        } else {
            if (ysbVar.l == null) {
                ysbVar.l = new int[ysbVar.e() + 1];
            }
            if (!ysbVar.m) {
                ysbVar.b(false);
                ysbVar.m = true;
            }
            iArr = ysbVar.l;
        }
        dtb dtbVar = btbVar.a;
        ctb ctbVar = (z ? dtbVar.b : dtbVar.a).b;
        return iArr[z2 ? ctbVar.a : ctbVar.b];
    }

    public final int g(btb btbVar, boolean z, boolean z2) {
        ftb ftbVar;
        ysb ysbVar;
        dtb dtbVar = btbVar.a;
        int i = z ? z2 ? ((ViewGroup.MarginLayoutParams) dtbVar).leftMargin : ((ViewGroup.MarginLayoutParams) dtbVar).rightMargin : z2 ? ((ViewGroup.MarginLayoutParams) dtbVar).topMargin : ((ViewGroup.MarginLayoutParams) dtbVar).bottomMargin;
        if (i != Integer.MIN_VALUE) {
            return i;
        }
        if (!this.f) {
            return 0;
        }
        if (z) {
            ftbVar = dtbVar.b;
            ysbVar = this.c;
        } else {
            ftbVar = dtbVar.a;
            ysbVar = this.d;
        }
        ctb ctbVar = ftbVar.b;
        if ((z && this.J) != z2) {
            return 0;
        }
        ysbVar.e();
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
        ysb ysbVar = this.c;
        ysbVar.k();
        ysb ysbVar2 = this.d;
        ysbVar2.k();
        if (ysbVar == null || ysbVar2 == null) {
            return;
        }
        ysbVar.l();
        ysbVar2.l();
    }

    public final void j(btb btbVar, int i, int i2, boolean z) {
        btbVar.d(f(btbVar, true, false) + f(btbVar, true, true) + i, f(btbVar, false, false) + f(btbVar, false, true) + i2, z);
    }

    public final void k(int i, boolean z) {
        int i2;
        int i3;
        TextPaint textPaint;
        CharSequence charSequence;
        ssb b;
        htb htbVar = this.Q;
        int i4 = 0;
        if (!z || !this.S || this.e != 0) {
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                btb e = e(i5);
                dtb dtbVar = e.a;
                if (z) {
                    float size = View.MeasureSpec.getSize(i);
                    e.e(htbVar.c(e.c, this.b == 2 ? ((int) (size / 2.0f)) - (this.w << 2) : (int) (size / 1.5f)));
                    if (e.b != null) {
                        ((ViewGroup.MarginLayoutParams) dtbVar).height = Math.max(this.x, e.f + this.r + this.s);
                        int b2 = e.b.b();
                        i2 = b2 > 0 ? ((ViewGroup.MarginLayoutParams) dtbVar).height * b2 : e.e + (this.w << 1);
                        ((ViewGroup.MarginLayoutParams) dtbVar).width = i2;
                    } else {
                        ((ViewGroup.MarginLayoutParams) dtbVar).width = 0;
                        ((ViewGroup.MarginLayoutParams) dtbVar).height = 0;
                        i2 = 0;
                    }
                    j(e, i2, ((ViewGroup.MarginLayoutParams) dtbVar).height, true);
                } else {
                    boolean z2 = this.e == 0;
                    ftb ftbVar = z2 ? dtbVar.b : dtbVar.a;
                    ftb ftbVar2 = ftb.e;
                    if (ftbVar.a(z2) == a0) {
                        ctb ctbVar = ftbVar.b;
                        int[] g = (z2 ? this.c : this.d).g();
                        int f = (g[ctbVar.b] - g[ctbVar.a]) - (f(e, z2, false) + f(e, z2, true));
                        if (z2) {
                            atb atbVar = e.b;
                            int b3 = atbVar != null ? atbVar.b() : 0;
                            if (b3 > 0) {
                                int max = Math.max(1, Math.round(f / b3));
                                ((ViewGroup.MarginLayoutParams) dtbVar).height = max;
                                e.m = max;
                            }
                            j(e, f, ((ViewGroup.MarginLayoutParams) dtbVar).height, false);
                        } else {
                            j(e, ((ViewGroup.MarginLayoutParams) dtbVar).width, f, false);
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
        ssb[] ssbVarArr = new ssb[childCount2];
        int i7 = 0;
        while (i7 < childCount2) {
            btb e2 = e(i7);
            dtb dtbVar2 = e2.a;
            ctb ctbVar2 = dtbVar2.b.b;
            e2.e(htbVar.c(e2.c, max2));
            if (e2.b == null) {
                ((ViewGroup.MarginLayoutParams) dtbVar2).width = i4;
                ((ViewGroup.MarginLayoutParams) dtbVar2).height = i4;
                j(e2, i4, i4, true);
            } else {
                ((ViewGroup.MarginLayoutParams) dtbVar2).height = Math.max(this.x, e2.f + this.r + this.s);
                int b4 = e2.b.b();
                if (b4 > 0) {
                    int i8 = ctbVar2.a;
                    int a = ctbVar2.a();
                    int i9 = ((ViewGroup.MarginLayoutParams) dtbVar2).height * b4;
                    b = new ssb();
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
                    b = fbf.b(charSequence, textPaint, ctbVar2.a, ctbVar2.a(), i6, max2, e2.e);
                }
                ssbVarArr[i7] = b;
                arrayList.add(b);
            }
            i7++;
            i4 = 0;
        }
        int[] a3 = fbf.a(this.b, size2, 0, arrayList);
        for (int i10 = 0; i10 < childCount2; i10++) {
            btb e3 = e(i10);
            ssb ssbVar = ssbVarArr[i10];
            if (ssbVar != null) {
                dtb dtbVar3 = e3.a;
                if (e3.b.b() > 0) {
                    i3 = ssbVar.e;
                    ((ViewGroup.MarginLayoutParams) dtbVar3).width = i3;
                } else {
                    ctb ctbVar3 = dtbVar3.b.b;
                    int i11 = 0;
                    for (int max4 = Math.max(0, ctbVar3.a); max4 < Math.min(this.b, ctbVar3.b); max4++) {
                        i11 += a3[max4];
                    }
                    int max5 = Math.max(1, i11 - i6);
                    if (e3.e > max5) {
                        e3.e(htbVar.c(e3.c, max5));
                        ((ViewGroup.MarginLayoutParams) dtbVar3).height = Math.max(this.x, e3.f + this.r + this.s);
                    }
                    i3 = e3.e + i6;
                    ((ViewGroup.MarginLayoutParams) dtbVar3).width = i3;
                }
                j(e3, i3, ((ViewGroup.MarginLayoutParams) dtbVar3).height, true);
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
        itb itbVar = this;
        itbVar.d();
        ysb ysbVar = itbVar.d;
        ysb ysbVar2 = itbVar.c;
        if (ysbVar2 != null && ysbVar != null) {
            ysbVar2.l();
            ysbVar.l();
        }
        itbVar.b = 0;
        int childCount = itbVar.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            itbVar.b = Math.max(itbVar.b, itbVar.e(i7).a.b.b.b);
        }
        itbVar.k(i, true);
        if (itbVar.e == 0) {
            i3 = ysbVar2.i(i);
            if (itbVar.y) {
                i3 = Math.max(i3, View.MeasureSpec.getSize(i));
                ysbVar2.v.a = i3;
                ysbVar2.w.a = -i3;
                ysbVar2.q = false;
                ysbVar2.g();
            }
            itbVar.k(i, false);
            i4 = ysbVar.i(i2);
        } else {
            int i8 = ysbVar.i(i2);
            itbVar.k(i, false);
            i3 = ysbVar2.i(i);
            i4 = i8;
        }
        int max = Math.max(i4, itbVar.getSuggestedMinimumHeight());
        itbVar.setMeasuredDimension(i3, max);
        ysbVar2.v.a = i3;
        ysbVar2.w.a = -i3;
        ysbVar2.q = false;
        ysbVar2.g();
        ysbVar.v.a = max;
        ysbVar.w.a = -max;
        ysbVar.q = false;
        ysbVar.g();
        int[] g = ysbVar2.g();
        int[] g2 = ysbVar.g();
        int[] copyOf = Arrays.copyOf(g2, g2.length);
        ArrayList arrayList = itbVar.K;
        arrayList.clear();
        int i9 = g[g.length - 1];
        int childCount2 = itbVar.getChildCount();
        int i10 = 0;
        while (i10 < childCount2) {
            int i11 = i10;
            btb e = itbVar.e(i11);
            dtb dtbVar = e.a;
            ftb ftbVar = dtbVar.b;
            ftb ftbVar2 = dtbVar.a;
            ctb ctbVar = ftbVar.b;
            ctb ctbVar2 = ftbVar2.b;
            int i12 = childCount2;
            int i13 = g[ctbVar.a];
            int i14 = g2[ctbVar2.a];
            int i15 = g[ctbVar.b];
            int i16 = g2[ctbVar2.b];
            int i17 = i15 - i13;
            int i18 = i16 - i14;
            int i19 = e.k;
            ysb ysbVar3 = ysbVar;
            int i20 = e.l;
            usb a = ftbVar.a(true);
            usb a2 = ftbVar2.a(false);
            en9 f = ysbVar2.f();
            zsb zsbVar = (zsb) ((Object[]) f.d)[((int[]) f.b)[i11]];
            en9 f2 = ysbVar3.f();
            ysb ysbVar4 = ysbVar2;
            zsb zsbVar2 = (zsb) ((Object[]) f2.d)[((int[]) f2.b)[i11]];
            int b = a.b(e, i17 - zsbVar.d(true));
            int b2 = a2.b(e, i18 - zsbVar2.d(true));
            int f3 = itbVar.f(e, true, true);
            int f4 = itbVar.f(e, false, true);
            int f5 = itbVar.f(e, true, false);
            int i21 = f3 + f5;
            int f6 = f4 + itbVar.f(e, false, false);
            int a3 = zsbVar.a(itbVar, e, a, i19 + i21, true);
            itbVar = this;
            int a4 = zsbVar2.a(itbVar, e, a2, i20 + f6, false);
            int c = a.c(i19, i17 - i21);
            int c2 = a2.c(i20, i18 - f6);
            int i22 = i13 + b + a3;
            int i23 = !itbVar.J ? f3 + i22 : ((i9 - c) - f5) - i22;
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
                    ctb ctbVar3 = e.a.a.b;
                    if (ctbVar3.b - ctbVar3.a <= 1) {
                        ArrayList arrayList2 = itbVar.L;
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
            ysbVar = ysbVar3;
            childCount2 = i12;
            ysbVar2 = ysbVar4;
        }
        int size2 = arrayList.size();
        int i27 = 0;
        while (i27 < size2) {
            btb btbVar = (btb) arrayList.get(i27);
            int i28 = btbVar.l;
            int i29 = btbVar.d;
            int i30 = i28 - btbVar.m;
            ArrayList arrayList3 = itbVar.R;
            int size3 = arrayList3.size();
            for (int i31 = i29 + 1; i31 < size3; i31++) {
                btb btbVar2 = (btb) arrayList3.get(i31);
                if (btbVar.a.a.b.a != btbVar2.a.a.b.a) {
                    break;
                }
                int i32 = btbVar.m;
                int i33 = btbVar2.m;
                if (i32 < i33) {
                    z = true;
                    break;
                }
                int i34 = btbVar2.l - i33;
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
                    btb btbVar3 = (btb) arrayList3.get(i35);
                    if (btbVar.a.a.b.a != btbVar3.a.a.b.a) {
                        break;
                    }
                    int i36 = btbVar.m;
                    int i37 = btbVar3.m;
                    if (i36 < i37) {
                        z = true;
                        break;
                    }
                    int i38 = btbVar3.l - i37;
                    if (i38 > 0) {
                        i30 = Math.min(i30, i38);
                    }
                    i35--;
                }
            }
            if (!z) {
                btbVar.l = btbVar.m;
                btbVar.g();
                max -= i30;
                int i39 = btbVar.a.a.b.a;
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
                    btb btbVar4 = (btb) arrayList3.get(i42);
                    if (btbVar == btbVar4) {
                        i5 = i42;
                    } else {
                        int i43 = btbVar.a.a.b.a;
                        int i44 = btbVar4.a.a.b.a;
                        if (i43 == i44) {
                            if (btbVar4.m != btbVar4.l) {
                                arrayList.remove(btbVar4);
                                if (btbVar4.d < i29) {
                                    i41--;
                                }
                                i40--;
                            }
                            int i45 = btbVar4.l - i30;
                            btbVar4.l = i45;
                            i5 = i42;
                            btbVar4.d(btbVar4.k, i45, true);
                        } else {
                            i5 = i42;
                            if (i43 < i44) {
                                btbVar4.q -= i30;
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
        int childCount3 = itbVar.getChildCount();
        for (int i46 = 0; i46 < childCount3; i46++) {
            btb e2 = itbVar.e(i46);
            itbVar.Q.k(e2.b, e2.c());
            e2.n = e2.p;
            e2.o = e2.k;
        }
        itbVar.E = i9;
        itbVar.F = max;
        itbVar.G = copyOf;
        itbVar.setMeasuredDimension(i9, max);
    }

    @Override // android.view.View
    public final void requestLayout() {
        ysb ysbVar;
        super.requestLayout();
        ysb ysbVar2 = this.c;
        if (ysbVar2 == null || (ysbVar = this.d) == null) {
            return;
        }
        ysbVar2.l();
        ysbVar.l();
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
        ysb ysbVar = this.c;
        ysbVar.u = z;
        ysbVar.k();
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
            btb e = e(i3);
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
                btb e2 = e(i9);
                atb atbVar = e2.b;
                int b = atbVar != null ? atbVar.b() : 0;
                if (b > 0) {
                    ctb ctbVar = e2.a.a.b;
                    int max = Math.max(0, ctbVar.a);
                    int min = Math.min(i6, ctbVar.b);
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
                btb e3 = e(i16);
                ctb ctbVar2 = e3.a.a.b;
                int max3 = Math.max(0, Math.min(i6, ctbVar2.a));
                int max4 = Math.max(max3, Math.min(i6, ctbVar2.b));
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
        ysb ysbVar = this.d;
        ysbVar.u = z;
        ysbVar.k();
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
