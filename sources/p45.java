// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.Trace;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class p45 {
    public final /* synthetic */ x45 a;

    public p45(x45 x45Var) {
        this.a = x45Var;
    }

    public final void a() {
        int i;
        x45 x45Var = this.a;
        ArrayList arrayList = x45Var.c;
        ArrayList arrayList2 = x45Var.G;
        long j = x45Var.v;
        long j2 = x45.I;
        if (j != j2) {
            x45Var.v = j2;
            x45Var.f = true;
            i = 32;
        } else {
            i = 0;
        }
        long j3 = p0c.wm + r1c.b;
        if (x45Var.u != j3) {
            x45Var.u = j3;
            i |= 16;
        }
        Iterator it = x45Var.n.iterator();
        while (it.hasNext()) {
            if (((bi9) it.next()).f0()) {
                x45Var.i++;
            }
        }
        if (i == 0) {
            return;
        }
        if (q7e.a(i, 16)) {
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                v45 v45Var = (v45) arrayList2.get(i2);
                v45Var.a.a(v45Var.b.i());
            }
        }
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            w45 w45Var = (w45) arrayList.get(i3);
            if (q7e.a(i, 32)) {
                n45 n45Var = w45Var.b;
                o55 o55Var = x45.H;
                if (!Objects.equals(n45Var.b, o55Var)) {
                    n45Var.b = o55Var;
                    n45Var.g(o55Var);
                }
            }
            if (q7e.a(i, 16)) {
                w45Var.b.updateColors();
            }
            w45Var.b.invalidateSelf();
            w45Var.a.invalidate();
            w45Var.h = true;
        }
        x45Var.w |= i;
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x017d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b() {
        boolean z;
        ArrayList arrayList;
        ir irVar;
        int i;
        boolean z2;
        Rect rect;
        boolean z3;
        boolean z4;
        boolean z5;
        x45 x45Var = this.a;
        ArrayList arrayList2 = x45Var.o;
        Trace.beginSection("G.CheckPositions");
        x45Var.A = false;
        RectF rectF = x45Var.e;
        Rect rect2 = x45Var.z;
        Rect rect3 = x45Var.y;
        h55 h55Var = x45Var.D;
        ArrayList arrayList3 = x45Var.c;
        RectF rectF2 = x45Var.x;
        int width = x45Var.m.getWidth();
        int height = x45Var.m.getHeight();
        if (x45Var.B == width && x45Var.C == height) {
            z = false;
        } else {
            x45Var.B = width;
            x45Var.C = height;
            z = true;
        }
        if (x45Var.f) {
            x45Var.f = false;
            z = true;
        }
        int size = arrayList3.size();
        int i2 = 0;
        while (i2 < size) {
            w45 w45Var = (w45) arrayList3.get(i2);
            View view = w45Var.a;
            RectF rectF3 = w45Var.g;
            boolean z6 = z;
            RectF rectF4 = w45Var.f;
            int i3 = size;
            RectF rectF5 = w45Var.d;
            int i4 = i2;
            RectF rectF6 = w45Var.c;
            ArrayList arrayList4 = arrayList2;
            RectF rectF7 = w45Var.e;
            RectF rectF8 = rectF;
            n45 n45Var = w45Var.b;
            ArrayList arrayList5 = arrayList3;
            if (rwc.c(view, x45Var.m, rectF2)) {
                if (rectF6.equals(rectF2)) {
                    z2 = false;
                } else {
                    rectF6.set(rectF2);
                    w45Var.h = true;
                    n45Var.i(rectF6.left, rectF6.top);
                    z2 = true;
                }
                n45Var.b(rect3);
                rectF2.set(rect3);
                if (!rectF5.equals(rectF2)) {
                    rectF5.set(rectF2);
                    w45Var.h = true;
                    z2 = true;
                }
                rectF2.offset(rectF6.left, rectF6.top);
                if (!rectF7.equals(rectF2)) {
                    rectF7.set(rectF2);
                    w45Var.h = true;
                    z2 = true;
                }
                rectF2.set(rectF7);
                rectF2.inset(-n45Var.c(), -n45Var.d());
                if (!rectF4.equals(rectF2)) {
                    rectF4.set(rectF2);
                    w45Var.h = true;
                    z2 = true;
                }
                rectF2.set(rectF7);
                Rect rect4 = n45Var.a;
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
                rectF2.inset(-n45Var.c(), -n45Var.d());
                if (rectF3.equals(rectF2)) {
                    z3 = false;
                } else {
                    rectF3.set(rectF2);
                    z3 = true;
                }
                View view2 = w45Var.a;
                if (!rectF7.isEmpty() && view2.isAttachedToWindow()) {
                    float f5 = 0.0f;
                    if (rectF7.intersects(0.0f, 0.0f, width, height) && n45Var.c > 0) {
                        View view3 = view2;
                        while (view3 != null && view3 != x45Var.m) {
                            if (view3.getVisibility() != 0 || view3.getAlpha() <= f5) {
                                break;
                            }
                            Object parent = view3.getParent();
                            view3 = parent instanceof View ? (View) parent : null;
                            f5 = 0.0f;
                        }
                        if (view2.getScaleX() != 0.0f && view2.getScaleY() != 0.0f) {
                            z4 = true;
                            z5 = w45Var.i == z4 || (z4 && !(!z4 && n45Var.e()));
                            if (z5) {
                                w45Var.i = z4;
                                w45Var.h = true;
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
                                x45Var.A = true;
                            }
                        }
                    }
                }
                z4 = false;
                if (w45Var.i == z4) {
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
            h55Var.b = 0;
            int size2 = arrayList7.size();
            int i5 = 0;
            while (true) {
                arrayList = arrayList7;
                if (i5 >= size2) {
                    break;
                }
                w45 w45Var2 = (w45) arrayList.get(i5);
                if (w45Var2.i && w45Var2.b.j()) {
                    RectF rectF10 = w45Var2.g;
                    h55Var.a(rectF10.left, rectF10.top, rectF10.right, rectF10.bottom);
                }
                i5++;
                arrayList7 = arrayList;
            }
            if (!rectF9.isEmpty()) {
                h55Var.a(rectF9.left, rectF9.top, rectF9.right, rectF9.bottom);
            }
            j55 j55Var = x45Var.d;
            h55 h55Var2 = x45Var.E;
            j55Var.getClass();
            if (h55Var == h55Var2) {
                vi6.i("positions and output must be different arrays");
                return;
            }
            h55Var2.b = 0;
            i55 i55Var = j55Var.a;
            boolean z8 = i55Var.b;
            float f6 = i55Var.a;
            if (z8) {
                f6 *= bm.p;
            }
            j55Var.c = f6;
            i55 i55Var2 = j55Var.b;
            boolean z9 = i55Var2.b;
            float f7 = i55Var2.a;
            if (z9) {
                f7 *= bm.p;
            }
            j55Var.d = f7;
            int i6 = h55Var.b;
            for (int i7 = 0; i7 < i6; i7++) {
                RectF c = h55Var.c(i7);
                float f8 = c.left;
                float f9 = c.top;
                float f10 = c.right;
                float f11 = f9;
                float f12 = f8;
                float f13 = c.bottom;
                int i8 = 0;
                while (i8 < h55Var2.b) {
                    RectF c2 = h55Var2.c(i8);
                    float f14 = c2.left;
                    float f15 = c2.right;
                    float f16 = j55Var.c;
                    if (f10 >= f14 ? f15 >= f12 || f12 - f15 <= f16 : f14 - f10 <= f16) {
                        float f17 = c2.top;
                        float f18 = c2.bottom;
                        i = i6;
                        float f19 = j55Var.d;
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
                            h55Var2.d(i8);
                            i8 = 0;
                            i6 = i;
                        }
                    } else {
                        i = i6;
                    }
                    i8++;
                    i6 = i;
                }
                h55Var2.a(f12, f11, f10, f13);
            }
            int i9 = h55Var2.b;
            for (int i10 = 1; i10 < i9; i10++) {
                RectF c3 = h55Var2.c(i10);
                float f20 = c3.left;
                float f21 = c3.top;
                float f22 = c3.right;
                float f23 = c3.bottom;
                int i11 = i10 - 1;
                while (i11 >= 0) {
                    RectF c4 = h55Var2.c(i11);
                    float f24 = c4.top;
                    float f25 = c4.left;
                    int compare = Float.compare(f24, f21);
                    if (compare == 0) {
                        compare = Float.compare(f25, f20);
                    }
                    if (compare > 0) {
                        h55Var2.c(i11 + 1).set(c4);
                        i11--;
                    }
                }
                h55Var2.c(i11 + 1).set(f20, f21, f22, f23);
            }
        } else {
            arrayList = arrayList7;
        }
        Trace.endSection();
        int i12 = x45Var.w;
        x45Var.w = 0;
        if (z7) {
            i12 |= 4;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            int size3 = arrayList6.size();
            int i13 = 0;
            while (i13 < size3) {
                ArrayList arrayList8 = arrayList6;
                wt3 wt3Var = (wt3) arrayList8.get(i13);
                if (wt3Var.e) {
                    wt3Var.e = false;
                    x45Var.i++;
                }
                i13++;
                arrayList6 = arrayList8;
            }
        }
        x02 x02Var = x45Var.p;
        if (x02Var != null && (irVar = x45Var.q) != null) {
            irVar.a = 0;
            u22 u22Var = x02Var.b;
            ArrayList arrayList9 = u22Var.e4;
            if (u22Var.d != null) {
                irVar.a(u22Var.f3.a);
                int childCount = u22Var.d.getChildCount();
                for (int i14 = 0; i14 < childCount; i14++) {
                    View childAt = u22Var.d.getChildAt(i14);
                    if (childAt instanceof i22) {
                        i22 i22Var = (i22) childAt;
                        irVar.a(i14);
                        irVar.c(i22Var);
                        if (i22Var.getVisibility() == 0 && i22Var.getAlpha() > 0.0f) {
                            arrayList9.clear();
                            i22Var.j(arrayList9);
                            int size4 = arrayList9.size();
                            for (int i15 = 0; i15 < size4; i15++) {
                                irVar.c((View) arrayList9.get(i15));
                            }
                            arrayList9.clear();
                            i22Var.b0(irVar);
                        }
                    }
                }
            }
            ir irVar2 = x45Var.q;
            boolean z10 = irVar2.a != irVar2.b;
            if (!z10) {
                int i16 = 0;
                while (true) {
                    if (i16 >= irVar2.a) {
                        break;
                    }
                    if (Float.floatToRawIntBits(((float[]) irVar2.c)[i16]) != Float.floatToRawIntBits(((float[]) irVar2.d)[i16])) {
                        z10 = true;
                        break;
                    }
                    i16++;
                }
            }
            float[] fArr = (float[]) irVar2.d;
            float[] fArr2 = (float[]) irVar2.c;
            irVar2.d = fArr2;
            if (fArr.length < fArr2.length) {
                fArr = new float[fArr2.length];
            }
            irVar2.c = fArr;
            irVar2.b = irVar2.a;
            if (z10) {
                x45Var.i++;
            }
        }
        long j = x45Var.t;
        long j2 = x45Var.i;
        if (j != j2) {
            x45Var.t = j2;
            i12 |= 8;
        }
        long j3 = x45Var.s;
        long j4 = x45Var.h;
        if (j3 != j4) {
            x45Var.s = j4;
            i12 |= 2;
        }
        long j5 = x45Var.r;
        long j6 = x45Var.g;
        if (j5 != j6) {
            x45Var.r = j6;
            i12 |= 1;
        }
        if (i12 != 0) {
            Trace.beginSection("G.Listeners");
            t45 t45Var = x45Var.a;
            if (t45Var != null) {
                t45Var.o(i12);
            }
            Trace.endSection();
        } else if (!x45Var.A) {
            return;
        }
        boolean a = q7e.a(i12, 4);
        boolean z11 = q7e.a(i12, 1) || q7e.a(i12, 2);
        Trace.beginSection("G.UpdateDisplayLists");
        int size5 = arrayList.size();
        for (int i17 = 0; i17 < size5; i17++) {
            w45 w45Var3 = (w45) arrayList.get(i17);
            boolean z12 = w45Var3.i;
            n45 n45Var2 = w45Var3.b;
            if (z12 && (w45Var3.h || a || z11)) {
                w45Var3.h = false;
                if (n45Var2.j()) {
                    n45Var2.a();
                } else {
                    n45Var2.invalidateSelf();
                    w45Var3.a.invalidate();
                }
            }
        }
        Trace.endSection();
    }
}
