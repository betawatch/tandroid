// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ia8 {
    private Path a = new Path();
    public float b = -1.0f;
    public final ArrayList c = new ArrayList();

    public final void a(String str, float f) {
        try {
            fa8 fa8Var = new fa8();
            fa8Var.a = new ArrayList();
            fa8Var.b = f * 1.0f;
            String[] split = str.split(" ");
            int i = 0;
            while (i < split.length) {
                char charAt = split[i].charAt(0);
                if (charAt == 'C') {
                    ea8 ea8Var = new ea8();
                    ea8Var.c = (Float.parseFloat(split[i + 1]) - 26.0f) * 0.293f;
                    ea8Var.d = (Float.parseFloat(split[i + 2]) - 28.0f) * 0.293f;
                    ea8Var.e = (Float.parseFloat(split[i + 3]) - 26.0f) * 0.293f;
                    ea8Var.f = (Float.parseFloat(split[i + 4]) - 28.0f) * 0.293f;
                    ea8Var.a = (Float.parseFloat(split[i + 5]) - 26.0f) * 0.293f;
                    i += 6;
                    ea8Var.b = (Float.parseFloat(split[i]) - 28.0f) * 0.293f;
                    fa8Var.a.add(ea8Var);
                } else if (charAt == 'L') {
                    ga8 ga8Var = new ga8();
                    ga8Var.a = (Float.parseFloat(split[i + 1]) - 26.0f) * 0.293f;
                    i += 2;
                    ga8Var.b = (Float.parseFloat(split[i]) - 28.0f) * 0.293f;
                    fa8Var.a.add(ga8Var);
                } else if (charAt == 'M') {
                    ha8 ha8Var = new ha8();
                    ha8Var.a = (Float.parseFloat(split[i + 1]) - 26.0f) * 0.293f;
                    i += 2;
                    ha8Var.b = (Float.parseFloat(split[i]) - 28.0f) * 0.293f;
                    fa8Var.a.add(ha8Var);
                }
                i++;
            }
            this.c.add(fa8Var);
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
            fa8 fa8Var = null;
            fa8 fa8Var2 = null;
            for (int i = 0; i < size; i++) {
                fa8 fa8Var3 = (fa8) arrayList.get(i);
                if (fa8Var2 != null) {
                    float f4 = fa8Var2.b;
                    f3 = fa8Var3.b;
                }
                f3 = fa8Var3.b;
                if (f3 <= f) {
                    fa8Var2 = fa8Var3;
                }
                if ((fa8Var == null || fa8Var.b > f3) && f3 >= f) {
                    fa8Var = fa8Var3;
                }
            }
            if (fa8Var == fa8Var2) {
                fa8Var2 = null;
            }
            if (fa8Var2 != null && fa8Var == null) {
                fa8Var = fa8Var2;
                fa8Var2 = null;
            }
            if (fa8Var == null) {
                return;
            }
            ArrayList arrayList2 = fa8Var.a;
            if (fa8Var2 != null && fa8Var2.a.size() != arrayList2.size()) {
                return;
            }
            this.a.reset();
            int size2 = arrayList2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                Object obj = fa8Var2 != null ? fa8Var2.a.get(i2) : null;
                Object obj2 = arrayList2.get(i2);
                if (obj != null && obj.getClass() != obj2.getClass()) {
                    return;
                }
                if (fa8Var2 != null) {
                    float f5 = fa8Var2.b;
                    f2 = (f - f5) / (fa8Var.b - f5);
                } else {
                    f2 = 1.0f;
                }
                if (obj2 instanceof ha8) {
                    ha8 ha8Var = (ha8) obj2;
                    ha8 ha8Var2 = (ha8) obj;
                    Path path = this.a;
                    if (ha8Var2 != null) {
                        float f6 = ha8Var2.a;
                        float O = bm.O(((ha8Var.a - f6) * f2) + f6);
                        float f7 = ha8Var2.b;
                        path.moveTo(O, bm.O(((ha8Var.b - f7) * f2) + f7));
                    } else {
                        path.moveTo(bm.O(ha8Var.a), bm.O(ha8Var.b));
                    }
                } else if (obj2 instanceof ga8) {
                    ga8 ga8Var = (ga8) obj2;
                    ga8 ga8Var2 = (ga8) obj;
                    Path path2 = this.a;
                    if (ga8Var2 != null) {
                        float f8 = ga8Var2.a;
                        float O2 = bm.O(((ga8Var.a - f8) * f2) + f8);
                        float f9 = ga8Var2.b;
                        path2.lineTo(O2, bm.O(((ga8Var.b - f9) * f2) + f9));
                    } else {
                        path2.lineTo(bm.O(ga8Var.a), bm.O(ga8Var.b));
                    }
                } else if (obj2 instanceof ea8) {
                    ea8 ea8Var = (ea8) obj2;
                    ea8 ea8Var2 = (ea8) obj;
                    Path path3 = this.a;
                    if (ea8Var2 != null) {
                        float f10 = ea8Var2.c;
                        float O3 = bm.O(((ea8Var.c - f10) * f2) + f10);
                        float f11 = ea8Var2.d;
                        float O4 = bm.O(((ea8Var.d - f11) * f2) + f11);
                        float f12 = ea8Var2.e;
                        float O5 = bm.O(((ea8Var.e - f12) * f2) + f12);
                        float f13 = ea8Var2.f;
                        float O6 = bm.O(((ea8Var.f - f13) * f2) + f13);
                        float f14 = ea8Var2.a;
                        float O7 = bm.O(((ea8Var.a - f14) * f2) + f14);
                        float f15 = ea8Var2.b;
                        path3.cubicTo(O3, O4, O5, O6, O7, bm.O(((ea8Var.b - f15) * f2) + f15));
                    } else {
                        path3.cubicTo(bm.O(ea8Var.c), bm.O(ea8Var.d), bm.O(ea8Var.e), bm.O(ea8Var.f), bm.O(ea8Var.a), bm.O(ea8Var.b));
                    }
                }
            }
            this.a.close();
        }
        canvas.drawPath(this.a, paint);
    }
}
