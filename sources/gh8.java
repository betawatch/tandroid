// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class gh8 {
    private Path a = new Path();
    public float b = -1.0f;
    public final ArrayList c = new ArrayList();

    public final void a(String str, float f) {
        try {
            dh8 dh8Var = new dh8();
            dh8Var.a = new ArrayList();
            dh8Var.b = f * 1.0f;
            String[] split = str.split(" ");
            int i = 0;
            while (i < split.length) {
                char charAt = split[i].charAt(0);
                if (charAt == 'C') {
                    ch8 ch8Var = new ch8();
                    ch8Var.c = (Float.parseFloat(split[i + 1]) - 26.0f) * 0.293f;
                    ch8Var.d = (Float.parseFloat(split[i + 2]) - 28.0f) * 0.293f;
                    ch8Var.e = (Float.parseFloat(split[i + 3]) - 26.0f) * 0.293f;
                    ch8Var.f = (Float.parseFloat(split[i + 4]) - 28.0f) * 0.293f;
                    ch8Var.a = (Float.parseFloat(split[i + 5]) - 26.0f) * 0.293f;
                    i += 6;
                    ch8Var.b = (Float.parseFloat(split[i]) - 28.0f) * 0.293f;
                    dh8Var.a.add(ch8Var);
                } else if (charAt == 'L') {
                    eh8 eh8Var = new eh8();
                    eh8Var.a = (Float.parseFloat(split[i + 1]) - 26.0f) * 0.293f;
                    i += 2;
                    eh8Var.b = (Float.parseFloat(split[i]) - 28.0f) * 0.293f;
                    dh8Var.a.add(eh8Var);
                } else if (charAt == 'M') {
                    fh8 fh8Var = new fh8();
                    fh8Var.a = (Float.parseFloat(split[i + 1]) - 26.0f) * 0.293f;
                    i += 2;
                    fh8Var.b = (Float.parseFloat(split[i]) - 28.0f) * 0.293f;
                    dh8Var.a.add(fh8Var);
                }
                i++;
            }
            this.c.add(dh8Var);
        } catch (Exception e) {
            lk4.g(e, true);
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
            dh8 dh8Var = null;
            dh8 dh8Var2 = null;
            for (int i = 0; i < size; i++) {
                dh8 dh8Var3 = (dh8) arrayList.get(i);
                if (dh8Var2 != null) {
                    float f4 = dh8Var2.b;
                    f3 = dh8Var3.b;
                }
                f3 = dh8Var3.b;
                if (f3 <= f) {
                    dh8Var2 = dh8Var3;
                }
                if ((dh8Var == null || dh8Var.b > f3) && f3 >= f) {
                    dh8Var = dh8Var3;
                }
            }
            if (dh8Var == dh8Var2) {
                dh8Var2 = null;
            }
            if (dh8Var2 != null && dh8Var == null) {
                dh8Var = dh8Var2;
                dh8Var2 = null;
            }
            if (dh8Var == null) {
                return;
            }
            ArrayList arrayList2 = dh8Var.a;
            if (dh8Var2 != null && dh8Var2.a.size() != arrayList2.size()) {
                return;
            }
            this.a.reset();
            int size2 = arrayList2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                Object obj = dh8Var2 != null ? dh8Var2.a.get(i2) : null;
                Object obj2 = arrayList2.get(i2);
                if (obj != null && obj.getClass() != obj2.getClass()) {
                    return;
                }
                if (dh8Var2 != null) {
                    float f5 = dh8Var2.b;
                    f2 = (f - f5) / (dh8Var.b - f5);
                } else {
                    f2 = 1.0f;
                }
                if (obj2 instanceof fh8) {
                    fh8 fh8Var = (fh8) obj2;
                    fh8 fh8Var2 = (fh8) obj;
                    Path path = this.a;
                    if (fh8Var2 != null) {
                        float f6 = fh8Var2.a;
                        float O = an.O(((fh8Var.a - f6) * f2) + f6);
                        float f7 = fh8Var2.b;
                        path.moveTo(O, an.O(((fh8Var.b - f7) * f2) + f7));
                    } else {
                        path.moveTo(an.O(fh8Var.a), an.O(fh8Var.b));
                    }
                } else if (obj2 instanceof eh8) {
                    eh8 eh8Var = (eh8) obj2;
                    eh8 eh8Var2 = (eh8) obj;
                    Path path2 = this.a;
                    if (eh8Var2 != null) {
                        float f8 = eh8Var2.a;
                        float O2 = an.O(((eh8Var.a - f8) * f2) + f8);
                        float f9 = eh8Var2.b;
                        path2.lineTo(O2, an.O(((eh8Var.b - f9) * f2) + f9));
                    } else {
                        path2.lineTo(an.O(eh8Var.a), an.O(eh8Var.b));
                    }
                } else if (obj2 instanceof ch8) {
                    ch8 ch8Var = (ch8) obj2;
                    ch8 ch8Var2 = (ch8) obj;
                    Path path3 = this.a;
                    if (ch8Var2 != null) {
                        float f10 = ch8Var2.c;
                        float O3 = an.O(((ch8Var.c - f10) * f2) + f10);
                        float f11 = ch8Var2.d;
                        float O4 = an.O(((ch8Var.d - f11) * f2) + f11);
                        float f12 = ch8Var2.e;
                        float O5 = an.O(((ch8Var.e - f12) * f2) + f12);
                        float f13 = ch8Var2.f;
                        float O6 = an.O(((ch8Var.f - f13) * f2) + f13);
                        float f14 = ch8Var2.a;
                        float O7 = an.O(((ch8Var.a - f14) * f2) + f14);
                        float f15 = ch8Var2.b;
                        path3.cubicTo(O3, O4, O5, O6, O7, an.O(((ch8Var.b - f15) * f2) + f15));
                    } else {
                        path3.cubicTo(an.O(ch8Var.c), an.O(ch8Var.d), an.O(ch8Var.e), an.O(ch8Var.f), an.O(ch8Var.a), an.O(ch8Var.b));
                    }
                }
            }
            this.a.close();
        }
        canvas.drawPath(this.a, paint);
    }
}
