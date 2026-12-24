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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ovb extends View {
    public static final avb U = new avb(0);
    public static final avb V = new avb(1);
    public static final avb W = new avb(3);
    public static final avb a0 = new avb(4);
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
    public final nvb Q;
    public final ArrayList R;
    public boolean S;
    public final mvb T;
    public final qyb a;
    public int b;
    public final evb c;
    public final evb d;
    public int e;
    public boolean f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public ovb(Context context, nvb nvbVar, qyb qybVar) {
        super(context);
        this.c = new evb(this, true);
        this.d = new evb(this, false);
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
        this.a = qybVar;
        setRowCount(TLObject.FLAG_31);
        setColumnCount(TLObject.FLAG_31);
        setOrientation(0);
        setUseDefaultMargins(false);
        setAlignmentMode(1);
        setRowOrderPreserved(true);
        setColumnOrderPreserved(true);
        this.Q = nvbVar;
        mvb mvbVar = new mvb(this, this);
        this.T = mvbVar;
        cvc.l(this, mvbVar);
    }

    public static void h(String str) {
        throw new IllegalArgumentException(str.concat(". "));
    }

    public static void l(jvb jvbVar, int i, int i2, int i3, int i4) {
        ivb ivbVar = new ivb(i, i2 + i);
        lvb lvbVar = jvbVar.a;
        jvbVar.a = new lvb(lvbVar.a, ivbVar, lvbVar.c, lvbVar.d);
        ivb ivbVar2 = new ivb(i3, i4 + i3);
        lvb lvbVar2 = jvbVar.b;
        jvbVar.b = new lvb(lvbVar2.a, ivbVar2, lvbVar2.c, lvbVar2.d);
    }

    public final void b(int i, int i2, int i3, int i4) {
        ArrayList arrayList = this.R;
        hvb hvbVar = new hvb(this, arrayList.size());
        jvb jvbVar = new jvb();
        ivb ivbVar = new ivb(i2, i4 + i2);
        avb avbVar = a0;
        jvbVar.a = new lvb(false, ivbVar, avbVar, 0.0f);
        jvbVar.b = new lvb(false, new ivb(i, i3 + i), avbVar, 0.0f);
        hvbVar.a = jvbVar;
        hvbVar.j = i2;
        arrayList.add(hvbVar);
        i();
    }

    public final void c(TL_iv.pageTableCell pagetablecell, int i, int i2, int i3) {
        if (i3 == 0) {
            i3 = 1;
        }
        ArrayList arrayList = this.R;
        hvb hvbVar = new hvb(this, arrayList.size());
        hvbVar.c = pagetablecell;
        jvb jvbVar = new jvb();
        int i4 = pagetablecell.rowspan;
        if (i4 == 0) {
            i4 = 1;
        }
        ivb ivbVar = new ivb(i2, i4 + i2);
        avb avbVar = a0;
        jvbVar.a = new lvb(false, ivbVar, avbVar, 0.0f);
        jvbVar.b = new lvb(false, new ivb(i, i3 + i), avbVar, 1.0f);
        hvbVar.a = jvbVar;
        hvbVar.j = i2;
        arrayList.add(hvbVar);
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
            jvb jvbVar = e(i7).a;
            lvb lvbVar = z ? jvbVar.a : jvbVar.b;
            ivb ivbVar = lvbVar.b;
            boolean z2 = lvbVar.a;
            int a = ivbVar.a();
            if (a <= 0 || a > 1024) {
                h("Table row or column span out of bounds");
                throw null;
            }
            if (z2) {
                i5 = ivbVar.a;
            }
            lvb lvbVar2 = z ? jvbVar.b : jvbVar.a;
            ivb ivbVar2 = lvbVar2.b;
            int a2 = ivbVar2.a();
            int i8 = ivbVar2.a;
            if (a2 > 0) {
                th = null;
                if (ivbVar2.a() <= 1024) {
                    boolean z3 = lvbVar2.a;
                    int a3 = ivbVar2.a();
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
                        l(jvbVar, i5, a, i6, a3);
                    } else {
                        l(jvbVar, i6, a3, i5, a);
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
        mvb mvbVar = this.T;
        if (mvbVar == null || !mvbVar.f(motionEvent)) {
            return super.dispatchHoverEvent(motionEvent);
        }
        return true;
    }

    public final hvb e(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.R;
        if (i < arrayList.size()) {
            return (hvb) arrayList.get(i);
        }
        return null;
    }

    public final int f(hvb hvbVar, boolean z, boolean z2) {
        int[] iArr;
        if (this.h == 1) {
            return g(hvbVar, z, z2);
        }
        evb evbVar = z ? this.c : this.d;
        if (z2) {
            if (evbVar.j == null) {
                evbVar.j = new int[evbVar.e() + 1];
            }
            if (!evbVar.k) {
                evbVar.b(true);
                evbVar.k = true;
            }
            iArr = evbVar.j;
        } else {
            if (evbVar.l == null) {
                evbVar.l = new int[evbVar.e() + 1];
            }
            if (!evbVar.m) {
                evbVar.b(false);
                evbVar.m = true;
            }
            iArr = evbVar.l;
        }
        jvb jvbVar = hvbVar.a;
        ivb ivbVar = (z ? jvbVar.b : jvbVar.a).b;
        return iArr[z2 ? ivbVar.a : ivbVar.b];
    }

    public final int g(hvb hvbVar, boolean z, boolean z2) {
        lvb lvbVar;
        evb evbVar;
        jvb jvbVar = hvbVar.a;
        int i = z ? z2 ? ((ViewGroup.MarginLayoutParams) jvbVar).leftMargin : ((ViewGroup.MarginLayoutParams) jvbVar).rightMargin : z2 ? ((ViewGroup.MarginLayoutParams) jvbVar).topMargin : ((ViewGroup.MarginLayoutParams) jvbVar).bottomMargin;
        if (i != Integer.MIN_VALUE) {
            return i;
        }
        if (!this.f) {
            return 0;
        }
        if (z) {
            lvbVar = jvbVar.b;
            evbVar = this.c;
        } else {
            lvbVar = jvbVar.a;
            evbVar = this.d;
        }
        ivb ivbVar = lvbVar.b;
        if ((z && this.J) != z2) {
            return 0;
        }
        evbVar.e();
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
        evb evbVar = this.c;
        evbVar.k();
        evb evbVar2 = this.d;
        evbVar2.k();
        if (evbVar == null || evbVar2 == null) {
            return;
        }
        evbVar.l();
        evbVar2.l();
    }

    public final void j(hvb hvbVar, int i, int i2, boolean z) {
        hvbVar.d(f(hvbVar, true, false) + f(hvbVar, true, true) + i, f(hvbVar, false, false) + f(hvbVar, false, true) + i2, z);
    }

    public final void k(int i, boolean z) {
        int i2;
        int i3;
        TextPaint textPaint;
        CharSequence charSequence;
        yub b;
        nvb nvbVar = this.Q;
        int i4 = 0;
        if (!z || !this.S || this.e != 0) {
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                hvb e = e(i5);
                jvb jvbVar = e.a;
                if (z) {
                    float size = View.MeasureSpec.getSize(i);
                    e.e(nvbVar.c(e.c, this.b == 2 ? ((int) (size / 2.0f)) - (this.w << 2) : (int) (size / 1.5f)));
                    if (e.b != null) {
                        ((ViewGroup.MarginLayoutParams) jvbVar).height = Math.max(this.x, e.f + this.r + this.s);
                        int b2 = e.b.b();
                        i2 = b2 > 0 ? ((ViewGroup.MarginLayoutParams) jvbVar).height * b2 : e.e + (this.w << 1);
                        ((ViewGroup.MarginLayoutParams) jvbVar).width = i2;
                    } else {
                        ((ViewGroup.MarginLayoutParams) jvbVar).width = 0;
                        ((ViewGroup.MarginLayoutParams) jvbVar).height = 0;
                        i2 = 0;
                    }
                    j(e, i2, ((ViewGroup.MarginLayoutParams) jvbVar).height, true);
                } else {
                    boolean z2 = this.e == 0;
                    lvb lvbVar = z2 ? jvbVar.b : jvbVar.a;
                    lvb lvbVar2 = lvb.e;
                    if (lvbVar.a(z2) == a0) {
                        ivb ivbVar = lvbVar.b;
                        int[] g = (z2 ? this.c : this.d).g();
                        int f = (g[ivbVar.b] - g[ivbVar.a]) - (f(e, z2, false) + f(e, z2, true));
                        if (z2) {
                            gvb gvbVar = e.b;
                            int b3 = gvbVar != null ? gvbVar.b() : 0;
                            if (b3 > 0) {
                                int max = Math.max(1, Math.round(f / b3));
                                ((ViewGroup.MarginLayoutParams) jvbVar).height = max;
                                e.m = max;
                            }
                            j(e, f, ((ViewGroup.MarginLayoutParams) jvbVar).height, false);
                        } else {
                            j(e, ((ViewGroup.MarginLayoutParams) jvbVar).width, f, false);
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
        yub[] yubVarArr = new yub[childCount2];
        int i7 = 0;
        while (i7 < childCount2) {
            hvb e2 = e(i7);
            jvb jvbVar2 = e2.a;
            ivb ivbVar2 = jvbVar2.b.b;
            e2.e(nvbVar.c(e2.c, max2));
            if (e2.b == null) {
                ((ViewGroup.MarginLayoutParams) jvbVar2).width = i4;
                ((ViewGroup.MarginLayoutParams) jvbVar2).height = i4;
                j(e2, i4, i4, true);
            } else {
                ((ViewGroup.MarginLayoutParams) jvbVar2).height = Math.max(this.x, e2.f + this.r + this.s);
                int b4 = e2.b.b();
                if (b4 > 0) {
                    int i8 = ivbVar2.a;
                    int a = ivbVar2.a();
                    int i9 = ((ViewGroup.MarginLayoutParams) jvbVar2).height * b4;
                    b = new yub();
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
                    b = lef.b(charSequence, textPaint, ivbVar2.a, ivbVar2.a(), i6, max2, e2.e);
                }
                yubVarArr[i7] = b;
                arrayList.add(b);
            }
            i7++;
            i4 = 0;
        }
        int[] a3 = lef.a(this.b, size2, 0, arrayList);
        for (int i10 = 0; i10 < childCount2; i10++) {
            hvb e3 = e(i10);
            yub yubVar = yubVarArr[i10];
            if (yubVar != null) {
                jvb jvbVar3 = e3.a;
                if (e3.b.b() > 0) {
                    i3 = yubVar.e;
                    ((ViewGroup.MarginLayoutParams) jvbVar3).width = i3;
                } else {
                    ivb ivbVar3 = jvbVar3.b.b;
                    int i11 = 0;
                    for (int max4 = Math.max(0, ivbVar3.a); max4 < Math.min(this.b, ivbVar3.b); max4++) {
                        i11 += a3[max4];
                    }
                    int max5 = Math.max(1, i11 - i6);
                    if (e3.e > max5) {
                        e3.e(nvbVar.c(e3.c, max5));
                        ((ViewGroup.MarginLayoutParams) jvbVar3).height = Math.max(this.x, e3.f + this.r + this.s);
                    }
                    i3 = e3.e + i6;
                    ((ViewGroup.MarginLayoutParams) jvbVar3).width = i3;
                }
                j(e3, i3, ((ViewGroup.MarginLayoutParams) jvbVar3).height, true);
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
        ovb ovbVar = this;
        ovbVar.d();
        evb evbVar = ovbVar.d;
        evb evbVar2 = ovbVar.c;
        if (evbVar2 != null && evbVar != null) {
            evbVar2.l();
            evbVar.l();
        }
        ovbVar.b = 0;
        int childCount = ovbVar.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            ovbVar.b = Math.max(ovbVar.b, ovbVar.e(i7).a.b.b.b);
        }
        ovbVar.k(i, true);
        if (ovbVar.e == 0) {
            i3 = evbVar2.i(i);
            if (ovbVar.y) {
                i3 = Math.max(i3, View.MeasureSpec.getSize(i));
                evbVar2.v.a = i3;
                evbVar2.w.a = -i3;
                evbVar2.q = false;
                evbVar2.g();
            }
            ovbVar.k(i, false);
            i4 = evbVar.i(i2);
        } else {
            int i8 = evbVar.i(i2);
            ovbVar.k(i, false);
            i3 = evbVar2.i(i);
            i4 = i8;
        }
        int max = Math.max(i4, ovbVar.getSuggestedMinimumHeight());
        ovbVar.setMeasuredDimension(i3, max);
        evbVar2.v.a = i3;
        evbVar2.w.a = -i3;
        evbVar2.q = false;
        evbVar2.g();
        evbVar.v.a = max;
        evbVar.w.a = -max;
        evbVar.q = false;
        evbVar.g();
        int[] g = evbVar2.g();
        int[] g2 = evbVar.g();
        int[] copyOf = Arrays.copyOf(g2, g2.length);
        ArrayList arrayList = ovbVar.K;
        arrayList.clear();
        int i9 = g[g.length - 1];
        int childCount2 = ovbVar.getChildCount();
        int i10 = 0;
        while (i10 < childCount2) {
            int i11 = i10;
            hvb e = ovbVar.e(i11);
            jvb jvbVar = e.a;
            lvb lvbVar = jvbVar.b;
            lvb lvbVar2 = jvbVar.a;
            ivb ivbVar = lvbVar.b;
            ivb ivbVar2 = lvbVar2.b;
            int i12 = childCount2;
            int i13 = g[ivbVar.a];
            int i14 = g2[ivbVar2.a];
            int i15 = g[ivbVar.b];
            int i16 = g2[ivbVar2.b];
            int i17 = i15 - i13;
            int i18 = i16 - i14;
            int i19 = e.k;
            evb evbVar3 = evbVar;
            int i20 = e.l;
            avb a = lvbVar.a(true);
            avb a2 = lvbVar2.a(false);
            on9 f = evbVar2.f();
            fvb fvbVar = (fvb) ((Object[]) f.d)[((int[]) f.b)[i11]];
            on9 f2 = evbVar3.f();
            evb evbVar4 = evbVar2;
            fvb fvbVar2 = (fvb) ((Object[]) f2.d)[((int[]) f2.b)[i11]];
            int b = a.b(e, i17 - fvbVar.d(true));
            int b2 = a2.b(e, i18 - fvbVar2.d(true));
            int f3 = ovbVar.f(e, true, true);
            int f4 = ovbVar.f(e, false, true);
            int f5 = ovbVar.f(e, true, false);
            int i21 = f3 + f5;
            int f6 = f4 + ovbVar.f(e, false, false);
            int a3 = fvbVar.a(ovbVar, e, a, i19 + i21, true);
            ovbVar = this;
            int a4 = fvbVar2.a(ovbVar, e, a2, i20 + f6, false);
            int c = a.c(i19, i17 - i21);
            int c2 = a2.c(i20, i18 - f6);
            int i22 = i13 + b + a3;
            int i23 = !ovbVar.J ? f3 + i22 : ((i9 - c) - f5) - i22;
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
                    ivb ivbVar3 = e.a.a.b;
                    if (ivbVar3.b - ivbVar3.a <= 1) {
                        ArrayList arrayList2 = ovbVar.L;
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
            evbVar = evbVar3;
            childCount2 = i12;
            evbVar2 = evbVar4;
        }
        int size2 = arrayList.size();
        int i27 = 0;
        while (i27 < size2) {
            hvb hvbVar = (hvb) arrayList.get(i27);
            int i28 = hvbVar.l;
            int i29 = hvbVar.d;
            int i30 = i28 - hvbVar.m;
            ArrayList arrayList3 = ovbVar.R;
            int size3 = arrayList3.size();
            for (int i31 = i29 + 1; i31 < size3; i31++) {
                hvb hvbVar2 = (hvb) arrayList3.get(i31);
                if (hvbVar.a.a.b.a != hvbVar2.a.a.b.a) {
                    break;
                }
                int i32 = hvbVar.m;
                int i33 = hvbVar2.m;
                if (i32 < i33) {
                    z = true;
                    break;
                }
                int i34 = hvbVar2.l - i33;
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
                    hvb hvbVar3 = (hvb) arrayList3.get(i35);
                    if (hvbVar.a.a.b.a != hvbVar3.a.a.b.a) {
                        break;
                    }
                    int i36 = hvbVar.m;
                    int i37 = hvbVar3.m;
                    if (i36 < i37) {
                        z = true;
                        break;
                    }
                    int i38 = hvbVar3.l - i37;
                    if (i38 > 0) {
                        i30 = Math.min(i30, i38);
                    }
                    i35--;
                }
            }
            if (!z) {
                hvbVar.l = hvbVar.m;
                hvbVar.g();
                max -= i30;
                int i39 = hvbVar.a.a.b.a;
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
                    hvb hvbVar4 = (hvb) arrayList3.get(i42);
                    if (hvbVar == hvbVar4) {
                        i5 = i42;
                    } else {
                        int i43 = hvbVar.a.a.b.a;
                        int i44 = hvbVar4.a.a.b.a;
                        if (i43 == i44) {
                            if (hvbVar4.m != hvbVar4.l) {
                                arrayList.remove(hvbVar4);
                                if (hvbVar4.d < i29) {
                                    i41--;
                                }
                                i40--;
                            }
                            int i45 = hvbVar4.l - i30;
                            hvbVar4.l = i45;
                            i5 = i42;
                            hvbVar4.d(hvbVar4.k, i45, true);
                        } else {
                            i5 = i42;
                            if (i43 < i44) {
                                hvbVar4.q -= i30;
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
        int childCount3 = ovbVar.getChildCount();
        for (int i46 = 0; i46 < childCount3; i46++) {
            hvb e2 = ovbVar.e(i46);
            ovbVar.Q.k(e2.b, e2.c());
            e2.n = e2.p;
            e2.o = e2.k;
        }
        ovbVar.E = i9;
        ovbVar.F = max;
        ovbVar.G = copyOf;
        ovbVar.setMeasuredDimension(i9, max);
    }

    @Override // android.view.View
    public final void requestLayout() {
        evb evbVar;
        super.requestLayout();
        evb evbVar2 = this.c;
        if (evbVar2 == null || (evbVar = this.d) == null) {
            return;
        }
        evbVar2.l();
        evbVar.l();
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
        evb evbVar = this.c;
        evbVar.u = z;
        evbVar.k();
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
            hvb e = e(i3);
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
                hvb e2 = e(i9);
                gvb gvbVar = e2.b;
                int b = gvbVar != null ? gvbVar.b() : 0;
                if (b > 0) {
                    ivb ivbVar = e2.a.a.b;
                    int max = Math.max(0, ivbVar.a);
                    int min = Math.min(i6, ivbVar.b);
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
                hvb e3 = e(i16);
                ivb ivbVar2 = e3.a.a.b;
                int max3 = Math.max(0, Math.min(i6, ivbVar2.a));
                int max4 = Math.max(max3, Math.min(i6, ivbVar2.b));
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
        evb evbVar = this.d;
        evbVar.u = z;
        evbVar.k();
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
