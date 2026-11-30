// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class n38 {
    private Path a = new Path();
    public float b = -1.0f;
    public final ArrayList c = new ArrayList();

    public final void a(String str, float f) {
        try {
            k38 k38Var = new k38();
            k38Var.a = new ArrayList();
            k38Var.b = f * 1.0f;
            String[] split = str.split(" ");
            int i = 0;
            while (i < split.length) {
                char charAt = split[i].charAt(0);
                if (charAt == 'C') {
                    j38 j38Var = new j38();
                    j38Var.c = (Float.parseFloat(split[i + 1]) - 26.0f) * 0.293f;
                    j38Var.d = (Float.parseFloat(split[i + 2]) - 28.0f) * 0.293f;
                    j38Var.e = (Float.parseFloat(split[i + 3]) - 26.0f) * 0.293f;
                    j38Var.f = (Float.parseFloat(split[i + 4]) - 28.0f) * 0.293f;
                    j38Var.a = (Float.parseFloat(split[i + 5]) - 26.0f) * 0.293f;
                    i += 6;
                    j38Var.b = (Float.parseFloat(split[i]) - 28.0f) * 0.293f;
                    k38Var.a.add(j38Var);
                } else if (charAt == 'L') {
                    l38 l38Var = new l38();
                    l38Var.a = (Float.parseFloat(split[i + 1]) - 26.0f) * 0.293f;
                    i += 2;
                    l38Var.b = (Float.parseFloat(split[i]) - 28.0f) * 0.293f;
                    k38Var.a.add(l38Var);
                } else if (charAt == 'M') {
                    m38 m38Var = new m38();
                    m38Var.a = (Float.parseFloat(split[i + 1]) - 26.0f) * 0.293f;
                    i += 2;
                    m38Var.b = (Float.parseFloat(split[i]) - 28.0f) * 0.293f;
                    k38Var.a.add(m38Var);
                }
                i++;
            }
            this.c.add(k38Var);
        } catch (Exception e) {
            yc4.g(e, true);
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
            k38 k38Var = null;
            k38 k38Var2 = null;
            for (int i = 0; i < size; i++) {
                k38 k38Var3 = (k38) arrayList.get(i);
                if (k38Var2 != null) {
                    float f4 = k38Var2.b;
                    f3 = k38Var3.b;
                }
                f3 = k38Var3.b;
                if (f3 <= f) {
                    k38Var2 = k38Var3;
                }
                if ((k38Var == null || k38Var.b > f3) && f3 >= f) {
                    k38Var = k38Var3;
                }
            }
            if (k38Var == k38Var2) {
                k38Var2 = null;
            }
            if (k38Var2 != null && k38Var == null) {
                k38Var = k38Var2;
                k38Var2 = null;
            }
            if (k38Var == null) {
                return;
            }
            ArrayList arrayList2 = k38Var.a;
            if (k38Var2 != null && k38Var2.a.size() != arrayList2.size()) {
                return;
            }
            this.a.reset();
            int size2 = arrayList2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                Object obj = k38Var2 != null ? k38Var2.a.get(i2) : null;
                Object obj2 = arrayList2.get(i2);
                if (obj != null && obj.getClass() != obj2.getClass()) {
                    return;
                }
                if (k38Var2 != null) {
                    float f5 = k38Var2.b;
                    f2 = (f - f5) / (k38Var.b - f5);
                } else {
                    f2 = 1.0f;
                }
                if (obj2 instanceof m38) {
                    m38 m38Var = (m38) obj2;
                    m38 m38Var2 = (m38) obj;
                    Path path = this.a;
                    if (m38Var2 != null) {
                        float f6 = m38Var2.a;
                        float O = gl.O(((m38Var.a - f6) * f2) + f6);
                        float f7 = m38Var2.b;
                        path.moveTo(O, gl.O(((m38Var.b - f7) * f2) + f7));
                    } else {
                        path.moveTo(gl.O(m38Var.a), gl.O(m38Var.b));
                    }
                } else if (obj2 instanceof l38) {
                    l38 l38Var = (l38) obj2;
                    l38 l38Var2 = (l38) obj;
                    Path path2 = this.a;
                    if (l38Var2 != null) {
                        float f8 = l38Var2.a;
                        float O2 = gl.O(((l38Var.a - f8) * f2) + f8);
                        float f9 = l38Var2.b;
                        path2.lineTo(O2, gl.O(((l38Var.b - f9) * f2) + f9));
                    } else {
                        path2.lineTo(gl.O(l38Var.a), gl.O(l38Var.b));
                    }
                } else if (obj2 instanceof j38) {
                    j38 j38Var = (j38) obj2;
                    j38 j38Var2 = (j38) obj;
                    Path path3 = this.a;
                    if (j38Var2 != null) {
                        float f10 = j38Var2.c;
                        float O3 = gl.O(((j38Var.c - f10) * f2) + f10);
                        float f11 = j38Var2.d;
                        float O4 = gl.O(((j38Var.d - f11) * f2) + f11);
                        float f12 = j38Var2.e;
                        float O5 = gl.O(((j38Var.e - f12) * f2) + f12);
                        float f13 = j38Var2.f;
                        float O6 = gl.O(((j38Var.f - f13) * f2) + f13);
                        float f14 = j38Var2.a;
                        float O7 = gl.O(((j38Var.a - f14) * f2) + f14);
                        float f15 = j38Var2.b;
                        path3.cubicTo(O3, O4, O5, O6, O7, gl.O(((j38Var.b - f15) * f2) + f15));
                    } else {
                        path3.cubicTo(gl.O(j38Var.c), gl.O(j38Var.d), gl.O(j38Var.e), gl.O(j38Var.f), gl.O(j38Var.a), gl.O(j38Var.b));
                    }
                }
            }
            this.a.close();
        }
        canvas.drawPath(this.a, paint);
    }
}
