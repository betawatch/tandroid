// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class k78 {
    private Path a = new Path();
    public float b = -1.0f;
    public final ArrayList c = new ArrayList();

    public final void a(String str, float f) {
        try {
            h78 h78Var = new h78();
            h78Var.a = new ArrayList();
            h78Var.b = f * 1.0f;
            String[] split = str.split(" ");
            int i = 0;
            while (i < split.length) {
                char charAt = split[i].charAt(0);
                if (charAt == 'C') {
                    g78 g78Var = new g78();
                    g78Var.c = (Float.parseFloat(split[i + 1]) - 26.0f) * 0.293f;
                    g78Var.d = (Float.parseFloat(split[i + 2]) - 28.0f) * 0.293f;
                    g78Var.e = (Float.parseFloat(split[i + 3]) - 26.0f) * 0.293f;
                    g78Var.f = (Float.parseFloat(split[i + 4]) - 28.0f) * 0.293f;
                    g78Var.a = (Float.parseFloat(split[i + 5]) - 26.0f) * 0.293f;
                    i += 6;
                    g78Var.b = (Float.parseFloat(split[i]) - 28.0f) * 0.293f;
                    h78Var.a.add(g78Var);
                } else if (charAt == 'L') {
                    i78 i78Var = new i78();
                    i78Var.a = (Float.parseFloat(split[i + 1]) - 26.0f) * 0.293f;
                    i += 2;
                    i78Var.b = (Float.parseFloat(split[i]) - 28.0f) * 0.293f;
                    h78Var.a.add(i78Var);
                } else if (charAt == 'M') {
                    j78 j78Var = new j78();
                    j78Var.a = (Float.parseFloat(split[i + 1]) - 26.0f) * 0.293f;
                    i += 2;
                    j78Var.b = (Float.parseFloat(split[i]) - 28.0f) * 0.293f;
                    h78Var.a.add(j78Var);
                }
                i++;
            }
            this.c.add(h78Var);
        } catch (Exception e) {
            qe4.g(e, true);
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
            h78 h78Var = null;
            h78 h78Var2 = null;
            for (int i = 0; i < size; i++) {
                h78 h78Var3 = (h78) arrayList.get(i);
                if (h78Var2 != null) {
                    float f4 = h78Var2.b;
                    f3 = h78Var3.b;
                }
                f3 = h78Var3.b;
                if (f3 <= f) {
                    h78Var2 = h78Var3;
                }
                if ((h78Var == null || h78Var.b > f3) && f3 >= f) {
                    h78Var = h78Var3;
                }
            }
            if (h78Var == h78Var2) {
                h78Var2 = null;
            }
            if (h78Var2 != null && h78Var == null) {
                h78Var = h78Var2;
                h78Var2 = null;
            }
            if (h78Var == null) {
                return;
            }
            ArrayList arrayList2 = h78Var.a;
            if (h78Var2 != null && h78Var2.a.size() != arrayList2.size()) {
                return;
            }
            this.a.reset();
            int size2 = arrayList2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                Object obj = h78Var2 != null ? h78Var2.a.get(i2) : null;
                Object obj2 = arrayList2.get(i2);
                if (obj != null && obj.getClass() != obj2.getClass()) {
                    return;
                }
                if (h78Var2 != null) {
                    float f5 = h78Var2.b;
                    f2 = (f - f5) / (h78Var.b - f5);
                } else {
                    f2 = 1.0f;
                }
                if (obj2 instanceof j78) {
                    j78 j78Var = (j78) obj2;
                    j78 j78Var2 = (j78) obj;
                    Path path = this.a;
                    if (j78Var2 != null) {
                        float f6 = j78Var2.a;
                        float O = pm.O(((j78Var.a - f6) * f2) + f6);
                        float f7 = j78Var2.b;
                        path.moveTo(O, pm.O(((j78Var.b - f7) * f2) + f7));
                    } else {
                        path.moveTo(pm.O(j78Var.a), pm.O(j78Var.b));
                    }
                } else if (obj2 instanceof i78) {
                    i78 i78Var = (i78) obj2;
                    i78 i78Var2 = (i78) obj;
                    Path path2 = this.a;
                    if (i78Var2 != null) {
                        float f8 = i78Var2.a;
                        float O2 = pm.O(((i78Var.a - f8) * f2) + f8);
                        float f9 = i78Var2.b;
                        path2.lineTo(O2, pm.O(((i78Var.b - f9) * f2) + f9));
                    } else {
                        path2.lineTo(pm.O(i78Var.a), pm.O(i78Var.b));
                    }
                } else if (obj2 instanceof g78) {
                    g78 g78Var = (g78) obj2;
                    g78 g78Var2 = (g78) obj;
                    Path path3 = this.a;
                    if (g78Var2 != null) {
                        float f10 = g78Var2.c;
                        float O3 = pm.O(((g78Var.c - f10) * f2) + f10);
                        float f11 = g78Var2.d;
                        float O4 = pm.O(((g78Var.d - f11) * f2) + f11);
                        float f12 = g78Var2.e;
                        float O5 = pm.O(((g78Var.e - f12) * f2) + f12);
                        float f13 = g78Var2.f;
                        float O6 = pm.O(((g78Var.f - f13) * f2) + f13);
                        float f14 = g78Var2.a;
                        float O7 = pm.O(((g78Var.a - f14) * f2) + f14);
                        float f15 = g78Var2.b;
                        path3.cubicTo(O3, O4, O5, O6, O7, pm.O(((g78Var.b - f15) * f2) + f15));
                    } else {
                        path3.cubicTo(pm.O(g78Var.c), pm.O(g78Var.d), pm.O(g78Var.e), pm.O(g78Var.f), pm.O(g78Var.a), pm.O(g78Var.b));
                    }
                }
            }
            this.a.close();
        }
        canvas.drawPath(this.a, paint);
    }
}
