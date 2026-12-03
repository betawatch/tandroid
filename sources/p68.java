// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import java.util.ArrayList;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class p68 {
    private Path a = new Path();
    public float b = -1.0f;
    public final ArrayList c = new ArrayList();

    public final void a(String str, float f) {
        try {
            m68 m68Var = new m68();
            m68Var.a = new ArrayList();
            m68Var.b = f * 1.0f;
            String[] split = str.split(" ");
            int i = 0;
            while (i < split.length) {
                char charAt = split[i].charAt(0);
                if (charAt == 'C') {
                    l68 l68Var = new l68();
                    l68Var.c = (Float.parseFloat(split[i + 1]) - 26.0f) * 0.293f;
                    l68Var.d = (Float.parseFloat(split[i + 2]) - 28.0f) * 0.293f;
                    l68Var.e = (Float.parseFloat(split[i + 3]) - 26.0f) * 0.293f;
                    l68Var.f = (Float.parseFloat(split[i + 4]) - 28.0f) * 0.293f;
                    l68Var.a = (Float.parseFloat(split[i + 5]) - 26.0f) * 0.293f;
                    i += 6;
                    l68Var.b = (Float.parseFloat(split[i]) - 28.0f) * 0.293f;
                    m68Var.a.add(l68Var);
                } else if (charAt == 'L') {
                    n68 n68Var = new n68();
                    n68Var.a = (Float.parseFloat(split[i + 1]) - 26.0f) * 0.293f;
                    i += 2;
                    n68Var.b = (Float.parseFloat(split[i]) - 28.0f) * 0.293f;
                    m68Var.a.add(n68Var);
                } else if (charAt == 'M') {
                    o68 o68Var = new o68();
                    o68Var.a = (Float.parseFloat(split[i + 1]) - 26.0f) * 0.293f;
                    i += 2;
                    o68Var.b = (Float.parseFloat(split[i]) - 28.0f) * 0.293f;
                    m68Var.a.add(o68Var);
                }
                i++;
            }
            this.c.add(m68Var);
        } catch (Exception e) {
            ve4.g(e, true);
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
            m68 m68Var = null;
            m68 m68Var2 = null;
            for (int i = 0; i < size; i++) {
                m68 m68Var3 = (m68) arrayList.get(i);
                if (m68Var2 != null) {
                    float f4 = m68Var2.b;
                    f3 = m68Var3.b;
                }
                f3 = m68Var3.b;
                if (f3 <= f) {
                    m68Var2 = m68Var3;
                }
                if ((m68Var == null || m68Var.b > f3) && f3 >= f) {
                    m68Var = m68Var3;
                }
            }
            if (m68Var == m68Var2) {
                m68Var2 = null;
            }
            if (m68Var2 != null && m68Var == null) {
                m68Var = m68Var2;
                m68Var2 = null;
            }
            if (m68Var == null) {
                return;
            }
            ArrayList arrayList2 = m68Var.a;
            if (m68Var2 != null && m68Var2.a.size() != arrayList2.size()) {
                return;
            }
            this.a.reset();
            int size2 = arrayList2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                Object obj = m68Var2 != null ? m68Var2.a.get(i2) : null;
                Object obj2 = arrayList2.get(i2);
                if (obj != null && obj.getClass() != obj2.getClass()) {
                    return;
                }
                if (m68Var2 != null) {
                    float f5 = m68Var2.b;
                    f2 = (f - f5) / (m68Var.b - f5);
                } else {
                    f2 = 1.0f;
                }
                if (obj2 instanceof o68) {
                    o68 o68Var = (o68) obj2;
                    o68 o68Var2 = (o68) obj;
                    Path path = this.a;
                    if (o68Var2 != null) {
                        float f6 = o68Var2.a;
                        float O = ol.O(((o68Var.a - f6) * f2) + f6);
                        float f7 = o68Var2.b;
                        path.moveTo(O, ol.O(((o68Var.b - f7) * f2) + f7));
                    } else {
                        path.moveTo(ol.O(o68Var.a), ol.O(o68Var.b));
                    }
                } else if (obj2 instanceof n68) {
                    n68 n68Var = (n68) obj2;
                    n68 n68Var2 = (n68) obj;
                    Path path2 = this.a;
                    if (n68Var2 != null) {
                        float f8 = n68Var2.a;
                        float O2 = ol.O(((n68Var.a - f8) * f2) + f8);
                        float f9 = n68Var2.b;
                        path2.lineTo(O2, ol.O(((n68Var.b - f9) * f2) + f9));
                    } else {
                        path2.lineTo(ol.O(n68Var.a), ol.O(n68Var.b));
                    }
                } else if (obj2 instanceof l68) {
                    l68 l68Var = (l68) obj2;
                    l68 l68Var2 = (l68) obj;
                    Path path3 = this.a;
                    if (l68Var2 != null) {
                        float f10 = l68Var2.c;
                        float O3 = ol.O(((l68Var.c - f10) * f2) + f10);
                        float f11 = l68Var2.d;
                        float O4 = ol.O(((l68Var.d - f11) * f2) + f11);
                        float f12 = l68Var2.e;
                        float O5 = ol.O(((l68Var.e - f12) * f2) + f12);
                        float f13 = l68Var2.f;
                        float O6 = ol.O(((l68Var.f - f13) * f2) + f13);
                        float f14 = l68Var2.a;
                        float O7 = ol.O(((l68Var.a - f14) * f2) + f14);
                        float f15 = l68Var2.b;
                        path3.cubicTo(O3, O4, O5, O6, O7, ol.O(((l68Var.b - f15) * f2) + f15));
                    } else {
                        path3.cubicTo(ol.O(l68Var.c), ol.O(l68Var.d), ol.O(l68Var.e), ol.O(l68Var.f), ol.O(l68Var.a), ol.O(l68Var.b));
                    }
                }
            }
            this.a.close();
        }
        canvas.drawPath(this.a, paint);
    }
}
