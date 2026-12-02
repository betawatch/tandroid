// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.Trace;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class v15 {
    public final /* synthetic */ e25 a;

    public v15(e25 e25Var) {
        this.a = e25Var;
    }

    public final void a() {
        int i;
        e25 e25Var = this.a;
        ArrayList arrayList = e25Var.c;
        ArrayList arrayList2 = e25Var.G;
        long j = e25Var.v;
        long j2 = e25.I;
        if (j != j2) {
            e25Var.v = j2;
            e25Var.f = true;
            i = 32;
        } else {
            i = 0;
        }
        long j3 = xtb.Em + vub.b;
        if (e25Var.u != j3) {
            e25Var.u = j3;
            i |= 16;
        }
        Iterator it = e25Var.n.iterator();
        while (it.hasNext()) {
            if (((mc9) it.next()).d0()) {
                e25Var.i++;
            }
        }
        if (i == 0) {
            return;
        }
        if (b0e.a(i, 16)) {
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                c25 c25Var = (c25) arrayList2.get(i2);
                c25Var.a.a(c25Var.b.g());
            }
        }
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            d25 d25Var = (d25) arrayList.get(i3);
            if (b0e.a(i, 32)) {
                t15 t15Var = d25Var.b;
                v25 v25Var = e25.H;
                if (!Objects.equals(t15Var.b, v25Var)) {
                    t15Var.b = v25Var;
                    t15Var.g(v25Var);
                }
            }
            if (b0e.a(i, 16)) {
                d25Var.b.updateColors();
            }
            d25Var.b.invalidateSelf();
            d25Var.a.invalidate();
            d25Var.h = true;
        }
        e25Var.w |= i;
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x017d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b() {
        boolean z;
        ArrayList arrayList;
        uq uqVar;
        int i;
        boolean z2;
        Rect rect;
        boolean z3;
        boolean z4;
        boolean z5;
        e25 e25Var = this.a;
        ArrayList arrayList2 = e25Var.o;
        Trace.beginSection("G.CheckPositions");
        e25Var.A = false;
        RectF rectF = e25Var.e;
        Rect rect2 = e25Var.z;
        Rect rect3 = e25Var.y;
        o25 o25Var = e25Var.D;
        ArrayList arrayList3 = e25Var.c;
        RectF rectF2 = e25Var.x;
        int width = e25Var.m.getWidth();
        int height = e25Var.m.getHeight();
        if (e25Var.B == width && e25Var.C == height) {
            z = false;
        } else {
            e25Var.B = width;
            e25Var.C = height;
            z = true;
        }
        if (e25Var.f) {
            e25Var.f = false;
            z = true;
        }
        int size = arrayList3.size();
        int i2 = 0;
        while (i2 < size) {
            d25 d25Var = (d25) arrayList3.get(i2);
            View view = d25Var.a;
            RectF rectF3 = d25Var.g;
            boolean z6 = z;
            RectF rectF4 = d25Var.f;
            int i3 = size;
            RectF rectF5 = d25Var.d;
            int i4 = i2;
            RectF rectF6 = d25Var.c;
            ArrayList arrayList4 = arrayList2;
            RectF rectF7 = d25Var.e;
            RectF rectF8 = rectF;
            t15 t15Var = d25Var.b;
            ArrayList arrayList5 = arrayList3;
            if (zoc.c(view, e25Var.m, rectF2)) {
                if (rectF6.equals(rectF2)) {
                    z2 = false;
                } else {
                    rectF6.set(rectF2);
                    d25Var.h = true;
                    t15Var.i(rectF6.left, rectF6.top);
                    z2 = true;
                }
                t15Var.b(rect3);
                rectF2.set(rect3);
                if (!rectF5.equals(rectF2)) {
                    rectF5.set(rectF2);
                    d25Var.h = true;
                    z2 = true;
                }
                rectF2.offset(rectF6.left, rectF6.top);
                if (!rectF7.equals(rectF2)) {
                    rectF7.set(rectF2);
                    d25Var.h = true;
                    z2 = true;
                }
                rectF2.set(rectF7);
                rectF2.inset(-t15Var.c(), -t15Var.d());
                if (!rectF4.equals(rectF2)) {
                    rectF4.set(rectF2);
                    d25Var.h = true;
                    z2 = true;
                }
                rectF2.set(rectF7);
                Rect rect4 = t15Var.a;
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
                rectF2.inset(-t15Var.c(), -t15Var.d());
                if (rectF3.equals(rectF2)) {
                    z3 = false;
                } else {
                    rectF3.set(rectF2);
                    z3 = true;
                }
                View view2 = d25Var.a;
                if (!rectF7.isEmpty() && view2.isAttachedToWindow()) {
                    float f5 = 0.0f;
                    if (rectF7.intersects(0.0f, 0.0f, width, height) && t15Var.c > 0) {
                        View view3 = view2;
                        while (view3 != null && view3 != e25Var.m) {
                            if (view3.getVisibility() != 0 || view3.getAlpha() <= f5) {
                                break;
                            }
                            Object parent = view3.getParent();
                            view3 = parent instanceof View ? (View) parent : null;
                            f5 = 0.0f;
                        }
                        if (view2.getScaleX() != 0.0f && view2.getScaleY() != 0.0f) {
                            z4 = true;
                            z5 = d25Var.i == z4 || (z4 && !(!z4 && t15Var.e()));
                            if (z5) {
                                d25Var.i = z4;
                                d25Var.h = true;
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
                                e25Var.A = true;
                            }
                        }
                    }
                }
                z4 = false;
                if (d25Var.i == z4) {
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
            o25Var.b = 0;
            int size2 = arrayList7.size();
            int i5 = 0;
            while (true) {
                arrayList = arrayList7;
                if (i5 >= size2) {
                    break;
                }
                d25 d25Var2 = (d25) arrayList.get(i5);
                if (d25Var2.i && d25Var2.b.j()) {
                    RectF rectF10 = d25Var2.g;
                    o25Var.a(rectF10.left, rectF10.top, rectF10.right, rectF10.bottom);
                }
                i5++;
                arrayList7 = arrayList;
            }
            if (!rectF9.isEmpty()) {
                o25Var.a(rectF9.left, rectF9.top, rectF9.right, rectF9.bottom);
            }
            q25 q25Var = e25Var.d;
            o25 o25Var2 = e25Var.E;
            q25Var.getClass();
            if (o25Var == o25Var2) {
                of6.i("positions and output must be different arrays");
                return;
            }
            o25Var2.b = 0;
            p25 p25Var = q25Var.a;
            boolean z8 = p25Var.b;
            float f6 = p25Var.a;
            if (z8) {
                f6 *= ol.p;
            }
            q25Var.c = f6;
            p25 p25Var2 = q25Var.b;
            boolean z9 = p25Var2.b;
            float f7 = p25Var2.a;
            if (z9) {
                f7 *= ol.p;
            }
            q25Var.d = f7;
            int i6 = o25Var.b;
            for (int i7 = 0; i7 < i6; i7++) {
                RectF c = o25Var.c(i7);
                float f8 = c.left;
                float f9 = c.top;
                float f10 = c.right;
                float f11 = f9;
                float f12 = f8;
                float f13 = c.bottom;
                int i8 = 0;
                while (i8 < o25Var2.b) {
                    RectF c2 = o25Var2.c(i8);
                    float f14 = c2.left;
                    float f15 = c2.right;
                    float f16 = q25Var.c;
                    if (f10 >= f14 ? f15 >= f12 || f12 - f15 <= f16 : f14 - f10 <= f16) {
                        float f17 = c2.top;
                        float f18 = c2.bottom;
                        i = i6;
                        float f19 = q25Var.d;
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
                            o25Var2.d(i8);
                            i8 = 0;
                            i6 = i;
                        }
                    } else {
                        i = i6;
                    }
                    i8++;
                    i6 = i;
                }
                o25Var2.a(f12, f11, f10, f13);
            }
            int i9 = o25Var2.b;
            for (int i10 = 1; i10 < i9; i10++) {
                RectF c3 = o25Var2.c(i10);
                float f20 = c3.left;
                float f21 = c3.top;
                float f22 = c3.right;
                float f23 = c3.bottom;
                int i11 = i10 - 1;
                while (i11 >= 0) {
                    RectF c4 = o25Var2.c(i11);
                    float f24 = c4.top;
                    float f25 = c4.left;
                    int compare = Float.compare(f24, f21);
                    if (compare == 0) {
                        compare = Float.compare(f25, f20);
                    }
                    if (compare > 0) {
                        o25Var2.c(i11 + 1).set(c4);
                        i11--;
                    }
                }
                o25Var2.c(i11 + 1).set(f20, f21, f22, f23);
            }
        } else {
            arrayList = arrayList7;
        }
        Trace.endSection();
        int i12 = e25Var.w;
        e25Var.w = 0;
        if (z7) {
            i12 |= 4;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            int size3 = arrayList6.size();
            int i13 = 0;
            while (i13 < size3) {
                ArrayList arrayList8 = arrayList6;
                us3 us3Var = (us3) arrayList8.get(i13);
                if (us3Var.e) {
                    us3Var.e = false;
                    e25Var.i++;
                }
                i13++;
                arrayList6 = arrayList8;
            }
        }
        y02 y02Var = e25Var.p;
        if (y02Var != null && (uqVar = e25Var.q) != null) {
            uqVar.a = 0;
            w22 w22Var = y02Var.b;
            ArrayList arrayList9 = w22Var.e4;
            if (w22Var.d != null) {
                uqVar.a(w22Var.f3.a);
                int childCount = w22Var.d.getChildCount();
                for (int i14 = 0; i14 < childCount; i14++) {
                    View childAt = w22Var.d.getChildAt(i14);
                    if (childAt instanceof k22) {
                        k22 k22Var = (k22) childAt;
                        uqVar.a(i14);
                        uqVar.c(k22Var);
                        if (k22Var.getVisibility() == 0 && k22Var.getAlpha() > 0.0f) {
                            arrayList9.clear();
                            k22Var.j(arrayList9);
                            int size4 = arrayList9.size();
                            for (int i15 = 0; i15 < size4; i15++) {
                                uqVar.c((View) arrayList9.get(i15));
                            }
                            arrayList9.clear();
                            k22Var.b0(uqVar);
                        }
                    }
                }
            }
            uq uqVar2 = e25Var.q;
            boolean z10 = uqVar2.a != uqVar2.b;
            if (!z10) {
                int i16 = 0;
                while (true) {
                    if (i16 >= uqVar2.a) {
                        break;
                    }
                    if (Float.floatToRawIntBits(((float[]) uqVar2.c)[i16]) != Float.floatToRawIntBits(((float[]) uqVar2.d)[i16])) {
                        z10 = true;
                        break;
                    }
                    i16++;
                }
            }
            float[] fArr = (float[]) uqVar2.d;
            float[] fArr2 = (float[]) uqVar2.c;
            uqVar2.d = fArr2;
            if (fArr.length < fArr2.length) {
                fArr = new float[fArr2.length];
            }
            uqVar2.c = fArr;
            uqVar2.b = uqVar2.a;
            if (z10) {
                e25Var.i++;
            }
        }
        long j = e25Var.t;
        long j2 = e25Var.i;
        if (j != j2) {
            e25Var.t = j2;
            i12 |= 8;
        }
        long j3 = e25Var.s;
        long j4 = e25Var.h;
        if (j3 != j4) {
            e25Var.s = j4;
            i12 |= 2;
        }
        long j5 = e25Var.r;
        long j6 = e25Var.g;
        if (j5 != j6) {
            e25Var.r = j6;
            i12 |= 1;
        }
        if (i12 != 0) {
            Trace.beginSection("G.Listeners");
            a25 a25Var = e25Var.a;
            if (a25Var != null) {
                a25Var.o(i12);
            }
            Trace.endSection();
        } else if (!e25Var.A) {
            return;
        }
        boolean a = b0e.a(i12, 4);
        boolean z11 = b0e.a(i12, 1) || b0e.a(i12, 2);
        Trace.beginSection("G.UpdateDisplayLists");
        int size5 = arrayList.size();
        for (int i17 = 0; i17 < size5; i17++) {
            d25 d25Var3 = (d25) arrayList.get(i17);
            boolean z12 = d25Var3.i;
            t15 t15Var2 = d25Var3.b;
            if (z12 && (d25Var3.h || a || z11)) {
                d25Var3.h = false;
                if (t15Var2.j()) {
                    t15Var2.a();
                } else {
                    t15Var2.invalidateSelf();
                    d25Var3.a.invalidate();
                }
            }
        }
        Trace.endSection();
    }
}
