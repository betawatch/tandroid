// default package

import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public class l5c extends Path {
    public final float[] b;
    public ArrayList c;
    public ArrayList d;
    public float f;
    public float g;
    public float h;
    public float i;
    public float j;
    public float k;
    public float l;
    public final int a = bm.M(10.0f);
    public float e = 1.0f;

    public l5c() {
        this.b = new float[]{r2, r2, r2, r2, 0.0f, 0.0f, 0.0f, 0.0f};
        float M = bm.M(2.0f);
    }

    public static int c(ArrayList arrayList) {
        if (arrayList == null) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (arrayList.get(i2) != null) {
                i += ((e5c) arrayList.get(i2)).e;
            }
        }
        return i;
    }

    public final void a(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, e5c e5cVar) {
        ArrayList arrayList;
        float f9 = f;
        float f10 = f2;
        float f11 = f3;
        if (e5cVar == null) {
            rewind();
            return;
        }
        int i = e5cVar.b;
        gn gnVar = e5cVar.a;
        float f12 = gnVar.f(false, e5cVar.c);
        if (this.e == f5 && Math.abs(this.f - f6) <= 1.0f && Math.abs(this.g - f7) <= 0.01f && Math.abs(this.h - f4) <= 0.1f && Math.abs(this.i - f8) <= 1.0f && Math.abs(this.j - f9) <= 1.0f && Math.abs(this.k - f10) <= 1.0f && Math.abs(this.l - f11) <= 1.0f && (arrayList = this.c) != null && arrayList.size() == 1) {
            ArrayList arrayList2 = this.d;
            if (Math.abs(((arrayList2 == null || arrayList2.isEmpty()) ? 0.0f : ((Float) this.d.get(0)).floatValue()) - f12) <= 0.01f) {
                return;
            }
        }
        ArrayList arrayList3 = this.c;
        if (arrayList3 == null) {
            this.c = new ArrayList();
        } else {
            arrayList3.clear();
        }
        this.c.add(Integer.valueOf(i));
        ArrayList arrayList4 = this.d;
        if (arrayList4 == null) {
            this.d = new ArrayList();
        } else {
            arrayList4.clear();
        }
        this.d.add(Float.valueOf(f12));
        this.j = f9;
        this.k = f10;
        this.l = f11;
        this.h = f4;
        this.g = f7;
        this.f = f6;
        this.i = f8;
        float f13 = gnVar.f(false, e5cVar.c);
        this.e = f5;
        rewind();
        float round = Math.round(bm.O(3.3333f)) * f5;
        int max = Math.max(0, (int) (((f10 - this.a) - f9) / round));
        int min = Math.min(i - 1, (int) Math.ceil(((r5 + f11) - f9) / round));
        while (max <= min) {
            float f14 = max;
            float M = (f14 * round) + f9 + bm.M(2.0f);
            float f15 = f7 <= 0.0f ? 0.0f : (e5cVar.d[max] / f7) * f6 * 0.6f;
            if (f14 < f13 && max + 1 > f13) {
                f15 *= f13 - f14;
            } else if (f14 > f13) {
                f15 = 0.0f;
            }
            if (M < f10 || M > f11) {
                f15 *= f4;
                if (f15 <= 0.0f) {
                    max++;
                    f9 = f;
                    f10 = f2;
                    f11 = f3;
                }
            }
            float max2 = Math.max(f15, bm.V1(bm.O(0.66f), bm.O(1.5f), f4));
            RectF rectF = bm.P;
            rectF.set(M, bm.V1(f8 - max2, xu2.A(f6, max2, 2.0f, f8), f4), bm.O(1.66f) + M, bm.V1(f8, ho4.y(f6, max2, 2.0f, f8), f4));
            addRoundRect(rectF, this.b, Path.Direction.CW);
            max++;
            f9 = f;
            f10 = f2;
            f11 = f3;
        }
    }

    public final void b(float f, float f2, float f3, float f4, float f5, float f6, ArrayList arrayList) {
        float f7;
        float f8 = f;
        float f9 = f3;
        if (arrayList == null || arrayList.isEmpty()) {
            rewind();
            return;
        }
        float f10 = 0.0f;
        if (Math.abs(this.f - f4) <= 1.0f && Math.abs(this.g - f5) <= 0.01f && Math.abs(this.h - 0.0f) <= 0.1f && Math.abs(this.i - f6) <= 1.0f && Math.abs(this.j - f8) <= 1.0f && Math.abs(this.k - f2) <= 1.0f && Math.abs(this.l - f9) <= 1.0f) {
            ArrayList arrayList2 = this.c;
            if (arrayList2 != null && arrayList2.size() == arrayList.size()) {
                for (int i = 0; i < arrayList2.size(); i++) {
                    if (((Integer) arrayList2.get(i)).intValue() == (arrayList.get(i) == null ? 0 : ((e5c) arrayList.get(i)).b)) {
                    }
                }
            }
            ArrayList arrayList3 = this.d;
            if (arrayList3 == null || arrayList3.size() != arrayList.size()) {
                return;
            }
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                if (((Float) arrayList3.get(i2)).floatValue() != (arrayList.get(i2) == null ? 0.0f : ((e5c) arrayList.get(i2)).a.f(false, ((e5c) arrayList.get(i2)).c))) {
                    return;
                }
            }
        }
        ArrayList arrayList4 = this.c;
        if (arrayList4 == null) {
            this.c = new ArrayList();
        } else {
            arrayList4.clear();
        }
        int i3 = 0;
        while (i3 < arrayList.size()) {
            i3 = ho4.g(arrayList.get(i3) == null ? 0 : ((e5c) arrayList.get(i3)).b, i3, 1, this.c);
        }
        ArrayList arrayList5 = this.d;
        if (arrayList5 == null) {
            this.d = new ArrayList();
        } else {
            arrayList5.clear();
        }
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            this.d.add(Float.valueOf(arrayList.get(i4) == null ? 0.0f : ((e5c) arrayList.get(i4)).a.f(false, ((e5c) arrayList.get(i4)).c)));
        }
        this.j = f8;
        this.k = f2;
        this.l = f9;
        this.h = 0.0f;
        this.g = f5;
        this.f = f4;
        this.i = f6;
        ArrayList arrayList6 = this.d;
        rewind();
        float round = Math.round(bm.O(3.3333f));
        int i5 = 0;
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            if (arrayList.get(i6) != null) {
                i5 = Math.max(i5, ((e5c) arrayList.get(i6)).b);
            }
        }
        int max = Math.max(0, (int) (((f2 - this.a) - f8) / round));
        int min = Math.min(i5 - 1, (int) Math.ceil(((f9 + r13) - f8) / round));
        while (max <= min) {
            float f11 = max;
            float M = (f11 * round) + f8 + bm.M(2.0f);
            float f12 = f10;
            int i7 = 0;
            for (int i8 = 0; i8 < arrayList.size(); i8++) {
                short s = (arrayList.get(i8) == null || max >= ((e5c) arrayList.get(i8)).b) ? (short) 0 : ((e5c) arrayList.get(i8)).d[max];
                if (f11 < ((Float) arrayList6.get(i8)).floatValue() && max + 1 > ((Float) arrayList6.get(i8)).floatValue()) {
                    s = (short) ((((Float) arrayList6.get(i8)).floatValue() - f11) * s);
                } else if (f11 > ((Float) arrayList6.get(i8)).floatValue()) {
                    s = 0;
                }
                i7 += s;
            }
            float f13 = f5 <= f12 ? f12 : (i7 / f5) * f4 * 0.6f;
            if (M < f2 || M > f9) {
                f13 *= f12;
                if (f13 <= f12) {
                    f7 = f12;
                    max++;
                    f8 = f;
                    f9 = f3;
                    f10 = f7;
                }
            }
            f7 = f12;
            float max2 = Math.max(f13, bm.V1(bm.O(0.66f), bm.O(1.5f), f7));
            RectF rectF = bm.P;
            rectF.set(M, bm.V1(f6 - max2, xu2.A(f4, max2, 2.0f, f6), f7), bm.O(1.66f) + M, bm.V1(f6, ho4.y(f4, max2, 2.0f, f6), f7));
            addRoundRect(rectF, this.b, Path.Direction.CW);
            max++;
            f8 = f;
            f9 = f3;
            f10 = f7;
        }
    }
}
