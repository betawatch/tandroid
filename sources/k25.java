// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.Trace;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class k25 {
    public final /* synthetic */ t25 a;

    public k25(t25 t25Var) {
        this.a = t25Var;
    }

    public final void a() {
        int i;
        t25 t25Var = this.a;
        ArrayList arrayList = t25Var.c;
        ArrayList arrayList2 = t25Var.G;
        long j = t25Var.v;
        long j2 = t25.I;
        if (j != j2) {
            t25Var.v = j2;
            t25Var.f = true;
            i = 32;
        } else {
            i = 0;
        }
        long j3 = svb.Cm + qwb.b;
        if (t25Var.u != j3) {
            t25Var.u = j3;
            i |= 16;
        }
        Iterator it = t25Var.n.iterator();
        while (it.hasNext()) {
            if (((ce9) it.next()).d0()) {
                t25Var.i++;
            }
        }
        if (i == 0) {
            return;
        }
        if (v1e.a(i, 16)) {
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                r25 r25Var = (r25) arrayList2.get(i2);
                r25Var.a.a(r25Var.b.i());
            }
        }
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            s25 s25Var = (s25) arrayList.get(i3);
            if (v1e.a(i, 32)) {
                i25 i25Var = s25Var.b;
                k35 k35Var = t25.H;
                if (!Objects.equals(i25Var.b, k35Var)) {
                    i25Var.b = k35Var;
                    i25Var.g(k35Var);
                }
            }
            if (v1e.a(i, 16)) {
                s25Var.b.updateColors();
            }
            s25Var.b.invalidateSelf();
            s25Var.a.invalidate();
            s25Var.h = true;
        }
        t25Var.w |= i;
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x017d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b() {
        boolean z;
        ArrayList arrayList;
        ar arVar;
        int i;
        boolean z2;
        Rect rect;
        boolean z3;
        boolean z4;
        boolean z5;
        t25 t25Var = this.a;
        ArrayList arrayList2 = t25Var.o;
        Trace.beginSection("G.CheckPositions");
        t25Var.A = false;
        RectF rectF = t25Var.e;
        Rect rect2 = t25Var.z;
        Rect rect3 = t25Var.y;
        d35 d35Var = t25Var.D;
        ArrayList arrayList3 = t25Var.c;
        RectF rectF2 = t25Var.x;
        int width = t25Var.m.getWidth();
        int height = t25Var.m.getHeight();
        if (t25Var.B == width && t25Var.C == height) {
            z = false;
        } else {
            t25Var.B = width;
            t25Var.C = height;
            z = true;
        }
        if (t25Var.f) {
            t25Var.f = false;
            z = true;
        }
        int size = arrayList3.size();
        int i2 = 0;
        while (i2 < size) {
            s25 s25Var = (s25) arrayList3.get(i2);
            View view = s25Var.a;
            RectF rectF3 = s25Var.g;
            boolean z6 = z;
            RectF rectF4 = s25Var.f;
            int i3 = size;
            RectF rectF5 = s25Var.d;
            int i4 = i2;
            RectF rectF6 = s25Var.c;
            ArrayList arrayList4 = arrayList2;
            RectF rectF7 = s25Var.e;
            RectF rectF8 = rectF;
            i25 i25Var = s25Var.b;
            ArrayList arrayList5 = arrayList3;
            if (wqc.c(view, t25Var.m, rectF2)) {
                if (rectF6.equals(rectF2)) {
                    z2 = false;
                } else {
                    rectF6.set(rectF2);
                    s25Var.h = true;
                    i25Var.i(rectF6.left, rectF6.top);
                    z2 = true;
                }
                i25Var.b(rect3);
                rectF2.set(rect3);
                if (!rectF5.equals(rectF2)) {
                    rectF5.set(rectF2);
                    s25Var.h = true;
                    z2 = true;
                }
                rectF2.offset(rectF6.left, rectF6.top);
                if (!rectF7.equals(rectF2)) {
                    rectF7.set(rectF2);
                    s25Var.h = true;
                    z2 = true;
                }
                rectF2.set(rectF7);
                rectF2.inset(-i25Var.c(), -i25Var.d());
                if (!rectF4.equals(rectF2)) {
                    rectF4.set(rectF2);
                    s25Var.h = true;
                    z2 = true;
                }
                rectF2.set(rectF7);
                Rect rect4 = i25Var.a;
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
                rectF2.inset(-i25Var.c(), -i25Var.d());
                if (rectF3.equals(rectF2)) {
                    z3 = false;
                } else {
                    rectF3.set(rectF2);
                    z3 = true;
                }
                View view2 = s25Var.a;
                if (!rectF7.isEmpty() && view2.isAttachedToWindow()) {
                    float f5 = 0.0f;
                    if (rectF7.intersects(0.0f, 0.0f, width, height) && i25Var.c > 0) {
                        View view3 = view2;
                        while (view3 != null && view3 != t25Var.m) {
                            if (view3.getVisibility() != 0 || view3.getAlpha() <= f5) {
                                break;
                            }
                            Object parent = view3.getParent();
                            view3 = parent instanceof View ? (View) parent : null;
                            f5 = 0.0f;
                        }
                        if (view2.getScaleX() != 0.0f && view2.getScaleY() != 0.0f) {
                            z4 = true;
                            z5 = s25Var.i == z4 || (z4 && !(!z4 && i25Var.e()));
                            if (z5) {
                                s25Var.i = z4;
                                s25Var.h = true;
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
                                t25Var.A = true;
                            }
                        }
                    }
                }
                z4 = false;
                if (s25Var.i == z4) {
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
            d35Var.b = 0;
            int size2 = arrayList7.size();
            int i5 = 0;
            while (true) {
                arrayList = arrayList7;
                if (i5 >= size2) {
                    break;
                }
                s25 s25Var2 = (s25) arrayList.get(i5);
                if (s25Var2.i && s25Var2.b.j()) {
                    RectF rectF10 = s25Var2.g;
                    d35Var.a(rectF10.left, rectF10.top, rectF10.right, rectF10.bottom);
                }
                i5++;
                arrayList7 = arrayList;
            }
            if (!rectF9.isEmpty()) {
                d35Var.a(rectF9.left, rectF9.top, rectF9.right, rectF9.bottom);
            }
            f35 f35Var = t25Var.d;
            d35 d35Var2 = t25Var.E;
            f35Var.getClass();
            if (d35Var == d35Var2) {
                eg6.i("positions and output must be different arrays");
                return;
            }
            d35Var2.b = 0;
            e35 e35Var = f35Var.a;
            boolean z8 = e35Var.b;
            float f6 = e35Var.a;
            if (z8) {
                f6 *= ul.p;
            }
            f35Var.c = f6;
            e35 e35Var2 = f35Var.b;
            boolean z9 = e35Var2.b;
            float f7 = e35Var2.a;
            if (z9) {
                f7 *= ul.p;
            }
            f35Var.d = f7;
            int i6 = d35Var.b;
            for (int i7 = 0; i7 < i6; i7++) {
                RectF c = d35Var.c(i7);
                float f8 = c.left;
                float f9 = c.top;
                float f10 = c.right;
                float f11 = f9;
                float f12 = f8;
                float f13 = c.bottom;
                int i8 = 0;
                while (i8 < d35Var2.b) {
                    RectF c2 = d35Var2.c(i8);
                    float f14 = c2.left;
                    float f15 = c2.right;
                    float f16 = f35Var.c;
                    if (f10 >= f14 ? f15 >= f12 || f12 - f15 <= f16 : f14 - f10 <= f16) {
                        float f17 = c2.top;
                        float f18 = c2.bottom;
                        i = i6;
                        float f19 = f35Var.d;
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
                            d35Var2.d(i8);
                            i8 = 0;
                            i6 = i;
                        }
                    } else {
                        i = i6;
                    }
                    i8++;
                    i6 = i;
                }
                d35Var2.a(f12, f11, f10, f13);
            }
            int i9 = d35Var2.b;
            for (int i10 = 1; i10 < i9; i10++) {
                RectF c3 = d35Var2.c(i10);
                float f20 = c3.left;
                float f21 = c3.top;
                float f22 = c3.right;
                float f23 = c3.bottom;
                int i11 = i10 - 1;
                while (i11 >= 0) {
                    RectF c4 = d35Var2.c(i11);
                    float f24 = c4.top;
                    float f25 = c4.left;
                    int compare = Float.compare(f24, f21);
                    if (compare == 0) {
                        compare = Float.compare(f25, f20);
                    }
                    if (compare > 0) {
                        d35Var2.c(i11 + 1).set(c4);
                        i11--;
                    }
                }
                d35Var2.c(i11 + 1).set(f20, f21, f22, f23);
            }
        } else {
            arrayList = arrayList7;
        }
        Trace.endSection();
        int i12 = t25Var.w;
        t25Var.w = 0;
        if (z7) {
            i12 |= 4;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            int size3 = arrayList6.size();
            int i13 = 0;
            while (i13 < size3) {
                ArrayList arrayList8 = arrayList6;
                at3 at3Var = (at3) arrayList8.get(i13);
                if (at3Var.e) {
                    at3Var.e = false;
                    t25Var.i++;
                }
                i13++;
                arrayList6 = arrayList8;
            }
        }
        d12 d12Var = t25Var.p;
        if (d12Var != null && (arVar = t25Var.q) != null) {
            arVar.a = 0;
            b32 b32Var = d12Var.b;
            ArrayList arrayList9 = b32Var.e4;
            if (b32Var.d != null) {
                arVar.a(b32Var.f3.a);
                int childCount = b32Var.d.getChildCount();
                for (int i14 = 0; i14 < childCount; i14++) {
                    View childAt = b32Var.d.getChildAt(i14);
                    if (childAt instanceof p22) {
                        p22 p22Var = (p22) childAt;
                        arVar.a(i14);
                        arVar.c(p22Var);
                        if (p22Var.getVisibility() == 0 && p22Var.getAlpha() > 0.0f) {
                            arrayList9.clear();
                            p22Var.j(arrayList9);
                            int size4 = arrayList9.size();
                            for (int i15 = 0; i15 < size4; i15++) {
                                arVar.c((View) arrayList9.get(i15));
                            }
                            arrayList9.clear();
                            p22Var.b0(arVar);
                        }
                    }
                }
            }
            ar arVar2 = t25Var.q;
            boolean z10 = arVar2.a != arVar2.b;
            if (!z10) {
                int i16 = 0;
                while (true) {
                    if (i16 >= arVar2.a) {
                        break;
                    }
                    if (Float.floatToRawIntBits(((float[]) arVar2.c)[i16]) != Float.floatToRawIntBits(((float[]) arVar2.d)[i16])) {
                        z10 = true;
                        break;
                    }
                    i16++;
                }
            }
            float[] fArr = (float[]) arVar2.d;
            float[] fArr2 = (float[]) arVar2.c;
            arVar2.d = fArr2;
            if (fArr.length < fArr2.length) {
                fArr = new float[fArr2.length];
            }
            arVar2.c = fArr;
            arVar2.b = arVar2.a;
            if (z10) {
                t25Var.i++;
            }
        }
        long j = t25Var.t;
        long j2 = t25Var.i;
        if (j != j2) {
            t25Var.t = j2;
            i12 |= 8;
        }
        long j3 = t25Var.s;
        long j4 = t25Var.h;
        if (j3 != j4) {
            t25Var.s = j4;
            i12 |= 2;
        }
        long j5 = t25Var.r;
        long j6 = t25Var.g;
        if (j5 != j6) {
            t25Var.r = j6;
            i12 |= 1;
        }
        if (i12 != 0) {
            Trace.beginSection("G.Listeners");
            p25 p25Var = t25Var.a;
            if (p25Var != null) {
                p25Var.j(i12);
            }
            Trace.endSection();
        } else if (!t25Var.A) {
            return;
        }
        boolean a = v1e.a(i12, 4);
        boolean z11 = v1e.a(i12, 1) || v1e.a(i12, 2);
        Trace.beginSection("G.UpdateDisplayLists");
        int size5 = arrayList.size();
        for (int i17 = 0; i17 < size5; i17++) {
            s25 s25Var3 = (s25) arrayList.get(i17);
            boolean z12 = s25Var3.i;
            i25 i25Var2 = s25Var3.b;
            if (z12 && (s25Var3.h || a || z11)) {
                s25Var3.h = false;
                if (i25Var2.j()) {
                    i25Var2.a();
                } else {
                    i25Var2.invalidateSelf();
                    s25Var3.a.invalidate();
                }
            }
        }
        Trace.endSection();
    }
}
