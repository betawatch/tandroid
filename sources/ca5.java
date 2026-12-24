// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.Trace;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class ca5 {
    public final /* synthetic */ ka5 a;

    public ca5(ka5 ka5Var) {
        this.a = ka5Var;
    }

    public final void a() {
        int i;
        ka5 ka5Var = this.a;
        ArrayList arrayList = ka5Var.c;
        ArrayList arrayList2 = ka5Var.G;
        long j = ka5Var.v;
        long j2 = ka5.I;
        if (j != j2) {
            ka5Var.v = j2;
            ka5Var.f = true;
            i = 32;
        } else {
            i = 0;
        }
        long j3 = l8c.wm + n9c.b;
        if (ka5Var.u != j3) {
            ka5Var.u = j3;
            i |= 16;
        }
        Iterator it = ka5Var.n.iterator();
        while (it.hasNext()) {
            if (((uo9) it.next()).f0()) {
                ka5Var.i++;
            }
        }
        if (i == 0) {
            return;
        }
        if (the.a(i, 16)) {
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                ia5 ia5Var = (ia5) arrayList2.get(i2);
                ia5Var.a.a(ia5Var.b.i());
            }
        }
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            ja5 ja5Var = (ja5) arrayList.get(i3);
            if (the.a(i, 32)) {
                aa5 aa5Var = ja5Var.b;
                bb5 bb5Var = ka5.H;
                if (!Objects.equals(aa5Var.b, bb5Var)) {
                    aa5Var.b = bb5Var;
                    aa5Var.g(bb5Var);
                }
            }
            if (the.a(i, 16)) {
                ja5Var.b.updateColors();
            }
            ja5Var.b.invalidateSelf();
            ja5Var.a.invalidate();
            ja5Var.h = true;
        }
        ka5Var.w |= i;
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x017d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b() {
        boolean z;
        ArrayList arrayList;
        js jsVar;
        int i;
        boolean z2;
        Rect rect;
        boolean z3;
        boolean z4;
        boolean z5;
        ka5 ka5Var = this.a;
        ArrayList arrayList2 = ka5Var.o;
        Trace.beginSection("G.CheckPositions");
        ka5Var.A = false;
        RectF rectF = ka5Var.e;
        Rect rect2 = ka5Var.z;
        Rect rect3 = ka5Var.y;
        ua5 ua5Var = ka5Var.D;
        ArrayList arrayList3 = ka5Var.c;
        RectF rectF2 = ka5Var.x;
        int width = ka5Var.m.getWidth();
        int height = ka5Var.m.getHeight();
        if (ka5Var.B == width && ka5Var.C == height) {
            z = false;
        } else {
            ka5Var.B = width;
            ka5Var.C = height;
            z = true;
        }
        if (ka5Var.f) {
            ka5Var.f = false;
            z = true;
        }
        int size = arrayList3.size();
        int i2 = 0;
        while (i2 < size) {
            ja5 ja5Var = (ja5) arrayList3.get(i2);
            View view = ja5Var.a;
            RectF rectF3 = ja5Var.g;
            boolean z6 = z;
            RectF rectF4 = ja5Var.f;
            int i3 = size;
            RectF rectF5 = ja5Var.d;
            int i4 = i2;
            RectF rectF6 = ja5Var.c;
            ArrayList arrayList4 = arrayList2;
            RectF rectF7 = ja5Var.e;
            RectF rectF8 = rectF;
            aa5 aa5Var = ja5Var.b;
            ArrayList arrayList5 = arrayList3;
            if (c6d.c(view, ka5Var.m, rectF2)) {
                if (rectF6.equals(rectF2)) {
                    z2 = false;
                } else {
                    rectF6.set(rectF2);
                    ja5Var.h = true;
                    aa5Var.i(rectF6.left, rectF6.top);
                    z2 = true;
                }
                aa5Var.b(rect3);
                rectF2.set(rect3);
                if (!rectF5.equals(rectF2)) {
                    rectF5.set(rectF2);
                    ja5Var.h = true;
                    z2 = true;
                }
                rectF2.offset(rectF6.left, rectF6.top);
                if (!rectF7.equals(rectF2)) {
                    rectF7.set(rectF2);
                    ja5Var.h = true;
                    z2 = true;
                }
                rectF2.set(rectF7);
                rectF2.inset(-aa5Var.c(), -aa5Var.d());
                if (!rectF4.equals(rectF2)) {
                    rectF4.set(rectF2);
                    ja5Var.h = true;
                    z2 = true;
                }
                rectF2.set(rectF7);
                Rect rect4 = aa5Var.a;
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
                rectF2.inset(-aa5Var.c(), -aa5Var.d());
                if (rectF3.equals(rectF2)) {
                    z3 = false;
                } else {
                    rectF3.set(rectF2);
                    z3 = true;
                }
                View view2 = ja5Var.a;
                if (!rectF7.isEmpty() && view2.isAttachedToWindow()) {
                    float f5 = 0.0f;
                    if (rectF7.intersects(0.0f, 0.0f, width, height) && aa5Var.c > 0) {
                        View view3 = view2;
                        while (view3 != null && view3 != ka5Var.m) {
                            if (view3.getVisibility() != 0 || view3.getAlpha() <= f5) {
                                break;
                            }
                            Object parent = view3.getParent();
                            view3 = parent instanceof View ? (View) parent : null;
                            f5 = 0.0f;
                        }
                        if (view2.getScaleX() != 0.0f && view2.getScaleY() != 0.0f) {
                            z4 = true;
                            z5 = ja5Var.i == z4 || (z4 && !(!z4 && aa5Var.e()));
                            if (z5) {
                                ja5Var.i = z4;
                                ja5Var.h = true;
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
                                ka5Var.A = true;
                            }
                        }
                    }
                }
                z4 = false;
                if (ja5Var.i == z4) {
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
            ua5Var.b = 0;
            int size2 = arrayList7.size();
            int i5 = 0;
            while (true) {
                arrayList = arrayList7;
                if (i5 >= size2) {
                    break;
                }
                ja5 ja5Var2 = (ja5) arrayList.get(i5);
                if (ja5Var2.i && ja5Var2.b.j()) {
                    RectF rectF10 = ja5Var2.g;
                    ua5Var.a(rectF10.left, rectF10.top, rectF10.right, rectF10.bottom);
                }
                i5++;
                arrayList7 = arrayList;
            }
            if (!rectF9.isEmpty()) {
                ua5Var.a(rectF9.left, rectF9.top, rectF9.right, rectF9.bottom);
            }
            wa5 wa5Var = ka5Var.d;
            ua5 ua5Var2 = ka5Var.E;
            wa5Var.getClass();
            if (ua5Var == ua5Var2) {
                wo6.j("positions and output must be different arrays");
                return;
            }
            ua5Var2.b = 0;
            va5 va5Var = wa5Var.a;
            boolean z8 = va5Var.b;
            float f6 = va5Var.a;
            if (z8) {
                f6 *= cn.p;
            }
            wa5Var.c = f6;
            va5 va5Var2 = wa5Var.b;
            boolean z9 = va5Var2.b;
            float f7 = va5Var2.a;
            if (z9) {
                f7 *= cn.p;
            }
            wa5Var.d = f7;
            int i6 = ua5Var.b;
            for (int i7 = 0; i7 < i6; i7++) {
                RectF c = ua5Var.c(i7);
                float f8 = c.left;
                float f9 = c.top;
                float f10 = c.right;
                float f11 = f9;
                float f12 = f8;
                float f13 = c.bottom;
                int i8 = 0;
                while (i8 < ua5Var2.b) {
                    RectF c2 = ua5Var2.c(i8);
                    float f14 = c2.left;
                    float f15 = c2.right;
                    float f16 = wa5Var.c;
                    if (f10 >= f14 ? f15 >= f12 || f12 - f15 <= f16 : f14 - f10 <= f16) {
                        float f17 = c2.top;
                        float f18 = c2.bottom;
                        i = i6;
                        float f19 = wa5Var.d;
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
                            ua5Var2.d(i8);
                            i8 = 0;
                            i6 = i;
                        }
                    } else {
                        i = i6;
                    }
                    i8++;
                    i6 = i;
                }
                ua5Var2.a(f12, f11, f10, f13);
            }
            int i9 = ua5Var2.b;
            for (int i10 = 1; i10 < i9; i10++) {
                RectF c3 = ua5Var2.c(i10);
                float f20 = c3.left;
                float f21 = c3.top;
                float f22 = c3.right;
                float f23 = c3.bottom;
                int i11 = i10 - 1;
                while (i11 >= 0) {
                    RectF c4 = ua5Var2.c(i11);
                    float f24 = c4.top;
                    float f25 = c4.left;
                    int compare = Float.compare(f24, f21);
                    if (compare == 0) {
                        compare = Float.compare(f25, f20);
                    }
                    if (compare > 0) {
                        ua5Var2.c(i11 + 1).set(c4);
                        i11--;
                    }
                }
                ua5Var2.c(i11 + 1).set(f20, f21, f22, f23);
            }
        } else {
            arrayList = arrayList7;
        }
        Trace.endSection();
        int i12 = ka5Var.w;
        ka5Var.w = 0;
        if (z7) {
            i12 |= 4;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            int size3 = arrayList6.size();
            int i13 = 0;
            while (i13 < size3) {
                ArrayList arrayList8 = arrayList6;
                qx3 qx3Var = (qx3) arrayList8.get(i13);
                if (qx3Var.e) {
                    qx3Var.e = false;
                    ka5Var.i++;
                }
                i13++;
                arrayList6 = arrayList8;
            }
        }
        d32 d32Var = ka5Var.p;
        if (d32Var != null && (jsVar = ka5Var.q) != null) {
            jsVar.a = 0;
            a52 a52Var = d32Var.b;
            ArrayList arrayList9 = a52Var.h4;
            if (a52Var.d != null) {
                jsVar.a(a52Var.i3.a);
                int childCount = a52Var.d.getChildCount();
                for (int i14 = 0; i14 < childCount; i14++) {
                    View childAt = a52Var.d.getChildAt(i14);
                    if (childAt instanceof o42) {
                        o42 o42Var = (o42) childAt;
                        jsVar.a(i14);
                        jsVar.c(o42Var);
                        if (o42Var.getVisibility() == 0 && o42Var.getAlpha() > 0.0f) {
                            arrayList9.clear();
                            o42Var.j(arrayList9);
                            int size4 = arrayList9.size();
                            for (int i15 = 0; i15 < size4; i15++) {
                                jsVar.c((View) arrayList9.get(i15));
                            }
                            arrayList9.clear();
                            o42Var.b0(jsVar);
                        }
                    }
                }
            }
            js jsVar2 = ka5Var.q;
            boolean z10 = jsVar2.a != jsVar2.b;
            if (!z10) {
                int i16 = 0;
                while (true) {
                    if (i16 >= jsVar2.a) {
                        break;
                    }
                    if (Float.floatToRawIntBits(((float[]) jsVar2.c)[i16]) != Float.floatToRawIntBits(((float[]) jsVar2.d)[i16])) {
                        z10 = true;
                        break;
                    }
                    i16++;
                }
            }
            float[] fArr = (float[]) jsVar2.d;
            float[] fArr2 = (float[]) jsVar2.c;
            jsVar2.d = fArr2;
            if (fArr.length < fArr2.length) {
                fArr = new float[fArr2.length];
            }
            jsVar2.c = fArr;
            jsVar2.b = jsVar2.a;
            if (z10) {
                ka5Var.i++;
            }
        }
        long j = ka5Var.t;
        long j2 = ka5Var.i;
        if (j != j2) {
            ka5Var.t = j2;
            i12 |= 8;
        }
        long j3 = ka5Var.s;
        long j4 = ka5Var.h;
        if (j3 != j4) {
            ka5Var.s = j4;
            i12 |= 2;
        }
        long j5 = ka5Var.r;
        long j6 = ka5Var.g;
        if (j5 != j6) {
            ka5Var.r = j6;
            i12 |= 1;
        }
        if (i12 != 0) {
            Trace.beginSection("G.Listeners");
            ga5 ga5Var = ka5Var.a;
            if (ga5Var != null) {
                ga5Var.l(i12);
            }
            Trace.endSection();
        } else if (!ka5Var.A) {
            return;
        }
        boolean a = the.a(i12, 4);
        boolean z11 = the.a(i12, 1) || the.a(i12, 2);
        Trace.beginSection("G.UpdateDisplayLists");
        int size5 = arrayList.size();
        for (int i17 = 0; i17 < size5; i17++) {
            ja5 ja5Var3 = (ja5) arrayList.get(i17);
            boolean z12 = ja5Var3.i;
            aa5 aa5Var2 = ja5Var3.b;
            if (z12 && (ja5Var3.h || a || z11)) {
                ja5Var3.h = false;
                if (aa5Var2.j()) {
                    aa5Var2.a();
                } else {
                    aa5Var2.invalidateSelf();
                    ja5Var3.a.invalidate();
                }
            }
        }
        Trace.endSection();
    }
}
