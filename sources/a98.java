// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class a98 {
    private Path a = new Path();
    public float b = -1.0f;
    public final ArrayList c = new ArrayList();

    public final void a(String str, float f) {
        try {
            x88 x88Var = new x88();
            x88Var.a = new ArrayList();
            x88Var.b = f * 1.0f;
            String[] split = str.split(" ");
            int i = 0;
            while (i < split.length) {
                char charAt = split[i].charAt(0);
                if (charAt == 'C') {
                    w88 w88Var = new w88();
                    w88Var.c = (Float.parseFloat(split[i + 1]) - 26.0f) * 0.293f;
                    w88Var.d = (Float.parseFloat(split[i + 2]) - 28.0f) * 0.293f;
                    w88Var.e = (Float.parseFloat(split[i + 3]) - 26.0f) * 0.293f;
                    w88Var.f = (Float.parseFloat(split[i + 4]) - 28.0f) * 0.293f;
                    w88Var.a = (Float.parseFloat(split[i + 5]) - 26.0f) * 0.293f;
                    i += 6;
                    w88Var.b = (Float.parseFloat(split[i]) - 28.0f) * 0.293f;
                    x88Var.a.add(w88Var);
                } else if (charAt == 'L') {
                    y88 y88Var = new y88();
                    y88Var.a = (Float.parseFloat(split[i + 1]) - 26.0f) * 0.293f;
                    i += 2;
                    y88Var.b = (Float.parseFloat(split[i]) - 28.0f) * 0.293f;
                    x88Var.a.add(y88Var);
                } else if (charAt == 'M') {
                    z88 z88Var = new z88();
                    z88Var.a = (Float.parseFloat(split[i + 1]) - 26.0f) * 0.293f;
                    i += 2;
                    z88Var.b = (Float.parseFloat(split[i]) - 28.0f) * 0.293f;
                    x88Var.a.add(z88Var);
                }
                i++;
            }
            this.c.add(x88Var);
        } catch (Exception e) {
            lf4.g(e, true);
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
            x88 x88Var = null;
            x88 x88Var2 = null;
            for (int i = 0; i < size; i++) {
                x88 x88Var3 = (x88) arrayList.get(i);
                if (x88Var2 != null) {
                    float f4 = x88Var2.b;
                    f3 = x88Var3.b;
                }
                f3 = x88Var3.b;
                if (f3 <= f) {
                    x88Var2 = x88Var3;
                }
                if ((x88Var == null || x88Var.b > f3) && f3 >= f) {
                    x88Var = x88Var3;
                }
            }
            if (x88Var == x88Var2) {
                x88Var2 = null;
            }
            if (x88Var2 != null && x88Var == null) {
                x88Var = x88Var2;
                x88Var2 = null;
            }
            if (x88Var == null) {
                return;
            }
            ArrayList arrayList2 = x88Var.a;
            if (x88Var2 != null && x88Var2.a.size() != arrayList2.size()) {
                return;
            }
            this.a.reset();
            int size2 = arrayList2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                Object obj = x88Var2 != null ? x88Var2.a.get(i2) : null;
                Object obj2 = arrayList2.get(i2);
                if (obj != null && obj.getClass() != obj2.getClass()) {
                    return;
                }
                if (x88Var2 != null) {
                    float f5 = x88Var2.b;
                    f2 = (f - f5) / (x88Var.b - f5);
                } else {
                    f2 = 1.0f;
                }
                if (obj2 instanceof z88) {
                    z88 z88Var = (z88) obj2;
                    z88 z88Var2 = (z88) obj;
                    Path path = this.a;
                    if (z88Var2 != null) {
                        float f6 = z88Var2.a;
                        float O = am.O(((z88Var.a - f6) * f2) + f6);
                        float f7 = z88Var2.b;
                        path.moveTo(O, am.O(((z88Var.b - f7) * f2) + f7));
                    } else {
                        path.moveTo(am.O(z88Var.a), am.O(z88Var.b));
                    }
                } else if (obj2 instanceof y88) {
                    y88 y88Var = (y88) obj2;
                    y88 y88Var2 = (y88) obj;
                    Path path2 = this.a;
                    if (y88Var2 != null) {
                        float f8 = y88Var2.a;
                        float O2 = am.O(((y88Var.a - f8) * f2) + f8);
                        float f9 = y88Var2.b;
                        path2.lineTo(O2, am.O(((y88Var.b - f9) * f2) + f9));
                    } else {
                        path2.lineTo(am.O(y88Var.a), am.O(y88Var.b));
                    }
                } else if (obj2 instanceof w88) {
                    w88 w88Var = (w88) obj2;
                    w88 w88Var2 = (w88) obj;
                    Path path3 = this.a;
                    if (w88Var2 != null) {
                        float f10 = w88Var2.c;
                        float O3 = am.O(((w88Var.c - f10) * f2) + f10);
                        float f11 = w88Var2.d;
                        float O4 = am.O(((w88Var.d - f11) * f2) + f11);
                        float f12 = w88Var2.e;
                        float O5 = am.O(((w88Var.e - f12) * f2) + f12);
                        float f13 = w88Var2.f;
                        float O6 = am.O(((w88Var.f - f13) * f2) + f13);
                        float f14 = w88Var2.a;
                        float O7 = am.O(((w88Var.a - f14) * f2) + f14);
                        float f15 = w88Var2.b;
                        path3.cubicTo(O3, O4, O5, O6, O7, am.O(((w88Var.b - f15) * f2) + f15));
                    } else {
                        path3.cubicTo(am.O(w88Var.c), am.O(w88Var.d), am.O(w88Var.e), am.O(w88Var.f), am.O(w88Var.a), am.O(w88Var.b));
                    }
                }
            }
            this.a.close();
        }
        canvas.drawPath(this.a, paint);
    }
}
