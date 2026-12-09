// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class k98 {
    private Path a = new Path();
    public float b = -1.0f;
    public final ArrayList c = new ArrayList();

    public final void a(String str, float f) {
        try {
            h98 h98Var = new h98();
            h98Var.a = new ArrayList();
            h98Var.b = f * 1.0f;
            String[] split = str.split(" ");
            int i = 0;
            while (i < split.length) {
                char charAt = split[i].charAt(0);
                if (charAt == 'C') {
                    g98 g98Var = new g98();
                    g98Var.c = (Float.parseFloat(split[i + 1]) - 26.0f) * 0.293f;
                    g98Var.d = (Float.parseFloat(split[i + 2]) - 28.0f) * 0.293f;
                    g98Var.e = (Float.parseFloat(split[i + 3]) - 26.0f) * 0.293f;
                    g98Var.f = (Float.parseFloat(split[i + 4]) - 28.0f) * 0.293f;
                    g98Var.a = (Float.parseFloat(split[i + 5]) - 26.0f) * 0.293f;
                    i += 6;
                    g98Var.b = (Float.parseFloat(split[i]) - 28.0f) * 0.293f;
                    h98Var.a.add(g98Var);
                } else if (charAt == 'L') {
                    i98 i98Var = new i98();
                    i98Var.a = (Float.parseFloat(split[i + 1]) - 26.0f) * 0.293f;
                    i += 2;
                    i98Var.b = (Float.parseFloat(split[i]) - 28.0f) * 0.293f;
                    h98Var.a.add(i98Var);
                } else if (charAt == 'M') {
                    j98 j98Var = new j98();
                    j98Var.a = (Float.parseFloat(split[i + 1]) - 26.0f) * 0.293f;
                    i += 2;
                    j98Var.b = (Float.parseFloat(split[i]) - 28.0f) * 0.293f;
                    h98Var.a.add(j98Var);
                }
                i++;
            }
            this.c.add(h98Var);
        } catch (Exception e) {
            mf4.g(e, true);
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
            h98 h98Var = null;
            h98 h98Var2 = null;
            for (int i = 0; i < size; i++) {
                h98 h98Var3 = (h98) arrayList.get(i);
                if (h98Var2 != null) {
                    float f4 = h98Var2.b;
                    f3 = h98Var3.b;
                }
                f3 = h98Var3.b;
                if (f3 <= f) {
                    h98Var2 = h98Var3;
                }
                if ((h98Var == null || h98Var.b > f3) && f3 >= f) {
                    h98Var = h98Var3;
                }
            }
            if (h98Var == h98Var2) {
                h98Var2 = null;
            }
            if (h98Var2 != null && h98Var == null) {
                h98Var = h98Var2;
                h98Var2 = null;
            }
            if (h98Var == null) {
                return;
            }
            ArrayList arrayList2 = h98Var.a;
            if (h98Var2 != null && h98Var2.a.size() != arrayList2.size()) {
                return;
            }
            this.a.reset();
            int size2 = arrayList2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                Object obj = h98Var2 != null ? h98Var2.a.get(i2) : null;
                Object obj2 = arrayList2.get(i2);
                if (obj != null && obj.getClass() != obj2.getClass()) {
                    return;
                }
                if (h98Var2 != null) {
                    float f5 = h98Var2.b;
                    f2 = (f - f5) / (h98Var.b - f5);
                } else {
                    f2 = 1.0f;
                }
                if (obj2 instanceof j98) {
                    j98 j98Var = (j98) obj2;
                    j98 j98Var2 = (j98) obj;
                    Path path = this.a;
                    if (j98Var2 != null) {
                        float f6 = j98Var2.a;
                        float O = bm.O(((j98Var.a - f6) * f2) + f6);
                        float f7 = j98Var2.b;
                        path.moveTo(O, bm.O(((j98Var.b - f7) * f2) + f7));
                    } else {
                        path.moveTo(bm.O(j98Var.a), bm.O(j98Var.b));
                    }
                } else if (obj2 instanceof i98) {
                    i98 i98Var = (i98) obj2;
                    i98 i98Var2 = (i98) obj;
                    Path path2 = this.a;
                    if (i98Var2 != null) {
                        float f8 = i98Var2.a;
                        float O2 = bm.O(((i98Var.a - f8) * f2) + f8);
                        float f9 = i98Var2.b;
                        path2.lineTo(O2, bm.O(((i98Var.b - f9) * f2) + f9));
                    } else {
                        path2.lineTo(bm.O(i98Var.a), bm.O(i98Var.b));
                    }
                } else if (obj2 instanceof g98) {
                    g98 g98Var = (g98) obj2;
                    g98 g98Var2 = (g98) obj;
                    Path path3 = this.a;
                    if (g98Var2 != null) {
                        float f10 = g98Var2.c;
                        float O3 = bm.O(((g98Var.c - f10) * f2) + f10);
                        float f11 = g98Var2.d;
                        float O4 = bm.O(((g98Var.d - f11) * f2) + f11);
                        float f12 = g98Var2.e;
                        float O5 = bm.O(((g98Var.e - f12) * f2) + f12);
                        float f13 = g98Var2.f;
                        float O6 = bm.O(((g98Var.f - f13) * f2) + f13);
                        float f14 = g98Var2.a;
                        float O7 = bm.O(((g98Var.a - f14) * f2) + f14);
                        float f15 = g98Var2.b;
                        path3.cubicTo(O3, O4, O5, O6, O7, bm.O(((g98Var.b - f15) * f2) + f15));
                    } else {
                        path3.cubicTo(bm.O(g98Var.c), bm.O(g98Var.d), bm.O(g98Var.e), bm.O(g98Var.f), bm.O(g98Var.a), bm.O(g98Var.b));
                    }
                }
            }
            this.a.close();
        }
        canvas.drawPath(this.a, paint);
    }
}
