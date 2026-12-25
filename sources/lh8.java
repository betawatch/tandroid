// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class lh8 {
    private Path a = new Path();
    public float b = -1.0f;
    public final ArrayList c = new ArrayList();

    public final void a(String str, float f) {
        try {
            ih8 ih8Var = new ih8();
            ih8Var.a = new ArrayList();
            ih8Var.b = f * 1.0f;
            String[] split = str.split(" ");
            int i = 0;
            while (i < split.length) {
                char charAt = split[i].charAt(0);
                if (charAt == 'C') {
                    hh8 hh8Var = new hh8();
                    hh8Var.c = (Float.parseFloat(split[i + 1]) - 26.0f) * 0.293f;
                    hh8Var.d = (Float.parseFloat(split[i + 2]) - 28.0f) * 0.293f;
                    hh8Var.e = (Float.parseFloat(split[i + 3]) - 26.0f) * 0.293f;
                    hh8Var.f = (Float.parseFloat(split[i + 4]) - 28.0f) * 0.293f;
                    hh8Var.a = (Float.parseFloat(split[i + 5]) - 26.0f) * 0.293f;
                    i += 6;
                    hh8Var.b = (Float.parseFloat(split[i]) - 28.0f) * 0.293f;
                    ih8Var.a.add(hh8Var);
                } else if (charAt == 'L') {
                    jh8 jh8Var = new jh8();
                    jh8Var.a = (Float.parseFloat(split[i + 1]) - 26.0f) * 0.293f;
                    i += 2;
                    jh8Var.b = (Float.parseFloat(split[i]) - 28.0f) * 0.293f;
                    ih8Var.a.add(jh8Var);
                } else if (charAt == 'M') {
                    kh8 kh8Var = new kh8();
                    kh8Var.a = (Float.parseFloat(split[i + 1]) - 26.0f) * 0.293f;
                    i += 2;
                    kh8Var.b = (Float.parseFloat(split[i]) - 28.0f) * 0.293f;
                    ih8Var.a.add(kh8Var);
                }
                i++;
            }
            this.c.add(ih8Var);
        } catch (Exception e) {
            rk4.g(e, true);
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
            ih8 ih8Var = null;
            ih8 ih8Var2 = null;
            for (int i = 0; i < size; i++) {
                ih8 ih8Var3 = (ih8) arrayList.get(i);
                if (ih8Var2 != null) {
                    float f4 = ih8Var2.b;
                    f3 = ih8Var3.b;
                }
                f3 = ih8Var3.b;
                if (f3 <= f) {
                    ih8Var2 = ih8Var3;
                }
                if ((ih8Var == null || ih8Var.b > f3) && f3 >= f) {
                    ih8Var = ih8Var3;
                }
            }
            if (ih8Var == ih8Var2) {
                ih8Var2 = null;
            }
            if (ih8Var2 != null && ih8Var == null) {
                ih8Var = ih8Var2;
                ih8Var2 = null;
            }
            if (ih8Var == null) {
                return;
            }
            ArrayList arrayList2 = ih8Var.a;
            if (ih8Var2 != null && ih8Var2.a.size() != arrayList2.size()) {
                return;
            }
            this.a.reset();
            int size2 = arrayList2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                Object obj = ih8Var2 != null ? ih8Var2.a.get(i2) : null;
                Object obj2 = arrayList2.get(i2);
                if (obj != null && obj.getClass() != obj2.getClass()) {
                    return;
                }
                if (ih8Var2 != null) {
                    float f5 = ih8Var2.b;
                    f2 = (f - f5) / (ih8Var.b - f5);
                } else {
                    f2 = 1.0f;
                }
                if (obj2 instanceof kh8) {
                    kh8 kh8Var = (kh8) obj2;
                    kh8 kh8Var2 = (kh8) obj;
                    Path path = this.a;
                    if (kh8Var2 != null) {
                        float f6 = kh8Var2.a;
                        float O = cn.O(((kh8Var.a - f6) * f2) + f6);
                        float f7 = kh8Var2.b;
                        path.moveTo(O, cn.O(((kh8Var.b - f7) * f2) + f7));
                    } else {
                        path.moveTo(cn.O(kh8Var.a), cn.O(kh8Var.b));
                    }
                } else if (obj2 instanceof jh8) {
                    jh8 jh8Var = (jh8) obj2;
                    jh8 jh8Var2 = (jh8) obj;
                    Path path2 = this.a;
                    if (jh8Var2 != null) {
                        float f8 = jh8Var2.a;
                        float O2 = cn.O(((jh8Var.a - f8) * f2) + f8);
                        float f9 = jh8Var2.b;
                        path2.lineTo(O2, cn.O(((jh8Var.b - f9) * f2) + f9));
                    } else {
                        path2.lineTo(cn.O(jh8Var.a), cn.O(jh8Var.b));
                    }
                } else if (obj2 instanceof hh8) {
                    hh8 hh8Var = (hh8) obj2;
                    hh8 hh8Var2 = (hh8) obj;
                    Path path3 = this.a;
                    if (hh8Var2 != null) {
                        float f10 = hh8Var2.c;
                        float O3 = cn.O(((hh8Var.c - f10) * f2) + f10);
                        float f11 = hh8Var2.d;
                        float O4 = cn.O(((hh8Var.d - f11) * f2) + f11);
                        float f12 = hh8Var2.e;
                        float O5 = cn.O(((hh8Var.e - f12) * f2) + f12);
                        float f13 = hh8Var2.f;
                        float O6 = cn.O(((hh8Var.f - f13) * f2) + f13);
                        float f14 = hh8Var2.a;
                        float O7 = cn.O(((hh8Var.a - f14) * f2) + f14);
                        float f15 = hh8Var2.b;
                        path3.cubicTo(O3, O4, O5, O6, O7, cn.O(((hh8Var.b - f15) * f2) + f15));
                    } else {
                        path3.cubicTo(cn.O(hh8Var.c), cn.O(hh8Var.d), cn.O(hh8Var.e), cn.O(hh8Var.f), cn.O(hh8Var.a), cn.O(hh8Var.b));
                    }
                }
            }
            this.a.close();
        }
        canvas.drawPath(this.a, paint);
    }
}
