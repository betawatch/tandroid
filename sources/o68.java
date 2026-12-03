// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class o68 {
    private Path a = new Path();
    public float b = -1.0f;
    public final ArrayList c = new ArrayList();

    public final void a(String str, float f) {
        try {
            l68 l68Var = new l68();
            l68Var.a = new ArrayList();
            l68Var.b = f * 1.0f;
            String[] split = str.split(" ");
            int i = 0;
            while (i < split.length) {
                char charAt = split[i].charAt(0);
                if (charAt == 'C') {
                    k68 k68Var = new k68();
                    k68Var.c = (Float.parseFloat(split[i + 1]) - 26.0f) * 0.293f;
                    k68Var.d = (Float.parseFloat(split[i + 2]) - 28.0f) * 0.293f;
                    k68Var.e = (Float.parseFloat(split[i + 3]) - 26.0f) * 0.293f;
                    k68Var.f = (Float.parseFloat(split[i + 4]) - 28.0f) * 0.293f;
                    k68Var.a = (Float.parseFloat(split[i + 5]) - 26.0f) * 0.293f;
                    i += 6;
                    k68Var.b = (Float.parseFloat(split[i]) - 28.0f) * 0.293f;
                    l68Var.a.add(k68Var);
                } else if (charAt == 'L') {
                    m68 m68Var = new m68();
                    m68Var.a = (Float.parseFloat(split[i + 1]) - 26.0f) * 0.293f;
                    i += 2;
                    m68Var.b = (Float.parseFloat(split[i]) - 28.0f) * 0.293f;
                    l68Var.a.add(m68Var);
                } else if (charAt == 'M') {
                    n68 n68Var = new n68();
                    n68Var.a = (Float.parseFloat(split[i + 1]) - 26.0f) * 0.293f;
                    i += 2;
                    n68Var.b = (Float.parseFloat(split[i]) - 28.0f) * 0.293f;
                    l68Var.a.add(n68Var);
                }
                i++;
            }
            this.c.add(l68Var);
        } catch (Exception e) {
            ue4.g(e, true);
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
            l68 l68Var = null;
            l68 l68Var2 = null;
            for (int i = 0; i < size; i++) {
                l68 l68Var3 = (l68) arrayList.get(i);
                if (l68Var2 != null) {
                    float f4 = l68Var2.b;
                    f3 = l68Var3.b;
                }
                f3 = l68Var3.b;
                if (f3 <= f) {
                    l68Var2 = l68Var3;
                }
                if ((l68Var == null || l68Var.b > f3) && f3 >= f) {
                    l68Var = l68Var3;
                }
            }
            if (l68Var == l68Var2) {
                l68Var2 = null;
            }
            if (l68Var2 != null && l68Var == null) {
                l68Var = l68Var2;
                l68Var2 = null;
            }
            if (l68Var == null) {
                return;
            }
            ArrayList arrayList2 = l68Var.a;
            if (l68Var2 != null && l68Var2.a.size() != arrayList2.size()) {
                return;
            }
            this.a.reset();
            int size2 = arrayList2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                Object obj = l68Var2 != null ? l68Var2.a.get(i2) : null;
                Object obj2 = arrayList2.get(i2);
                if (obj != null && obj.getClass() != obj2.getClass()) {
                    return;
                }
                if (l68Var2 != null) {
                    float f5 = l68Var2.b;
                    f2 = (f - f5) / (l68Var.b - f5);
                } else {
                    f2 = 1.0f;
                }
                if (obj2 instanceof n68) {
                    n68 n68Var = (n68) obj2;
                    n68 n68Var2 = (n68) obj;
                    Path path = this.a;
                    if (n68Var2 != null) {
                        float f6 = n68Var2.a;
                        float O = ol.O(((n68Var.a - f6) * f2) + f6);
                        float f7 = n68Var2.b;
                        path.moveTo(O, ol.O(((n68Var.b - f7) * f2) + f7));
                    } else {
                        path.moveTo(ol.O(n68Var.a), ol.O(n68Var.b));
                    }
                } else if (obj2 instanceof m68) {
                    m68 m68Var = (m68) obj2;
                    m68 m68Var2 = (m68) obj;
                    Path path2 = this.a;
                    if (m68Var2 != null) {
                        float f8 = m68Var2.a;
                        float O2 = ol.O(((m68Var.a - f8) * f2) + f8);
                        float f9 = m68Var2.b;
                        path2.lineTo(O2, ol.O(((m68Var.b - f9) * f2) + f9));
                    } else {
                        path2.lineTo(ol.O(m68Var.a), ol.O(m68Var.b));
                    }
                } else if (obj2 instanceof k68) {
                    k68 k68Var = (k68) obj2;
                    k68 k68Var2 = (k68) obj;
                    Path path3 = this.a;
                    if (k68Var2 != null) {
                        float f10 = k68Var2.c;
                        float O3 = ol.O(((k68Var.c - f10) * f2) + f10);
                        float f11 = k68Var2.d;
                        float O4 = ol.O(((k68Var.d - f11) * f2) + f11);
                        float f12 = k68Var2.e;
                        float O5 = ol.O(((k68Var.e - f12) * f2) + f12);
                        float f13 = k68Var2.f;
                        float O6 = ol.O(((k68Var.f - f13) * f2) + f13);
                        float f14 = k68Var2.a;
                        float O7 = ol.O(((k68Var.a - f14) * f2) + f14);
                        float f15 = k68Var2.b;
                        path3.cubicTo(O3, O4, O5, O6, O7, ol.O(((k68Var.b - f15) * f2) + f15));
                    } else {
                        path3.cubicTo(ol.O(k68Var.c), ol.O(k68Var.d), ol.O(k68Var.e), ol.O(k68Var.f), ol.O(k68Var.a), ol.O(k68Var.b));
                    }
                }
            }
            this.a.close();
        }
        canvas.drawPath(this.a, paint);
    }
}
