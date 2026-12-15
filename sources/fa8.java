// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class fa8 {
    private Path a = new Path();
    public float b = -1.0f;
    public final ArrayList c = new ArrayList();

    public final void a(String str, float f) {
        try {
            ca8 ca8Var = new ca8();
            ca8Var.a = new ArrayList();
            ca8Var.b = f * 1.0f;
            String[] split = str.split(" ");
            int i = 0;
            while (i < split.length) {
                char charAt = split[i].charAt(0);
                if (charAt == 'C') {
                    ba8 ba8Var = new ba8();
                    ba8Var.c = (Float.parseFloat(split[i + 1]) - 26.0f) * 0.293f;
                    ba8Var.d = (Float.parseFloat(split[i + 2]) - 28.0f) * 0.293f;
                    ba8Var.e = (Float.parseFloat(split[i + 3]) - 26.0f) * 0.293f;
                    ba8Var.f = (Float.parseFloat(split[i + 4]) - 28.0f) * 0.293f;
                    ba8Var.a = (Float.parseFloat(split[i + 5]) - 26.0f) * 0.293f;
                    i += 6;
                    ba8Var.b = (Float.parseFloat(split[i]) - 28.0f) * 0.293f;
                    ca8Var.a.add(ba8Var);
                } else if (charAt == 'L') {
                    da8 da8Var = new da8();
                    da8Var.a = (Float.parseFloat(split[i + 1]) - 26.0f) * 0.293f;
                    i += 2;
                    da8Var.b = (Float.parseFloat(split[i]) - 28.0f) * 0.293f;
                    ca8Var.a.add(da8Var);
                } else if (charAt == 'M') {
                    ea8 ea8Var = new ea8();
                    ea8Var.a = (Float.parseFloat(split[i + 1]) - 26.0f) * 0.293f;
                    i += 2;
                    ea8Var.b = (Float.parseFloat(split[i]) - 28.0f) * 0.293f;
                    ca8Var.a.add(ea8Var);
                }
                i++;
            }
            this.c.add(ca8Var);
        } catch (Exception e) {
            bg4.g(e, true);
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
            ca8 ca8Var = null;
            ca8 ca8Var2 = null;
            for (int i = 0; i < size; i++) {
                ca8 ca8Var3 = (ca8) arrayList.get(i);
                if (ca8Var2 != null) {
                    float f4 = ca8Var2.b;
                    f3 = ca8Var3.b;
                }
                f3 = ca8Var3.b;
                if (f3 <= f) {
                    ca8Var2 = ca8Var3;
                }
                if ((ca8Var == null || ca8Var.b > f3) && f3 >= f) {
                    ca8Var = ca8Var3;
                }
            }
            if (ca8Var == ca8Var2) {
                ca8Var2 = null;
            }
            if (ca8Var2 != null && ca8Var == null) {
                ca8Var = ca8Var2;
                ca8Var2 = null;
            }
            if (ca8Var == null) {
                return;
            }
            ArrayList arrayList2 = ca8Var.a;
            if (ca8Var2 != null && ca8Var2.a.size() != arrayList2.size()) {
                return;
            }
            this.a.reset();
            int size2 = arrayList2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                Object obj = ca8Var2 != null ? ca8Var2.a.get(i2) : null;
                Object obj2 = arrayList2.get(i2);
                if (obj != null && obj.getClass() != obj2.getClass()) {
                    return;
                }
                if (ca8Var2 != null) {
                    float f5 = ca8Var2.b;
                    f2 = (f - f5) / (ca8Var.b - f5);
                } else {
                    f2 = 1.0f;
                }
                if (obj2 instanceof ea8) {
                    ea8 ea8Var = (ea8) obj2;
                    ea8 ea8Var2 = (ea8) obj;
                    Path path = this.a;
                    if (ea8Var2 != null) {
                        float f6 = ea8Var2.a;
                        float O = bm.O(((ea8Var.a - f6) * f2) + f6);
                        float f7 = ea8Var2.b;
                        path.moveTo(O, bm.O(((ea8Var.b - f7) * f2) + f7));
                    } else {
                        path.moveTo(bm.O(ea8Var.a), bm.O(ea8Var.b));
                    }
                } else if (obj2 instanceof da8) {
                    da8 da8Var = (da8) obj2;
                    da8 da8Var2 = (da8) obj;
                    Path path2 = this.a;
                    if (da8Var2 != null) {
                        float f8 = da8Var2.a;
                        float O2 = bm.O(((da8Var.a - f8) * f2) + f8);
                        float f9 = da8Var2.b;
                        path2.lineTo(O2, bm.O(((da8Var.b - f9) * f2) + f9));
                    } else {
                        path2.lineTo(bm.O(da8Var.a), bm.O(da8Var.b));
                    }
                } else if (obj2 instanceof ba8) {
                    ba8 ba8Var = (ba8) obj2;
                    ba8 ba8Var2 = (ba8) obj;
                    Path path3 = this.a;
                    if (ba8Var2 != null) {
                        float f10 = ba8Var2.c;
                        float O3 = bm.O(((ba8Var.c - f10) * f2) + f10);
                        float f11 = ba8Var2.d;
                        float O4 = bm.O(((ba8Var.d - f11) * f2) + f11);
                        float f12 = ba8Var2.e;
                        float O5 = bm.O(((ba8Var.e - f12) * f2) + f12);
                        float f13 = ba8Var2.f;
                        float O6 = bm.O(((ba8Var.f - f13) * f2) + f13);
                        float f14 = ba8Var2.a;
                        float O7 = bm.O(((ba8Var.a - f14) * f2) + f14);
                        float f15 = ba8Var2.b;
                        path3.cubicTo(O3, O4, O5, O6, O7, bm.O(((ba8Var.b - f15) * f2) + f15));
                    } else {
                        path3.cubicTo(bm.O(ba8Var.c), bm.O(ba8Var.d), bm.O(ba8Var.e), bm.O(ba8Var.f), bm.O(ba8Var.a), bm.O(ba8Var.b));
                    }
                }
            }
            this.a.close();
        }
        canvas.drawPath(this.a, paint);
    }
}
