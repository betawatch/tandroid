// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class gi8 {
    private Path a = new Path();
    public float b = -1.0f;
    public final ArrayList c = new ArrayList();

    public final void a(String str, float f) {
        try {
            di8 di8Var = new di8();
            di8Var.a = new ArrayList();
            di8Var.b = f * 1.0f;
            String[] split = str.split(" ");
            int i = 0;
            while (i < split.length) {
                char charAt = split[i].charAt(0);
                if (charAt == 'C') {
                    ci8 ci8Var = new ci8();
                    ci8Var.c = (Float.parseFloat(split[i + 1]) - 26.0f) * 0.293f;
                    ci8Var.d = (Float.parseFloat(split[i + 2]) - 28.0f) * 0.293f;
                    ci8Var.e = (Float.parseFloat(split[i + 3]) - 26.0f) * 0.293f;
                    ci8Var.f = (Float.parseFloat(split[i + 4]) - 28.0f) * 0.293f;
                    ci8Var.a = (Float.parseFloat(split[i + 5]) - 26.0f) * 0.293f;
                    i += 6;
                    ci8Var.b = (Float.parseFloat(split[i]) - 28.0f) * 0.293f;
                    di8Var.a.add(ci8Var);
                } else if (charAt == 'L') {
                    ei8 ei8Var = new ei8();
                    ei8Var.a = (Float.parseFloat(split[i + 1]) - 26.0f) * 0.293f;
                    i += 2;
                    ei8Var.b = (Float.parseFloat(split[i]) - 28.0f) * 0.293f;
                    di8Var.a.add(ei8Var);
                } else if (charAt == 'M') {
                    fi8 fi8Var = new fi8();
                    fi8Var.a = (Float.parseFloat(split[i + 1]) - 26.0f) * 0.293f;
                    i += 2;
                    fi8Var.b = (Float.parseFloat(split[i]) - 28.0f) * 0.293f;
                    di8Var.a.add(fi8Var);
                }
                i++;
            }
            this.c.add(di8Var);
        } catch (Exception e) {
            mk4.g(e, true);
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
            di8 di8Var = null;
            di8 di8Var2 = null;
            for (int i = 0; i < size; i++) {
                di8 di8Var3 = (di8) arrayList.get(i);
                if (di8Var2 != null) {
                    float f4 = di8Var2.b;
                    f3 = di8Var3.b;
                }
                f3 = di8Var3.b;
                if (f3 <= f) {
                    di8Var2 = di8Var3;
                }
                if ((di8Var == null || di8Var.b > f3) && f3 >= f) {
                    di8Var = di8Var3;
                }
            }
            if (di8Var == di8Var2) {
                di8Var2 = null;
            }
            if (di8Var2 != null && di8Var == null) {
                di8Var = di8Var2;
                di8Var2 = null;
            }
            if (di8Var == null) {
                return;
            }
            ArrayList arrayList2 = di8Var.a;
            if (di8Var2 != null && di8Var2.a.size() != arrayList2.size()) {
                return;
            }
            this.a.reset();
            int size2 = arrayList2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                Object obj = di8Var2 != null ? di8Var2.a.get(i2) : null;
                Object obj2 = arrayList2.get(i2);
                if (obj != null && obj.getClass() != obj2.getClass()) {
                    return;
                }
                if (di8Var2 != null) {
                    float f5 = di8Var2.b;
                    f2 = (f - f5) / (di8Var.b - f5);
                } else {
                    f2 = 1.0f;
                }
                if (obj2 instanceof fi8) {
                    fi8 fi8Var = (fi8) obj2;
                    fi8 fi8Var2 = (fi8) obj;
                    Path path = this.a;
                    if (fi8Var2 != null) {
                        float f6 = fi8Var2.a;
                        float O = an.O(((fi8Var.a - f6) * f2) + f6);
                        float f7 = fi8Var2.b;
                        path.moveTo(O, an.O(((fi8Var.b - f7) * f2) + f7));
                    } else {
                        path.moveTo(an.O(fi8Var.a), an.O(fi8Var.b));
                    }
                } else if (obj2 instanceof ei8) {
                    ei8 ei8Var = (ei8) obj2;
                    ei8 ei8Var2 = (ei8) obj;
                    Path path2 = this.a;
                    if (ei8Var2 != null) {
                        float f8 = ei8Var2.a;
                        float O2 = an.O(((ei8Var.a - f8) * f2) + f8);
                        float f9 = ei8Var2.b;
                        path2.lineTo(O2, an.O(((ei8Var.b - f9) * f2) + f9));
                    } else {
                        path2.lineTo(an.O(ei8Var.a), an.O(ei8Var.b));
                    }
                } else if (obj2 instanceof ci8) {
                    ci8 ci8Var = (ci8) obj2;
                    ci8 ci8Var2 = (ci8) obj;
                    Path path3 = this.a;
                    if (ci8Var2 != null) {
                        float f10 = ci8Var2.c;
                        float O3 = an.O(((ci8Var.c - f10) * f2) + f10);
                        float f11 = ci8Var2.d;
                        float O4 = an.O(((ci8Var.d - f11) * f2) + f11);
                        float f12 = ci8Var2.e;
                        float O5 = an.O(((ci8Var.e - f12) * f2) + f12);
                        float f13 = ci8Var2.f;
                        float O6 = an.O(((ci8Var.f - f13) * f2) + f13);
                        float f14 = ci8Var2.a;
                        float O7 = an.O(((ci8Var.a - f14) * f2) + f14);
                        float f15 = ci8Var2.b;
                        path3.cubicTo(O3, O4, O5, O6, O7, an.O(((ci8Var.b - f15) * f2) + f15));
                    } else {
                        path3.cubicTo(an.O(ci8Var.c), an.O(ci8Var.d), an.O(ci8Var.e), an.O(ci8Var.f), an.O(ci8Var.a), an.O(ci8Var.b));
                    }
                }
            }
            this.a.close();
        }
        canvas.drawPath(this.a, paint);
    }
}
