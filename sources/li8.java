// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class li8 {
    private Path a = new Path();
    public float b = -1.0f;
    public final ArrayList c = new ArrayList();

    public final void a(String str, float f) {
        try {
            ii8 ii8Var = new ii8();
            ii8Var.a = new ArrayList();
            ii8Var.b = f * 1.0f;
            String[] split = str.split(" ");
            int i = 0;
            while (i < split.length) {
                char charAt = split[i].charAt(0);
                if (charAt == 'C') {
                    hi8 hi8Var = new hi8();
                    hi8Var.c = (Float.parseFloat(split[i + 1]) - 26.0f) * 0.293f;
                    hi8Var.d = (Float.parseFloat(split[i + 2]) - 28.0f) * 0.293f;
                    hi8Var.e = (Float.parseFloat(split[i + 3]) - 26.0f) * 0.293f;
                    hi8Var.f = (Float.parseFloat(split[i + 4]) - 28.0f) * 0.293f;
                    hi8Var.a = (Float.parseFloat(split[i + 5]) - 26.0f) * 0.293f;
                    i += 6;
                    hi8Var.b = (Float.parseFloat(split[i]) - 28.0f) * 0.293f;
                    ii8Var.a.add(hi8Var);
                } else if (charAt == 'L') {
                    ji8 ji8Var = new ji8();
                    ji8Var.a = (Float.parseFloat(split[i + 1]) - 26.0f) * 0.293f;
                    i += 2;
                    ji8Var.b = (Float.parseFloat(split[i]) - 28.0f) * 0.293f;
                    ii8Var.a.add(ji8Var);
                } else if (charAt == 'M') {
                    ki8 ki8Var = new ki8();
                    ki8Var.a = (Float.parseFloat(split[i + 1]) - 26.0f) * 0.293f;
                    i += 2;
                    ki8Var.b = (Float.parseFloat(split[i]) - 28.0f) * 0.293f;
                    ii8Var.a.add(ki8Var);
                }
                i++;
            }
            this.c.add(ii8Var);
        } catch (Exception e) {
            tk4.g(e, true);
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
            ii8 ii8Var = null;
            ii8 ii8Var2 = null;
            for (int i = 0; i < size; i++) {
                ii8 ii8Var3 = (ii8) arrayList.get(i);
                if (ii8Var2 != null) {
                    float f4 = ii8Var2.b;
                    f3 = ii8Var3.b;
                }
                f3 = ii8Var3.b;
                if (f3 <= f) {
                    ii8Var2 = ii8Var3;
                }
                if ((ii8Var == null || ii8Var.b > f3) && f3 >= f) {
                    ii8Var = ii8Var3;
                }
            }
            if (ii8Var == ii8Var2) {
                ii8Var2 = null;
            }
            if (ii8Var2 != null && ii8Var == null) {
                ii8Var = ii8Var2;
                ii8Var2 = null;
            }
            if (ii8Var == null) {
                return;
            }
            ArrayList arrayList2 = ii8Var.a;
            if (ii8Var2 != null && ii8Var2.a.size() != arrayList2.size()) {
                return;
            }
            this.a.reset();
            int size2 = arrayList2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                Object obj = ii8Var2 != null ? ii8Var2.a.get(i2) : null;
                Object obj2 = arrayList2.get(i2);
                if (obj != null && obj.getClass() != obj2.getClass()) {
                    return;
                }
                if (ii8Var2 != null) {
                    float f5 = ii8Var2.b;
                    f2 = (f - f5) / (ii8Var.b - f5);
                } else {
                    f2 = 1.0f;
                }
                if (obj2 instanceof ki8) {
                    ki8 ki8Var = (ki8) obj2;
                    ki8 ki8Var2 = (ki8) obj;
                    Path path = this.a;
                    if (ki8Var2 != null) {
                        float f6 = ki8Var2.a;
                        float O = cn.O(((ki8Var.a - f6) * f2) + f6);
                        float f7 = ki8Var2.b;
                        path.moveTo(O, cn.O(((ki8Var.b - f7) * f2) + f7));
                    } else {
                        path.moveTo(cn.O(ki8Var.a), cn.O(ki8Var.b));
                    }
                } else if (obj2 instanceof ji8) {
                    ji8 ji8Var = (ji8) obj2;
                    ji8 ji8Var2 = (ji8) obj;
                    Path path2 = this.a;
                    if (ji8Var2 != null) {
                        float f8 = ji8Var2.a;
                        float O2 = cn.O(((ji8Var.a - f8) * f2) + f8);
                        float f9 = ji8Var2.b;
                        path2.lineTo(O2, cn.O(((ji8Var.b - f9) * f2) + f9));
                    } else {
                        path2.lineTo(cn.O(ji8Var.a), cn.O(ji8Var.b));
                    }
                } else if (obj2 instanceof hi8) {
                    hi8 hi8Var = (hi8) obj2;
                    hi8 hi8Var2 = (hi8) obj;
                    Path path3 = this.a;
                    if (hi8Var2 != null) {
                        float f10 = hi8Var2.c;
                        float O3 = cn.O(((hi8Var.c - f10) * f2) + f10);
                        float f11 = hi8Var2.d;
                        float O4 = cn.O(((hi8Var.d - f11) * f2) + f11);
                        float f12 = hi8Var2.e;
                        float O5 = cn.O(((hi8Var.e - f12) * f2) + f12);
                        float f13 = hi8Var2.f;
                        float O6 = cn.O(((hi8Var.f - f13) * f2) + f13);
                        float f14 = hi8Var2.a;
                        float O7 = cn.O(((hi8Var.a - f14) * f2) + f14);
                        float f15 = hi8Var2.b;
                        path3.cubicTo(O3, O4, O5, O6, O7, cn.O(((hi8Var.b - f15) * f2) + f15));
                    } else {
                        path3.cubicTo(cn.O(hi8Var.c), cn.O(hi8Var.d), cn.O(hi8Var.e), cn.O(hi8Var.f), cn.O(hi8Var.a), cn.O(hi8Var.b));
                    }
                }
            }
            this.a.close();
        }
        canvas.drawPath(this.a, paint);
    }
}
