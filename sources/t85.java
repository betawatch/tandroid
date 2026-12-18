// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.Trace;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class t85 {
    public final /* synthetic */ b95 a;

    public t85(b95 b95Var) {
        this.a = b95Var;
    }

    public final void a() {
        int i;
        b95 b95Var = this.a;
        ArrayList arrayList = b95Var.c;
        ArrayList arrayList2 = b95Var.G;
        long j = b95Var.v;
        long j2 = b95.I;
        if (j != j2) {
            b95Var.v = j2;
            b95Var.f = true;
            i = 32;
        } else {
            i = 0;
        }
        long j3 = j6c.wm + m7c.b;
        if (b95Var.u != j3) {
            b95Var.u = j3;
            i |= 16;
        }
        Iterator it = b95Var.n.iterator();
        while (it.hasNext()) {
            if (((bn9) it.next()).f0()) {
                b95Var.i++;
            }
        }
        if (i == 0) {
            return;
        }
        if (dfe.a(i, 16)) {
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                z85 z85Var = (z85) arrayList2.get(i2);
                z85Var.a.a(z85Var.b.h());
            }
        }
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            a95 a95Var = (a95) arrayList.get(i3);
            if (dfe.a(i, 32)) {
                r85 r85Var = a95Var.b;
                s95 s95Var = b95.H;
                if (!Objects.equals(r85Var.b, s95Var)) {
                    r85Var.b = s95Var;
                    r85Var.g(s95Var);
                }
            }
            if (dfe.a(i, 16)) {
                a95Var.b.updateColors();
            }
            a95Var.b.invalidateSelf();
            a95Var.a.invalidate();
            a95Var.h = true;
        }
        b95Var.w |= i;
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x017d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b() {
        boolean z;
        ArrayList arrayList;
        jr jrVar;
        int i;
        boolean z2;
        Rect rect;
        boolean z3;
        boolean z4;
        boolean z5;
        b95 b95Var = this.a;
        ArrayList arrayList2 = b95Var.o;
        Trace.beginSection("G.CheckPositions");
        b95Var.A = false;
        RectF rectF = b95Var.e;
        Rect rect2 = b95Var.z;
        Rect rect3 = b95Var.y;
        l95 l95Var = b95Var.D;
        ArrayList arrayList3 = b95Var.c;
        RectF rectF2 = b95Var.x;
        int width = b95Var.m.getWidth();
        int height = b95Var.m.getHeight();
        if (b95Var.B == width && b95Var.C == height) {
            z = false;
        } else {
            b95Var.B = width;
            b95Var.C = height;
            z = true;
        }
        if (b95Var.f) {
            b95Var.f = false;
            z = true;
        }
        int size = arrayList3.size();
        int i2 = 0;
        while (i2 < size) {
            a95 a95Var = (a95) arrayList3.get(i2);
            View view = a95Var.a;
            RectF rectF3 = a95Var.g;
            boolean z6 = z;
            RectF rectF4 = a95Var.f;
            int i3 = size;
            RectF rectF5 = a95Var.d;
            int i4 = i2;
            RectF rectF6 = a95Var.c;
            ArrayList arrayList4 = arrayList2;
            RectF rectF7 = a95Var.e;
            RectF rectF8 = rectF;
            r85 r85Var = a95Var.b;
            ArrayList arrayList5 = arrayList3;
            if (s3d.c(view, b95Var.m, rectF2)) {
                if (rectF6.equals(rectF2)) {
                    z2 = false;
                } else {
                    rectF6.set(rectF2);
                    a95Var.h = true;
                    r85Var.i(rectF6.left, rectF6.top);
                    z2 = true;
                }
                r85Var.b(rect3);
                rectF2.set(rect3);
                if (!rectF5.equals(rectF2)) {
                    rectF5.set(rectF2);
                    a95Var.h = true;
                    z2 = true;
                }
                rectF2.offset(rectF6.left, rectF6.top);
                if (!rectF7.equals(rectF2)) {
                    rectF7.set(rectF2);
                    a95Var.h = true;
                    z2 = true;
                }
                rectF2.set(rectF7);
                rectF2.inset(-r85Var.c(), -r85Var.d());
                if (!rectF4.equals(rectF2)) {
                    rectF4.set(rectF2);
                    a95Var.h = true;
                    z2 = true;
                }
                rectF2.set(rectF7);
                Rect rect4 = r85Var.a;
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
                rectF2.inset(-r85Var.c(), -r85Var.d());
                if (rectF3.equals(rectF2)) {
                    z3 = false;
                } else {
                    rectF3.set(rectF2);
                    z3 = true;
                }
                View view2 = a95Var.a;
                if (!rectF7.isEmpty() && view2.isAttachedToWindow()) {
                    float f5 = 0.0f;
                    if (rectF7.intersects(0.0f, 0.0f, width, height) && r85Var.c > 0) {
                        View view3 = view2;
                        while (view3 != null && view3 != b95Var.m) {
                            if (view3.getVisibility() != 0 || view3.getAlpha() <= f5) {
                                break;
                            }
                            Object parent = view3.getParent();
                            view3 = parent instanceof View ? (View) parent : null;
                            f5 = 0.0f;
                        }
                        if (view2.getScaleX() != 0.0f && view2.getScaleY() != 0.0f) {
                            z4 = true;
                            z5 = a95Var.i == z4 || (z4 && !(!z4 && r85Var.e()));
                            if (z5) {
                                a95Var.i = z4;
                                a95Var.h = true;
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
                                b95Var.A = true;
                            }
                        }
                    }
                }
                z4 = false;
                if (a95Var.i == z4) {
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
            l95Var.b = 0;
            int size2 = arrayList7.size();
            int i5 = 0;
            while (true) {
                arrayList = arrayList7;
                if (i5 >= size2) {
                    break;
                }
                a95 a95Var2 = (a95) arrayList.get(i5);
                if (a95Var2.i && a95Var2.b.j()) {
                    RectF rectF10 = a95Var2.g;
                    l95Var.a(rectF10.left, rectF10.top, rectF10.right, rectF10.bottom);
                }
                i5++;
                arrayList7 = arrayList;
            }
            if (!rectF9.isEmpty()) {
                l95Var.a(rectF9.left, rectF9.top, rectF9.right, rectF9.bottom);
            }
            n95 n95Var = b95Var.d;
            l95 l95Var2 = b95Var.E;
            n95Var.getClass();
            if (l95Var == l95Var2) {
                nn6.k("positions and output must be different arrays");
                return;
            }
            l95Var2.b = 0;
            m95 m95Var = n95Var.a;
            boolean z8 = m95Var.b;
            float f6 = m95Var.a;
            if (z8) {
                f6 *= cm.p;
            }
            n95Var.c = f6;
            m95 m95Var2 = n95Var.b;
            boolean z9 = m95Var2.b;
            float f7 = m95Var2.a;
            if (z9) {
                f7 *= cm.p;
            }
            n95Var.d = f7;
            int i6 = l95Var.b;
            for (int i7 = 0; i7 < i6; i7++) {
                RectF c = l95Var.c(i7);
                float f8 = c.left;
                float f9 = c.top;
                float f10 = c.right;
                float f11 = f9;
                float f12 = f8;
                float f13 = c.bottom;
                int i8 = 0;
                while (i8 < l95Var2.b) {
                    RectF c2 = l95Var2.c(i8);
                    float f14 = c2.left;
                    float f15 = c2.right;
                    float f16 = n95Var.c;
                    if (f10 >= f14 ? f15 >= f12 || f12 - f15 <= f16 : f14 - f10 <= f16) {
                        float f17 = c2.top;
                        float f18 = c2.bottom;
                        i = i6;
                        float f19 = n95Var.d;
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
                            l95Var2.d(i8);
                            i8 = 0;
                            i6 = i;
                        }
                    } else {
                        i = i6;
                    }
                    i8++;
                    i6 = i;
                }
                l95Var2.a(f12, f11, f10, f13);
            }
            int i9 = l95Var2.b;
            for (int i10 = 1; i10 < i9; i10++) {
                RectF c3 = l95Var2.c(i10);
                float f20 = c3.left;
                float f21 = c3.top;
                float f22 = c3.right;
                float f23 = c3.bottom;
                int i11 = i10 - 1;
                while (i11 >= 0) {
                    RectF c4 = l95Var2.c(i11);
                    float f24 = c4.top;
                    float f25 = c4.left;
                    int compare = Float.compare(f24, f21);
                    if (compare == 0) {
                        compare = Float.compare(f25, f20);
                    }
                    if (compare > 0) {
                        l95Var2.c(i11 + 1).set(c4);
                        i11--;
                    }
                }
                l95Var2.c(i11 + 1).set(f20, f21, f22, f23);
            }
        } else {
            arrayList = arrayList7;
        }
        Trace.endSection();
        int i12 = b95Var.w;
        b95Var.w = 0;
        if (z7) {
            i12 |= 4;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            int size3 = arrayList6.size();
            int i13 = 0;
            while (i13 < size3) {
                ArrayList arrayList8 = arrayList6;
                jw3 jw3Var = (jw3) arrayList8.get(i13);
                if (jw3Var.e) {
                    jw3Var.e = false;
                    b95Var.i++;
                }
                i13++;
                arrayList6 = arrayList8;
            }
        }
        g22 g22Var = b95Var.p;
        if (g22Var != null && (jrVar = b95Var.q) != null) {
            jrVar.a = 0;
            d42 d42Var = g22Var.b;
            ArrayList arrayList9 = d42Var.h4;
            if (d42Var.d != null) {
                jrVar.a(d42Var.i3.a);
                int childCount = d42Var.d.getChildCount();
                for (int i14 = 0; i14 < childCount; i14++) {
                    View childAt = d42Var.d.getChildAt(i14);
                    if (childAt instanceof r32) {
                        r32 r32Var = (r32) childAt;
                        jrVar.a(i14);
                        jrVar.c(r32Var);
                        if (r32Var.getVisibility() == 0 && r32Var.getAlpha() > 0.0f) {
                            arrayList9.clear();
                            r32Var.j(arrayList9);
                            int size4 = arrayList9.size();
                            for (int i15 = 0; i15 < size4; i15++) {
                                jrVar.c((View) arrayList9.get(i15));
                            }
                            arrayList9.clear();
                            r32Var.b0(jrVar);
                        }
                    }
                }
            }
            jr jrVar2 = b95Var.q;
            boolean z10 = jrVar2.a != jrVar2.b;
            if (!z10) {
                int i16 = 0;
                while (true) {
                    if (i16 >= jrVar2.a) {
                        break;
                    }
                    if (Float.floatToRawIntBits(((float[]) jrVar2.c)[i16]) != Float.floatToRawIntBits(((float[]) jrVar2.d)[i16])) {
                        z10 = true;
                        break;
                    }
                    i16++;
                }
            }
            float[] fArr = (float[]) jrVar2.d;
            float[] fArr2 = (float[]) jrVar2.c;
            jrVar2.d = fArr2;
            if (fArr.length < fArr2.length) {
                fArr = new float[fArr2.length];
            }
            jrVar2.c = fArr;
            jrVar2.b = jrVar2.a;
            if (z10) {
                b95Var.i++;
            }
        }
        long j = b95Var.t;
        long j2 = b95Var.i;
        if (j != j2) {
            b95Var.t = j2;
            i12 |= 8;
        }
        long j3 = b95Var.s;
        long j4 = b95Var.h;
        if (j3 != j4) {
            b95Var.s = j4;
            i12 |= 2;
        }
        long j5 = b95Var.r;
        long j6 = b95Var.g;
        if (j5 != j6) {
            b95Var.r = j6;
            i12 |= 1;
        }
        if (i12 != 0) {
            Trace.beginSection("G.Listeners");
            x85 x85Var = b95Var.a;
            if (x85Var != null) {
                x85Var.r(i12);
            }
            Trace.endSection();
        } else if (!b95Var.A) {
            return;
        }
        boolean a = dfe.a(i12, 4);
        boolean z11 = dfe.a(i12, 1) || dfe.a(i12, 2);
        Trace.beginSection("G.UpdateDisplayLists");
        int size5 = arrayList.size();
        for (int i17 = 0; i17 < size5; i17++) {
            a95 a95Var3 = (a95) arrayList.get(i17);
            boolean z12 = a95Var3.i;
            r85 r85Var2 = a95Var3.b;
            if (z12 && (a95Var3.h || a || z11)) {
                a95Var3.h = false;
                if (r85Var2.j()) {
                    r85Var2.a();
                } else {
                    r85Var2.invalidateSelf();
                    a95Var3.a.invalidate();
                }
            }
        }
        Trace.endSection();
    }
}
