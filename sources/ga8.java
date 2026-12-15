// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ga8 {
    private Path a = new Path();
    public float b = -1.0f;
    public final ArrayList c = new ArrayList();

    public final void a(String str, float f) {
        try {
            da8 da8Var = new da8();
            da8Var.a = new ArrayList();
            da8Var.b = f * 1.0f;
            String[] split = str.split(" ");
            int i = 0;
            while (i < split.length) {
                char charAt = split[i].charAt(0);
                if (charAt == 'C') {
                    ca8 ca8Var = new ca8();
                    ca8Var.c = (Float.parseFloat(split[i + 1]) - 26.0f) * 0.293f;
                    ca8Var.d = (Float.parseFloat(split[i + 2]) - 28.0f) * 0.293f;
                    ca8Var.e = (Float.parseFloat(split[i + 3]) - 26.0f) * 0.293f;
                    ca8Var.f = (Float.parseFloat(split[i + 4]) - 28.0f) * 0.293f;
                    ca8Var.a = (Float.parseFloat(split[i + 5]) - 26.0f) * 0.293f;
                    i += 6;
                    ca8Var.b = (Float.parseFloat(split[i]) - 28.0f) * 0.293f;
                    da8Var.a.add(ca8Var);
                } else if (charAt == 'L') {
                    ea8 ea8Var = new ea8();
                    ea8Var.a = (Float.parseFloat(split[i + 1]) - 26.0f) * 0.293f;
                    i += 2;
                    ea8Var.b = (Float.parseFloat(split[i]) - 28.0f) * 0.293f;
                    da8Var.a.add(ea8Var);
                } else if (charAt == 'M') {
                    fa8 fa8Var = new fa8();
                    fa8Var.a = (Float.parseFloat(split[i + 1]) - 26.0f) * 0.293f;
                    i += 2;
                    fa8Var.b = (Float.parseFloat(split[i]) - 28.0f) * 0.293f;
                    da8Var.a.add(fa8Var);
                }
                i++;
            }
            this.c.add(da8Var);
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0026, code lost:
    
        if (r10 < r11) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Canvas canvas, Paint paint, float f) {
        float f2;
        float f3;
        if (this.b != f) {
            this.b = f;
            ArrayList arrayList = this.c;
            int size = arrayList.size();
            da8 da8Var = null;
            da8 da8Var2 = null;
            for (int i = 0; i < size; i++) {
                da8 da8Var3 = (da8) arrayList.get(i);
                if (da8Var2 != null) {
                    float f4 = da8Var2.b;
                    f3 = da8Var3.b;
                }
                f3 = da8Var3.b;
                if (f3 <= f) {
                    da8Var2 = da8Var3;
                }
                if ((da8Var == null || da8Var.b > f3) && f3 >= f) {
                    da8Var = da8Var3;
                }
            }
            if (da8Var == da8Var2) {
                da8Var2 = null;
            }
            if (da8Var2 != null && da8Var == null) {
                da8Var = da8Var2;
                da8Var2 = null;
            }
            if (da8Var == null) {
                return;
            }
            ArrayList arrayList2 = da8Var.a;
            if (da8Var2 != null && da8Var2.a.size() != arrayList2.size()) {
                return;
            }
            this.a.reset();
            int size2 = arrayList2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                Object obj = da8Var2 != null ? da8Var2.a.get(i2) : null;
                Object obj2 = arrayList2.get(i2);
                if (obj != null && obj.getClass() != obj2.getClass()) {
                    return;
                }
                if (da8Var2 != null) {
                    float f5 = da8Var2.b;
                    f2 = (f - f5) / (da8Var.b - f5);
                } else {
                    f2 = 1.0f;
                }
                if (obj2 instanceof fa8) {
                    fa8 fa8Var = (fa8) obj2;
                    fa8 fa8Var2 = (fa8) obj;
                    Path path = this.a;
                    if (fa8Var2 != null) {
                        float f6 = fa8Var2.a;
                        float O = bm.O(((fa8Var.a - f6) * f2) + f6);
                        float f7 = fa8Var2.b;
                        path.moveTo(O, bm.O(((fa8Var.b - f7) * f2) + f7));
                    } else {
                        path.moveTo(bm.O(fa8Var.a), bm.O(fa8Var.b));
                    }
                } else if (obj2 instanceof ea8) {
                    ea8 ea8Var = (ea8) obj2;
                    ea8 ea8Var2 = (ea8) obj;
                    Path path2 = this.a;
                    if (ea8Var2 != null) {
                        float f8 = ea8Var2.a;
                        float O2 = bm.O(((ea8Var.a - f8) * f2) + f8);
                        float f9 = ea8Var2.b;
                        path2.lineTo(O2, bm.O(((ea8Var.b - f9) * f2) + f9));
                    } else {
                        path2.lineTo(bm.O(ea8Var.a), bm.O(ea8Var.b));
                    }
                } else if (obj2 instanceof ca8) {
                    ca8 ca8Var = (ca8) obj2;
                    ca8 ca8Var2 = (ca8) obj;
                    Path path3 = this.a;
                    if (ca8Var2 != null) {
                        float f10 = ca8Var2.c;
                        float O3 = bm.O(((ca8Var.c - f10) * f2) + f10);
                        float f11 = ca8Var2.d;
                        float O4 = bm.O(((ca8Var.d - f11) * f2) + f11);
                        float f12 = ca8Var2.e;
                        float O5 = bm.O(((ca8Var.e - f12) * f2) + f12);
                        float f13 = ca8Var2.f;
                        float O6 = bm.O(((ca8Var.f - f13) * f2) + f13);
                        float f14 = ca8Var2.a;
                        float O7 = bm.O(((ca8Var.a - f14) * f2) + f14);
                        float f15 = ca8Var2.b;
                        path3.cubicTo(O3, O4, O5, O6, O7, bm.O(((ca8Var.b - f15) * f2) + f15));
                    } else {
                        path3.cubicTo(bm.O(ca8Var.c), bm.O(ca8Var.d), bm.O(ca8Var.e), bm.O(ca8Var.f), bm.O(ca8Var.a), bm.O(ca8Var.b));
                    }
                }
            }
            this.a.close();
        }
        canvas.drawPath(this.a, paint);
    }
}
