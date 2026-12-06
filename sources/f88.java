// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class f88 {
    private Path a = new Path();
    public float b = -1.0f;
    public final ArrayList c = new ArrayList();

    public final void a(String str, float f) {
        try {
            c88 c88Var = new c88();
            c88Var.a = new ArrayList();
            c88Var.b = f * 1.0f;
            String[] split = str.split(" ");
            int i = 0;
            while (i < split.length) {
                char charAt = split[i].charAt(0);
                if (charAt == 'C') {
                    b88 b88Var = new b88();
                    b88Var.c = (Float.parseFloat(split[i + 1]) - 26.0f) * 0.293f;
                    b88Var.d = (Float.parseFloat(split[i + 2]) - 28.0f) * 0.293f;
                    b88Var.e = (Float.parseFloat(split[i + 3]) - 26.0f) * 0.293f;
                    b88Var.f = (Float.parseFloat(split[i + 4]) - 28.0f) * 0.293f;
                    b88Var.a = (Float.parseFloat(split[i + 5]) - 26.0f) * 0.293f;
                    i += 6;
                    b88Var.b = (Float.parseFloat(split[i]) - 28.0f) * 0.293f;
                    c88Var.a.add(b88Var);
                } else if (charAt == 'L') {
                    d88 d88Var = new d88();
                    d88Var.a = (Float.parseFloat(split[i + 1]) - 26.0f) * 0.293f;
                    i += 2;
                    d88Var.b = (Float.parseFloat(split[i]) - 28.0f) * 0.293f;
                    c88Var.a.add(d88Var);
                } else if (charAt == 'M') {
                    e88 e88Var = new e88();
                    e88Var.a = (Float.parseFloat(split[i + 1]) - 26.0f) * 0.293f;
                    i += 2;
                    e88Var.b = (Float.parseFloat(split[i]) - 28.0f) * 0.293f;
                    c88Var.a.add(e88Var);
                }
                i++;
            }
            this.c.add(c88Var);
        } catch (Exception e) {
            if4.g(e, true);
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
            c88 c88Var = null;
            c88 c88Var2 = null;
            for (int i = 0; i < size; i++) {
                c88 c88Var3 = (c88) arrayList.get(i);
                if (c88Var2 != null) {
                    float f4 = c88Var2.b;
                    f3 = c88Var3.b;
                }
                f3 = c88Var3.b;
                if (f3 <= f) {
                    c88Var2 = c88Var3;
                }
                if ((c88Var == null || c88Var.b > f3) && f3 >= f) {
                    c88Var = c88Var3;
                }
            }
            if (c88Var == c88Var2) {
                c88Var2 = null;
            }
            if (c88Var2 != null && c88Var == null) {
                c88Var = c88Var2;
                c88Var2 = null;
            }
            if (c88Var == null) {
                return;
            }
            ArrayList arrayList2 = c88Var.a;
            if (c88Var2 != null && c88Var2.a.size() != arrayList2.size()) {
                return;
            }
            this.a.reset();
            int size2 = arrayList2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                Object obj = c88Var2 != null ? c88Var2.a.get(i2) : null;
                Object obj2 = arrayList2.get(i2);
                if (obj != null && obj.getClass() != obj2.getClass()) {
                    return;
                }
                if (c88Var2 != null) {
                    float f5 = c88Var2.b;
                    f2 = (f - f5) / (c88Var.b - f5);
                } else {
                    f2 = 1.0f;
                }
                if (obj2 instanceof e88) {
                    e88 e88Var = (e88) obj2;
                    e88 e88Var2 = (e88) obj;
                    Path path = this.a;
                    if (e88Var2 != null) {
                        float f6 = e88Var2.a;
                        float O = ul.O(((e88Var.a - f6) * f2) + f6);
                        float f7 = e88Var2.b;
                        path.moveTo(O, ul.O(((e88Var.b - f7) * f2) + f7));
                    } else {
                        path.moveTo(ul.O(e88Var.a), ul.O(e88Var.b));
                    }
                } else if (obj2 instanceof d88) {
                    d88 d88Var = (d88) obj2;
                    d88 d88Var2 = (d88) obj;
                    Path path2 = this.a;
                    if (d88Var2 != null) {
                        float f8 = d88Var2.a;
                        float O2 = ul.O(((d88Var.a - f8) * f2) + f8);
                        float f9 = d88Var2.b;
                        path2.lineTo(O2, ul.O(((d88Var.b - f9) * f2) + f9));
                    } else {
                        path2.lineTo(ul.O(d88Var.a), ul.O(d88Var.b));
                    }
                } else if (obj2 instanceof b88) {
                    b88 b88Var = (b88) obj2;
                    b88 b88Var2 = (b88) obj;
                    Path path3 = this.a;
                    if (b88Var2 != null) {
                        float f10 = b88Var2.c;
                        float O3 = ul.O(((b88Var.c - f10) * f2) + f10);
                        float f11 = b88Var2.d;
                        float O4 = ul.O(((b88Var.d - f11) * f2) + f11);
                        float f12 = b88Var2.e;
                        float O5 = ul.O(((b88Var.e - f12) * f2) + f12);
                        float f13 = b88Var2.f;
                        float O6 = ul.O(((b88Var.f - f13) * f2) + f13);
                        float f14 = b88Var2.a;
                        float O7 = ul.O(((b88Var.a - f14) * f2) + f14);
                        float f15 = b88Var2.b;
                        path3.cubicTo(O3, O4, O5, O6, O7, ul.O(((b88Var.b - f15) * f2) + f15));
                    } else {
                        path3.cubicTo(ul.O(b88Var.c), ul.O(b88Var.d), ul.O(b88Var.e), ul.O(b88Var.f), ul.O(b88Var.a), ul.O(b88Var.b));
                    }
                }
            }
            this.a.close();
        }
        canvas.drawPath(this.a, paint);
    }
}
