// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ac8 {
    private Path a = new Path();
    public float b = -1.0f;
    public final ArrayList c = new ArrayList();

    public final void a(String str, float f) {
        try {
            xb8 xb8Var = new xb8();
            xb8Var.a = new ArrayList();
            xb8Var.b = f * 1.0f;
            String[] split = str.split(" ");
            int i = 0;
            while (i < split.length) {
                char charAt = split[i].charAt(0);
                if (charAt == 'C') {
                    wb8 wb8Var = new wb8();
                    wb8Var.c = (Float.parseFloat(split[i + 1]) - 26.0f) * 0.293f;
                    wb8Var.d = (Float.parseFloat(split[i + 2]) - 28.0f) * 0.293f;
                    wb8Var.e = (Float.parseFloat(split[i + 3]) - 26.0f) * 0.293f;
                    wb8Var.f = (Float.parseFloat(split[i + 4]) - 28.0f) * 0.293f;
                    wb8Var.a = (Float.parseFloat(split[i + 5]) - 26.0f) * 0.293f;
                    i += 6;
                    wb8Var.b = (Float.parseFloat(split[i]) - 28.0f) * 0.293f;
                    xb8Var.a.add(wb8Var);
                } else if (charAt == 'L') {
                    yb8 yb8Var = new yb8();
                    yb8Var.a = (Float.parseFloat(split[i + 1]) - 26.0f) * 0.293f;
                    i += 2;
                    yb8Var.b = (Float.parseFloat(split[i]) - 28.0f) * 0.293f;
                    xb8Var.a.add(yb8Var);
                } else if (charAt == 'M') {
                    zb8 zb8Var = new zb8();
                    zb8Var.a = (Float.parseFloat(split[i + 1]) - 26.0f) * 0.293f;
                    i += 2;
                    zb8Var.b = (Float.parseFloat(split[i]) - 28.0f) * 0.293f;
                    xb8Var.a.add(zb8Var);
                }
                i++;
            }
            this.c.add(xb8Var);
        } catch (Exception e) {
            ug4.g(e, true);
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
            xb8 xb8Var = null;
            xb8 xb8Var2 = null;
            for (int i = 0; i < size; i++) {
                xb8 xb8Var3 = (xb8) arrayList.get(i);
                if (xb8Var2 != null) {
                    float f4 = xb8Var2.b;
                    f3 = xb8Var3.b;
                }
                f3 = xb8Var3.b;
                if (f3 <= f) {
                    xb8Var2 = xb8Var3;
                }
                if ((xb8Var == null || xb8Var.b > f3) && f3 >= f) {
                    xb8Var = xb8Var3;
                }
            }
            if (xb8Var == xb8Var2) {
                xb8Var2 = null;
            }
            if (xb8Var2 != null && xb8Var == null) {
                xb8Var = xb8Var2;
                xb8Var2 = null;
            }
            if (xb8Var == null) {
                return;
            }
            ArrayList arrayList2 = xb8Var.a;
            if (xb8Var2 != null && xb8Var2.a.size() != arrayList2.size()) {
                return;
            }
            this.a.reset();
            int size2 = arrayList2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                Object obj = xb8Var2 != null ? xb8Var2.a.get(i2) : null;
                Object obj2 = arrayList2.get(i2);
                if (obj != null && obj.getClass() != obj2.getClass()) {
                    return;
                }
                if (xb8Var2 != null) {
                    float f5 = xb8Var2.b;
                    f2 = (f - f5) / (xb8Var.b - f5);
                } else {
                    f2 = 1.0f;
                }
                if (obj2 instanceof zb8) {
                    zb8 zb8Var = (zb8) obj2;
                    zb8 zb8Var2 = (zb8) obj;
                    Path path = this.a;
                    if (zb8Var2 != null) {
                        float f6 = zb8Var2.a;
                        float O = nm.O(((zb8Var.a - f6) * f2) + f6);
                        float f7 = zb8Var2.b;
                        path.moveTo(O, nm.O(((zb8Var.b - f7) * f2) + f7));
                    } else {
                        path.moveTo(nm.O(zb8Var.a), nm.O(zb8Var.b));
                    }
                } else if (obj2 instanceof yb8) {
                    yb8 yb8Var = (yb8) obj2;
                    yb8 yb8Var2 = (yb8) obj;
                    Path path2 = this.a;
                    if (yb8Var2 != null) {
                        float f8 = yb8Var2.a;
                        float O2 = nm.O(((yb8Var.a - f8) * f2) + f8);
                        float f9 = yb8Var2.b;
                        path2.lineTo(O2, nm.O(((yb8Var.b - f9) * f2) + f9));
                    } else {
                        path2.lineTo(nm.O(yb8Var.a), nm.O(yb8Var.b));
                    }
                } else if (obj2 instanceof wb8) {
                    wb8 wb8Var = (wb8) obj2;
                    wb8 wb8Var2 = (wb8) obj;
                    Path path3 = this.a;
                    if (wb8Var2 != null) {
                        float f10 = wb8Var2.c;
                        float O3 = nm.O(((wb8Var.c - f10) * f2) + f10);
                        float f11 = wb8Var2.d;
                        float O4 = nm.O(((wb8Var.d - f11) * f2) + f11);
                        float f12 = wb8Var2.e;
                        float O5 = nm.O(((wb8Var.e - f12) * f2) + f12);
                        float f13 = wb8Var2.f;
                        float O6 = nm.O(((wb8Var.f - f13) * f2) + f13);
                        float f14 = wb8Var2.a;
                        float O7 = nm.O(((wb8Var.a - f14) * f2) + f14);
                        float f15 = wb8Var2.b;
                        path3.cubicTo(O3, O4, O5, O6, O7, nm.O(((wb8Var.b - f15) * f2) + f15));
                    } else {
                        path3.cubicTo(nm.O(wb8Var.c), nm.O(wb8Var.d), nm.O(wb8Var.e), nm.O(wb8Var.f), nm.O(wb8Var.a), nm.O(wb8Var.b));
                    }
                }
            }
            this.a.close();
        }
        canvas.drawPath(this.a, paint);
    }
}
