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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class cob extends View {
    public static final onb U = new onb(0);
    public static final onb V = new onb(1);
    public static final onb W = new onb(3);
    public static final onb a0 = new onb(4);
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
    public final bob Q;
    public final ArrayList R;
    public boolean S;
    public final aob T;
    public final erb a;
    public int b;
    public final snb c;
    public final snb d;
    public int e;
    public boolean f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public cob(Context context, bob bobVar, erb erbVar) {
        super(context);
        this.c = new snb(this, true);
        this.d = new snb(this, false);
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
        this.a = erbVar;
        setRowCount(TLObject.FLAG_31);
        setColumnCount(TLObject.FLAG_31);
        setOrientation(0);
        setUseDefaultMargins(false);
        setAlignmentMode(1);
        setRowOrderPreserved(true);
        setColumnOrderPreserved(true);
        this.Q = bobVar;
        aob aobVar = new aob(this, this);
        this.T = aobVar;
        lmc.l(this, aobVar);
    }

    public static void h(String str) {
        throw new IllegalArgumentException(str.concat(". "));
    }

    public static void l(xnb xnbVar, int i, int i2, int i3, int i4) {
        wnb wnbVar = new wnb(i, i2 + i);
        znb znbVar = xnbVar.a;
        xnbVar.a = new znb(znbVar.a, wnbVar, znbVar.c, znbVar.d);
        wnb wnbVar2 = new wnb(i3, i4 + i3);
        znb znbVar2 = xnbVar.b;
        xnbVar.b = new znb(znbVar2.a, wnbVar2, znbVar2.c, znbVar2.d);
    }

    public final void b(int i, int i2, int i3, int i4) {
        ArrayList arrayList = this.R;
        vnb vnbVar = new vnb(this, arrayList.size());
        xnb xnbVar = new xnb();
        wnb wnbVar = new wnb(i2, i4 + i2);
        onb onbVar = a0;
        xnbVar.a = new znb(false, wnbVar, onbVar, 0.0f);
        xnbVar.b = new znb(false, new wnb(i, i3 + i), onbVar, 0.0f);
        vnbVar.a = xnbVar;
        vnbVar.j = i2;
        arrayList.add(vnbVar);
        i();
    }

    public final void c(TL_iv.pageTableCell pagetablecell, int i, int i2, int i3) {
        if (i3 == 0) {
            i3 = 1;
        }
        ArrayList arrayList = this.R;
        vnb vnbVar = new vnb(this, arrayList.size());
        vnbVar.c = pagetablecell;
        xnb xnbVar = new xnb();
        int i4 = pagetablecell.rowspan;
        if (i4 == 0) {
            i4 = 1;
        }
        wnb wnbVar = new wnb(i2, i4 + i2);
        onb onbVar = a0;
        xnbVar.a = new znb(false, wnbVar, onbVar, 0.0f);
        xnbVar.b = new znb(false, new wnb(i, i3 + i), onbVar, 1.0f);
        vnbVar.a = xnbVar;
        vnbVar.j = i2;
        arrayList.add(vnbVar);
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
            xnb xnbVar = e(i7).a;
            znb znbVar = z ? xnbVar.a : xnbVar.b;
            wnb wnbVar = znbVar.b;
            boolean z2 = znbVar.a;
            int a = wnbVar.a();
            if (a <= 0 || a > 1024) {
                h("Table row or column span out of bounds");
                throw null;
            }
            if (z2) {
                i5 = wnbVar.a;
            }
            znb znbVar2 = z ? xnbVar.b : xnbVar.a;
            wnb wnbVar2 = znbVar2.b;
            int a2 = wnbVar2.a();
            int i8 = wnbVar2.a;
            if (a2 > 0) {
                th = null;
                if (wnbVar2.a() <= 1024) {
                    boolean z3 = znbVar2.a;
                    int a3 = wnbVar2.a();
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
                        l(xnbVar, i5, a, i6, a3);
                    } else {
                        l(xnbVar, i6, a3, i5, a);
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
        aob aobVar = this.T;
        if (aobVar == null || !aobVar.f(motionEvent)) {
            return super.dispatchHoverEvent(motionEvent);
        }
        return true;
    }

    public final vnb e(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.R;
        if (i < arrayList.size()) {
            return (vnb) arrayList.get(i);
        }
        return null;
    }

    public final int f(vnb vnbVar, boolean z, boolean z2) {
        int[] iArr;
        if (this.h == 1) {
            return g(vnbVar, z, z2);
        }
        snb snbVar = z ? this.c : this.d;
        if (z2) {
            if (snbVar.j == null) {
                snbVar.j = new int[snbVar.e() + 1];
            }
            if (!snbVar.k) {
                snbVar.b(true);
                snbVar.k = true;
            }
            iArr = snbVar.j;
        } else {
            if (snbVar.l == null) {
                snbVar.l = new int[snbVar.e() + 1];
            }
            if (!snbVar.m) {
                snbVar.b(false);
                snbVar.m = true;
            }
            iArr = snbVar.l;
        }
        xnb xnbVar = vnbVar.a;
        wnb wnbVar = (z ? xnbVar.b : xnbVar.a).b;
        return iArr[z2 ? wnbVar.a : wnbVar.b];
    }

    public final int g(vnb vnbVar, boolean z, boolean z2) {
        znb znbVar;
        snb snbVar;
        xnb xnbVar = vnbVar.a;
        int i = z ? z2 ? ((ViewGroup.MarginLayoutParams) xnbVar).leftMargin : ((ViewGroup.MarginLayoutParams) xnbVar).rightMargin : z2 ? ((ViewGroup.MarginLayoutParams) xnbVar).topMargin : ((ViewGroup.MarginLayoutParams) xnbVar).bottomMargin;
        if (i != Integer.MIN_VALUE) {
            return i;
        }
        if (!this.f) {
            return 0;
        }
        if (z) {
            znbVar = xnbVar.b;
            snbVar = this.c;
        } else {
            znbVar = xnbVar.a;
            snbVar = this.d;
        }
        wnb wnbVar = znbVar.b;
        if ((z && this.J) != z2) {
            return 0;
        }
        snbVar.e();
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
        snb snbVar = this.c;
        snbVar.k();
        snb snbVar2 = this.d;
        snbVar2.k();
        if (snbVar == null || snbVar2 == null) {
            return;
        }
        snbVar.l();
        snbVar2.l();
    }

    public final void j(vnb vnbVar, int i, int i2, boolean z) {
        vnbVar.d(f(vnbVar, true, false) + f(vnbVar, true, true) + i, f(vnbVar, false, false) + f(vnbVar, false, true) + i2, z);
    }

    public final void k(int i, boolean z) {
        int i2;
        int i3;
        TextPaint textPaint;
        CharSequence charSequence;
        mnb b;
        bob bobVar = this.Q;
        int i4 = 0;
        if (!z || !this.S || this.e != 0) {
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                vnb e = e(i5);
                xnb xnbVar = e.a;
                if (z) {
                    float size = View.MeasureSpec.getSize(i);
                    e.e(bobVar.c(e.c, this.b == 2 ? ((int) (size / 2.0f)) - (this.w << 2) : (int) (size / 1.5f)));
                    if (e.b != null) {
                        ((ViewGroup.MarginLayoutParams) xnbVar).height = Math.max(this.x, e.f + this.r + this.s);
                        int b2 = e.b.b();
                        i2 = b2 > 0 ? ((ViewGroup.MarginLayoutParams) xnbVar).height * b2 : e.e + (this.w << 1);
                        ((ViewGroup.MarginLayoutParams) xnbVar).width = i2;
                    } else {
                        ((ViewGroup.MarginLayoutParams) xnbVar).width = 0;
                        ((ViewGroup.MarginLayoutParams) xnbVar).height = 0;
                        i2 = 0;
                    }
                    j(e, i2, ((ViewGroup.MarginLayoutParams) xnbVar).height, true);
                } else {
                    boolean z2 = this.e == 0;
                    znb znbVar = z2 ? xnbVar.b : xnbVar.a;
                    znb znbVar2 = znb.e;
                    if (znbVar.a(z2) == a0) {
                        wnb wnbVar = znbVar.b;
                        int[] g = (z2 ? this.c : this.d).g();
                        int f = (g[wnbVar.b] - g[wnbVar.a]) - (f(e, z2, false) + f(e, z2, true));
                        if (z2) {
                            unb unbVar = e.b;
                            int b3 = unbVar != null ? unbVar.b() : 0;
                            if (b3 > 0) {
                                int max = Math.max(1, Math.round(f / b3));
                                ((ViewGroup.MarginLayoutParams) xnbVar).height = max;
                                e.m = max;
                            }
                            j(e, f, ((ViewGroup.MarginLayoutParams) xnbVar).height, false);
                        } else {
                            j(e, ((ViewGroup.MarginLayoutParams) xnbVar).width, f, false);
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
        mnb[] mnbVarArr = new mnb[childCount2];
        int i7 = 0;
        while (i7 < childCount2) {
            vnb e2 = e(i7);
            xnb xnbVar2 = e2.a;
            wnb wnbVar2 = xnbVar2.b.b;
            e2.e(bobVar.c(e2.c, max2));
            if (e2.b == null) {
                ((ViewGroup.MarginLayoutParams) xnbVar2).width = i4;
                ((ViewGroup.MarginLayoutParams) xnbVar2).height = i4;
                j(e2, i4, i4, true);
            } else {
                ((ViewGroup.MarginLayoutParams) xnbVar2).height = Math.max(this.x, e2.f + this.r + this.s);
                int b4 = e2.b.b();
                if (b4 > 0) {
                    int i8 = wnbVar2.a;
                    int a = wnbVar2.a();
                    int i9 = ((ViewGroup.MarginLayoutParams) xnbVar2).height * b4;
                    b = new mnb();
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
                    b = n5f.b(charSequence, textPaint, wnbVar2.a, wnbVar2.a(), i6, max2, e2.e);
                }
                mnbVarArr[i7] = b;
                arrayList.add(b);
            }
            i7++;
            i4 = 0;
        }
        int[] a3 = n5f.a(this.b, size2, 0, arrayList);
        for (int i10 = 0; i10 < childCount2; i10++) {
            vnb e3 = e(i10);
            mnb mnbVar = mnbVarArr[i10];
            if (mnbVar != null) {
                xnb xnbVar3 = e3.a;
                if (e3.b.b() > 0) {
                    i3 = mnbVar.e;
                    ((ViewGroup.MarginLayoutParams) xnbVar3).width = i3;
                } else {
                    wnb wnbVar3 = xnbVar3.b.b;
                    int i11 = 0;
                    for (int max4 = Math.max(0, wnbVar3.a); max4 < Math.min(this.b, wnbVar3.b); max4++) {
                        i11 += a3[max4];
                    }
                    int max5 = Math.max(1, i11 - i6);
                    if (e3.e > max5) {
                        e3.e(bobVar.c(e3.c, max5));
                        ((ViewGroup.MarginLayoutParams) xnbVar3).height = Math.max(this.x, e3.f + this.r + this.s);
                    }
                    i3 = e3.e + i6;
                    ((ViewGroup.MarginLayoutParams) xnbVar3).width = i3;
                }
                j(e3, i3, ((ViewGroup.MarginLayoutParams) xnbVar3).height, true);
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
        cob cobVar = this;
        cobVar.d();
        snb snbVar = cobVar.d;
        snb snbVar2 = cobVar.c;
        if (snbVar2 != null && snbVar != null) {
            snbVar2.l();
            snbVar.l();
        }
        cobVar.b = 0;
        int childCount = cobVar.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            cobVar.b = Math.max(cobVar.b, cobVar.e(i7).a.b.b.b);
        }
        cobVar.k(i, true);
        if (cobVar.e == 0) {
            i3 = snbVar2.i(i);
            if (cobVar.y) {
                i3 = Math.max(i3, View.MeasureSpec.getSize(i));
                snbVar2.v.a = i3;
                snbVar2.w.a = -i3;
                snbVar2.q = false;
                snbVar2.g();
            }
            cobVar.k(i, false);
            i4 = snbVar.i(i2);
        } else {
            int i8 = snbVar.i(i2);
            cobVar.k(i, false);
            i3 = snbVar2.i(i);
            i4 = i8;
        }
        int max = Math.max(i4, cobVar.getSuggestedMinimumHeight());
        cobVar.setMeasuredDimension(i3, max);
        snbVar2.v.a = i3;
        snbVar2.w.a = -i3;
        snbVar2.q = false;
        snbVar2.g();
        snbVar.v.a = max;
        snbVar.w.a = -max;
        snbVar.q = false;
        snbVar.g();
        int[] g = snbVar2.g();
        int[] g2 = snbVar.g();
        int[] copyOf = Arrays.copyOf(g2, g2.length);
        ArrayList arrayList = cobVar.K;
        arrayList.clear();
        int i9 = g[g.length - 1];
        int childCount2 = cobVar.getChildCount();
        int i10 = 0;
        while (i10 < childCount2) {
            int i11 = i10;
            vnb e = cobVar.e(i11);
            xnb xnbVar = e.a;
            znb znbVar = xnbVar.b;
            znb znbVar2 = xnbVar.a;
            wnb wnbVar = znbVar.b;
            wnb wnbVar2 = znbVar2.b;
            int i12 = childCount2;
            int i13 = g[wnbVar.a];
            int i14 = g2[wnbVar2.a];
            int i15 = g[wnbVar.b];
            int i16 = g2[wnbVar2.b];
            int i17 = i15 - i13;
            int i18 = i16 - i14;
            int i19 = e.k;
            snb snbVar3 = snbVar;
            int i20 = e.l;
            onb a = znbVar.a(true);
            onb a2 = znbVar2.a(false);
            gs9 f = snbVar2.f();
            tnb tnbVar = (tnb) ((Object[]) f.d)[((int[]) f.b)[i11]];
            gs9 f2 = snbVar3.f();
            snb snbVar4 = snbVar2;
            tnb tnbVar2 = (tnb) ((Object[]) f2.d)[((int[]) f2.b)[i11]];
            int b = a.b(e, i17 - tnbVar.d(true));
            int b2 = a2.b(e, i18 - tnbVar2.d(true));
            int f3 = cobVar.f(e, true, true);
            int f4 = cobVar.f(e, false, true);
            int f5 = cobVar.f(e, true, false);
            int i21 = f3 + f5;
            int f6 = f4 + cobVar.f(e, false, false);
            int a3 = tnbVar.a(cobVar, e, a, i19 + i21, true);
            cobVar = this;
            int a4 = tnbVar2.a(cobVar, e, a2, i20 + f6, false);
            int c = a.c(i19, i17 - i21);
            int c2 = a2.c(i20, i18 - f6);
            int i22 = i13 + b + a3;
            int f7 = !cobVar.J ? f3 + i22 : of4.f(i9, c, f5, i22);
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
                    wnb wnbVar3 = e.a.a.b;
                    if (wnbVar3.b - wnbVar3.a <= 1) {
                        ArrayList arrayList2 = cobVar.L;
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
            snbVar = snbVar3;
            childCount2 = i12;
            snbVar2 = snbVar4;
        }
        int size2 = arrayList.size();
        int i26 = 0;
        while (i26 < size2) {
            vnb vnbVar = (vnb) arrayList.get(i26);
            int i27 = vnbVar.l;
            int i28 = vnbVar.d;
            int i29 = i27 - vnbVar.m;
            ArrayList arrayList3 = cobVar.R;
            int size3 = arrayList3.size();
            for (int i30 = i28 + 1; i30 < size3; i30++) {
                vnb vnbVar2 = (vnb) arrayList3.get(i30);
                if (vnbVar.a.a.b.a != vnbVar2.a.a.b.a) {
                    break;
                }
                int i31 = vnbVar.m;
                int i32 = vnbVar2.m;
                if (i31 < i32) {
                    z = true;
                    break;
                }
                int i33 = vnbVar2.l - i32;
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
                    vnb vnbVar3 = (vnb) arrayList3.get(i34);
                    if (vnbVar.a.a.b.a != vnbVar3.a.a.b.a) {
                        break;
                    }
                    int i35 = vnbVar.m;
                    int i36 = vnbVar3.m;
                    if (i35 < i36) {
                        z = true;
                        break;
                    }
                    int i37 = vnbVar3.l - i36;
                    if (i37 > 0) {
                        i29 = Math.min(i29, i37);
                    }
                    i34--;
                }
            }
            if (!z) {
                vnbVar.l = vnbVar.m;
                vnbVar.g();
                max -= i29;
                int i38 = vnbVar.a.a.b.a;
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
                    vnb vnbVar4 = (vnb) arrayList3.get(i41);
                    if (vnbVar == vnbVar4) {
                        i5 = i41;
                    } else {
                        int i42 = vnbVar.a.a.b.a;
                        int i43 = vnbVar4.a.a.b.a;
                        if (i42 == i43) {
                            if (vnbVar4.m != vnbVar4.l) {
                                arrayList.remove(vnbVar4);
                                if (vnbVar4.d < i28) {
                                    i40--;
                                }
                                i39--;
                            }
                            int i44 = vnbVar4.l - i29;
                            vnbVar4.l = i44;
                            i5 = i41;
                            vnbVar4.d(vnbVar4.k, i44, true);
                        } else {
                            i5 = i41;
                            if (i42 < i43) {
                                vnbVar4.q -= i29;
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
        int childCount3 = cobVar.getChildCount();
        for (int i45 = 0; i45 < childCount3; i45++) {
            vnb e2 = cobVar.e(i45);
            cobVar.Q.j(e2.b, e2.c());
            e2.n = e2.p;
            e2.o = e2.k;
        }
        cobVar.E = i9;
        cobVar.F = max;
        cobVar.G = copyOf;
        cobVar.setMeasuredDimension(i9, max);
    }

    @Override // android.view.View
    public final void requestLayout() {
        snb snbVar;
        super.requestLayout();
        snb snbVar2 = this.c;
        if (snbVar2 == null || (snbVar = this.d) == null) {
            return;
        }
        snbVar2.l();
        snbVar.l();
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
        snb snbVar = this.c;
        snbVar.u = z;
        snbVar.k();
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
            vnb e = e(i3);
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
                vnb e2 = e(i9);
                unb unbVar = e2.b;
                int b = unbVar != null ? unbVar.b() : 0;
                if (b > 0) {
                    wnb wnbVar = e2.a.a.b;
                    int max = Math.max(0, wnbVar.a);
                    int min = Math.min(i6, wnbVar.b);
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
                vnb e3 = e(i16);
                wnb wnbVar2 = e3.a.a.b;
                int max3 = Math.max(0, Math.min(i6, wnbVar2.a));
                int max4 = Math.max(max3, Math.min(i6, wnbVar2.b));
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
        snb snbVar = this.d;
        snbVar.u = z;
        snbVar.k();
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
