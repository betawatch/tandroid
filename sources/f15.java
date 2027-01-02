// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.Trace;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class f15 {
    public final /* synthetic */ n15 a;

    public f15(n15 n15Var) {
        this.a = n15Var;
    }

    public final void a() {
        int i;
        n15 n15Var = this.a;
        ArrayList arrayList = n15Var.c;
        ArrayList arrayList2 = n15Var.G;
        long j = n15Var.v;
        long j2 = n15.I;
        if (j != j2) {
            n15Var.v = j2;
            n15Var.f = true;
            i = 32;
        } else {
            i = 0;
        }
        long j3 = eve.wm + fwe.b;
        if (n15Var.u != j3) {
            n15Var.u = j3;
            i |= 16;
        }
        Iterator it = n15Var.n.iterator();
        while (it.hasNext()) {
            if (((a89) it.next()).f0()) {
                n15Var.i++;
            }
        }
        if (i == 0) {
            return;
        }
        if (h3h.a(i, 16)) {
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                l15 l15Var = (l15) arrayList2.get(i2);
                l15Var.a.a(l15Var.b.j());
            }
        }
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            m15 m15Var = (m15) arrayList.get(i3);
            if (h3h.a(i, 32)) {
                d15 d15Var = m15Var.b;
                e25 e25Var = n15.H;
                if (!Objects.equals(d15Var.b, e25Var)) {
                    d15Var.b = e25Var;
                    d15Var.g(e25Var);
                }
            }
            if (h3h.a(i, 16)) {
                m15Var.b.updateColors();
            }
            m15Var.b.invalidateSelf();
            m15Var.a.invalidate();
            m15Var.h = true;
        }
        n15Var.w |= i;
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x017d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b() {
        boolean z;
        ArrayList arrayList;
        wr wrVar;
        int i;
        boolean z2;
        Rect rect;
        boolean z3;
        boolean z4;
        boolean z5;
        n15 n15Var = this.a;
        ArrayList arrayList2 = n15Var.o;
        Trace.beginSection("G.CheckPositions");
        n15Var.A = false;
        RectF rectF = n15Var.e;
        Rect rect2 = n15Var.z;
        Rect rect3 = n15Var.y;
        x15 x15Var = n15Var.D;
        ArrayList arrayList3 = n15Var.c;
        RectF rectF2 = n15Var.x;
        int width = n15Var.m.getWidth();
        int height = n15Var.m.getHeight();
        if (n15Var.B == width && n15Var.C == height) {
            z = false;
        } else {
            n15Var.B = width;
            n15Var.C = height;
            z = true;
        }
        if (n15Var.f) {
            n15Var.f = false;
            z = true;
        }
        int size = arrayList3.size();
        int i2 = 0;
        while (i2 < size) {
            m15 m15Var = (m15) arrayList3.get(i2);
            View view = m15Var.a;
            RectF rectF3 = m15Var.g;
            boolean z6 = z;
            RectF rectF4 = m15Var.f;
            int i3 = size;
            RectF rectF5 = m15Var.d;
            int i4 = i2;
            RectF rectF6 = m15Var.c;
            ArrayList arrayList4 = arrayList2;
            RectF rectF7 = m15Var.e;
            RectF rectF8 = rectF;
            d15 d15Var = m15Var.b;
            ArrayList arrayList5 = arrayList3;
            if (vrf.c(view, n15Var.m, rectF2)) {
                if (rectF6.equals(rectF2)) {
                    z2 = false;
                } else {
                    rectF6.set(rectF2);
                    m15Var.h = true;
                    d15Var.i(rectF6.left, rectF6.top);
                    z2 = true;
                }
                d15Var.b(rect3);
                rectF2.set(rect3);
                if (!rectF5.equals(rectF2)) {
                    rectF5.set(rectF2);
                    m15Var.h = true;
                    z2 = true;
                }
                rectF2.offset(rectF6.left, rectF6.top);
                if (!rectF7.equals(rectF2)) {
                    rectF7.set(rectF2);
                    m15Var.h = true;
                    z2 = true;
                }
                rectF2.set(rectF7);
                rectF2.inset(-d15Var.c(), -d15Var.d());
                if (!rectF4.equals(rectF2)) {
                    rectF4.set(rectF2);
                    m15Var.h = true;
                    z2 = true;
                }
                rectF2.set(rectF7);
                Rect rect4 = d15Var.a;
                rect2.set(rect4);
                if (rect4.isEmpty()) {
                    rect = rect3;
                } else {
                    float f = rect2.left;
                    float f2 = rectF6.left;
                    float f3 = rect2.top;
                    float f4 = rectF6.top;
                    rect = rect3;
                    rectF2.union(f + f2, f3 + f4, rect2.right + f2, rect2.bottom + f4);
                }
                rectF2.inset(-d15Var.c(), -d15Var.d());
                if (rectF3.equals(rectF2)) {
                    z3 = false;
                } else {
                    rectF3.set(rectF2);
                    z3 = true;
                }
                View view2 = m15Var.a;
                if (!rectF7.isEmpty() && view2.isAttachedToWindow()) {
                    float f5 = 0.0f;
                    if (rectF7.intersects(0.0f, 0.0f, width, height) && d15Var.c > 0) {
                        View view3 = view2;
                        while (view3 != null && view3 != n15Var.m) {
                            if (view3.getVisibility() != 0 || view3.getAlpha() <= f5) {
                                break;
                            }
                            Object parent = view3.getParent();
                            view3 = parent instanceof View ? (View) parent : null;
                            f5 = 0.0f;
                        }
                        if (view2.getScaleX() != 0.0f && view2.getScaleY() != 0.0f) {
                            z4 = true;
                            z5 = m15Var.i == z4 || (z4 && !(!z4 && d15Var.e()));
                            if (z5) {
                                m15Var.i = z4;
                                m15Var.h = true;
                                z3 = true;
                                z2 = true;
                            }
                            if ((!z4 || z5) && z3) {
                                z = true;
                                i2 = i4 + 1;
                                size = i3;
                                arrayList2 = arrayList4;
                                rectF = rectF8;
                                arrayList3 = arrayList5;
                                rect3 = rect;
                            } else if (z4 && z2) {
                                n15Var.A = true;
                            }
                        }
                    }
                }
                z4 = false;
                if (m15Var.i == z4) {
                }
                if (z5) {
                }
                if (z4) {
                }
                z = true;
                i2 = i4 + 1;
                size = i3;
                arrayList2 = arrayList4;
                rectF = rectF8;
                arrayList3 = arrayList5;
                rect3 = rect;
            } else {
                rect = rect3;
            }
            z = z6;
            i2 = i4 + 1;
            size = i3;
            arrayList2 = arrayList4;
            rectF = rectF8;
            arrayList3 = arrayList5;
            rect3 = rect;
        }
        ArrayList arrayList6 = arrayList2;
        RectF rectF9 = rectF;
        ArrayList arrayList7 = arrayList3;
        boolean z7 = z;
        if (z7) {
            x15Var.b = 0;
            int size2 = arrayList7.size();
            int i5 = 0;
            while (true) {
                arrayList = arrayList7;
                if (i5 >= size2) {
                    break;
                }
                m15 m15Var2 = (m15) arrayList.get(i5);
                if (m15Var2.i && m15Var2.b.j()) {
                    RectF rectF10 = m15Var2.g;
                    x15Var.a(rectF10.left, rectF10.top, rectF10.right, rectF10.bottom);
                }
                i5++;
                arrayList7 = arrayList;
            }
            if (!rectF9.isEmpty()) {
                x15Var.a(rectF9.left, rectF9.top, rectF9.right, rectF9.bottom);
            }
            z15 z15Var = n15Var.d;
            x15 x15Var2 = n15Var.E;
            z15Var.getClass();
            if (x15Var == x15Var2) {
                ld6.l("positions and output must be different arrays");
                return;
            }
            x15Var2.b = 0;
            y15 y15Var = z15Var.a;
            boolean z8 = y15Var.b;
            float f6 = y15Var.a;
            if (z8) {
                f6 *= pm.p;
            }
            z15Var.c = f6;
            y15 y15Var2 = z15Var.b;
            boolean z9 = y15Var2.b;
            float f7 = y15Var2.a;
            if (z9) {
                f7 *= pm.p;
            }
            z15Var.d = f7;
            int i6 = x15Var.b;
            for (int i7 = 0; i7 < i6; i7++) {
                RectF c = x15Var.c(i7);
                float f8 = c.left;
                float f9 = c.top;
                float f10 = c.right;
                float f11 = f9;
                float f12 = f8;
                float f13 = c.bottom;
                int i8 = 0;
                while (i8 < x15Var2.b) {
                    RectF c2 = x15Var2.c(i8);
                    float f14 = c2.left;
                    float f15 = c2.right;
                    float f16 = z15Var.c;
                    if (f10 >= f14 ? f15 >= f12 || f12 - f15 <= f16 : f14 - f10 <= f16) {
                        float f17 = c2.top;
                        float f18 = c2.bottom;
                        i = i6;
                        float f19 = z15Var.d;
                        if (f13 >= f17 ? f18 >= f11 || f11 - f18 <= f19 : f17 - f13 <= f19) {
                            if (f14 < f12) {
                                f12 = f14;
                            }
                            if (f17 < f11) {
                                f11 = f17;
                            }
                            if (f15 > f10) {
                                f10 = f15;
                            }
                            if (f18 > f13) {
                                f13 = f18;
                            }
                            x15Var2.d(i8);
                            i8 = 0;
                            i6 = i;
                        }
                    } else {
                        i = i6;
                    }
                    i8++;
                    i6 = i;
                }
                x15Var2.a(f12, f11, f10, f13);
            }
            int i9 = x15Var2.b;
            for (int i10 = 1; i10 < i9; i10++) {
                RectF c3 = x15Var2.c(i10);
                float f20 = c3.left;
                float f21 = c3.top;
                float f22 = c3.right;
                float f23 = c3.bottom;
                int i11 = i10 - 1;
                while (i11 >= 0) {
                    RectF c4 = x15Var2.c(i11);
                    float f24 = c4.top;
                    float f25 = c4.left;
                    int compare = Float.compare(f24, f21);
                    if (compare == 0) {
                        compare = Float.compare(f25, f20);
                    }
                    if (compare > 0) {
                        x15Var2.c(i11 + 1).set(c4);
                        i11--;
                    }
                }
                x15Var2.c(i11 + 1).set(f20, f21, f22, f23);
            }
        } else {
            arrayList = arrayList7;
        }
        Trace.endSection();
        int i12 = n15Var.w;
        n15Var.w = 0;
        if (z7) {
            i12 |= 4;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            int size3 = arrayList6.size();
            int i13 = 0;
            while (i13 < size3) {
                ArrayList arrayList8 = arrayList6;
                kr3 kr3Var = (kr3) arrayList8.get(i13);
                if (kr3Var.e) {
                    kr3Var.e = false;
                    n15Var.i++;
                }
                i13++;
                arrayList6 = arrayList8;
            }
        }
        lz1 lz1Var = n15Var.p;
        if (lz1Var != null && (wrVar = n15Var.q) != null) {
            wrVar.a = 0;
            f12 f12Var = lz1Var.b;
            ArrayList arrayList9 = f12Var.h4;
            if (f12Var.d != null) {
                wrVar.a(f12Var.i3.a);
                int childCount = f12Var.d.getChildCount();
                for (int i14 = 0; i14 < childCount; i14++) {
                    View childAt = f12Var.d.getChildAt(i14);
                    if (childAt instanceof t02) {
                        t02 t02Var = (t02) childAt;
                        wrVar.a(i14);
                        wrVar.c(t02Var);
                        if (t02Var.getVisibility() == 0 && t02Var.getAlpha() > 0.0f) {
                            arrayList9.clear();
                            t02Var.j(arrayList9);
                            int size4 = arrayList9.size();
                            for (int i15 = 0; i15 < size4; i15++) {
                                wrVar.c((View) arrayList9.get(i15));
                            }
                            arrayList9.clear();
                            t02Var.b0(wrVar);
                        }
                    }
                }
            }
            wr wrVar2 = n15Var.q;
            boolean z10 = wrVar2.a != wrVar2.b;
            if (!z10) {
                int i16 = 0;
                while (true) {
                    if (i16 >= wrVar2.a) {
                        break;
                    }
                    if (Float.floatToRawIntBits(((float[]) wrVar2.c)[i16]) != Float.floatToRawIntBits(((float[]) wrVar2.d)[i16])) {
                        z10 = true;
                        break;
                    }
                    i16++;
                }
            }
            float[] fArr = (float[]) wrVar2.d;
            float[] fArr2 = (float[]) wrVar2.c;
            wrVar2.d = fArr2;
            if (fArr.length < fArr2.length) {
                fArr = new float[fArr2.length];
            }
            wrVar2.c = fArr;
            wrVar2.b = wrVar2.a;
            if (z10) {
                n15Var.i++;
            }
        }
        long j = n15Var.t;
        long j2 = n15Var.i;
        if (j != j2) {
            n15Var.t = j2;
            i12 |= 8;
        }
        long j3 = n15Var.s;
        long j4 = n15Var.h;
        if (j3 != j4) {
            n15Var.s = j4;
            i12 |= 2;
        }
        long j5 = n15Var.r;
        long j6 = n15Var.g;
        if (j5 != j6) {
            n15Var.r = j6;
            i12 |= 1;
        }
        if (i12 != 0) {
            Trace.beginSection("G.Listeners");
            j15 j15Var = n15Var.a;
            if (j15Var != null) {
                j15Var.s(i12);
            }
            Trace.endSection();
        } else if (!n15Var.A) {
            return;
        }
        boolean a = h3h.a(i12, 4);
        boolean z11 = h3h.a(i12, 1) || h3h.a(i12, 2);
        Trace.beginSection("G.UpdateDisplayLists");
        int size5 = arrayList.size();
        for (int i17 = 0; i17 < size5; i17++) {
            m15 m15Var3 = (m15) arrayList.get(i17);
            boolean z12 = m15Var3.i;
            d15 d15Var2 = m15Var3.b;
            if (z12 && (m15Var3.h || a || z11)) {
                m15Var3.h = false;
                if (d15Var2.j()) {
                    d15Var2.a();
                } else {
                    d15Var2.invalidateSelf();
                    m15Var3.a.invalidate();
                }
            }
        }
        Trace.endSection();
    }
}
