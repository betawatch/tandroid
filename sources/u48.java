// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class u48 {
    private Path a = new Path();
    public float b = -1.0f;
    public final ArrayList c = new ArrayList();

    public final void a(String str, float f) {
        try {
            r48 r48Var = new r48();
            r48Var.a = new ArrayList();
            r48Var.b = f * 1.0f;
            String[] split = str.split(" ");
            int i = 0;
            while (i < split.length) {
                char charAt = split[i].charAt(0);
                if (charAt == 'C') {
                    q48 q48Var = new q48();
                    q48Var.c = (Float.parseFloat(split[i + 1]) - 26.0f) * 0.293f;
                    q48Var.d = (Float.parseFloat(split[i + 2]) - 28.0f) * 0.293f;
                    q48Var.e = (Float.parseFloat(split[i + 3]) - 26.0f) * 0.293f;
                    q48Var.f = (Float.parseFloat(split[i + 4]) - 28.0f) * 0.293f;
                    q48Var.a = (Float.parseFloat(split[i + 5]) - 26.0f) * 0.293f;
                    i += 6;
                    q48Var.b = (Float.parseFloat(split[i]) - 28.0f) * 0.293f;
                    r48Var.a.add(q48Var);
                } else if (charAt == 'L') {
                    s48 s48Var = new s48();
                    s48Var.a = (Float.parseFloat(split[i + 1]) - 26.0f) * 0.293f;
                    i += 2;
                    s48Var.b = (Float.parseFloat(split[i]) - 28.0f) * 0.293f;
                    r48Var.a.add(s48Var);
                } else if (charAt == 'M') {
                    t48 t48Var = new t48();
                    t48Var.a = (Float.parseFloat(split[i + 1]) - 26.0f) * 0.293f;
                    i += 2;
                    t48Var.b = (Float.parseFloat(split[i]) - 28.0f) * 0.293f;
                    r48Var.a.add(t48Var);
                }
                i++;
            }
            this.c.add(r48Var);
        } catch (Exception e) {
            ed4.g(e, true);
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
            r48 r48Var = null;
            r48 r48Var2 = null;
            for (int i = 0; i < size; i++) {
                r48 r48Var3 = (r48) arrayList.get(i);
                if (r48Var2 != null) {
                    float f4 = r48Var2.b;
                    f3 = r48Var3.b;
                }
                f3 = r48Var3.b;
                if (f3 <= f) {
                    r48Var2 = r48Var3;
                }
                if ((r48Var == null || r48Var.b > f3) && f3 >= f) {
                    r48Var = r48Var3;
                }
            }
            if (r48Var == r48Var2) {
                r48Var2 = null;
            }
            if (r48Var2 != null && r48Var == null) {
                r48Var = r48Var2;
                r48Var2 = null;
            }
            if (r48Var == null) {
                return;
            }
            ArrayList arrayList2 = r48Var.a;
            if (r48Var2 != null && r48Var2.a.size() != arrayList2.size()) {
                return;
            }
            this.a.reset();
            int size2 = arrayList2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                Object obj = r48Var2 != null ? r48Var2.a.get(i2) : null;
                Object obj2 = arrayList2.get(i2);
                if (obj != null && obj.getClass() != obj2.getClass()) {
                    return;
                }
                if (r48Var2 != null) {
                    float f5 = r48Var2.b;
                    f2 = (f - f5) / (r48Var.b - f5);
                } else {
                    f2 = 1.0f;
                }
                if (obj2 instanceof t48) {
                    t48 t48Var = (t48) obj2;
                    t48 t48Var2 = (t48) obj;
                    Path path = this.a;
                    if (t48Var2 != null) {
                        float f6 = t48Var2.a;
                        float O = hl.O(((t48Var.a - f6) * f2) + f6);
                        float f7 = t48Var2.b;
                        path.moveTo(O, hl.O(((t48Var.b - f7) * f2) + f7));
                    } else {
                        path.moveTo(hl.O(t48Var.a), hl.O(t48Var.b));
                    }
                } else if (obj2 instanceof s48) {
                    s48 s48Var = (s48) obj2;
                    s48 s48Var2 = (s48) obj;
                    Path path2 = this.a;
                    if (s48Var2 != null) {
                        float f8 = s48Var2.a;
                        float O2 = hl.O(((s48Var.a - f8) * f2) + f8);
                        float f9 = s48Var2.b;
                        path2.lineTo(O2, hl.O(((s48Var.b - f9) * f2) + f9));
                    } else {
                        path2.lineTo(hl.O(s48Var.a), hl.O(s48Var.b));
                    }
                } else if (obj2 instanceof q48) {
                    q48 q48Var = (q48) obj2;
                    q48 q48Var2 = (q48) obj;
                    Path path3 = this.a;
                    if (q48Var2 != null) {
                        float f10 = q48Var2.c;
                        float O3 = hl.O(((q48Var.c - f10) * f2) + f10);
                        float f11 = q48Var2.d;
                        float O4 = hl.O(((q48Var.d - f11) * f2) + f11);
                        float f12 = q48Var2.e;
                        float O5 = hl.O(((q48Var.e - f12) * f2) + f12);
                        float f13 = q48Var2.f;
                        float O6 = hl.O(((q48Var.f - f13) * f2) + f13);
                        float f14 = q48Var2.a;
                        float O7 = hl.O(((q48Var.a - f14) * f2) + f14);
                        float f15 = q48Var2.b;
                        path3.cubicTo(O3, O4, O5, O6, O7, hl.O(((q48Var.b - f15) * f2) + f15));
                    } else {
                        path3.cubicTo(hl.O(q48Var.c), hl.O(q48Var.d), hl.O(q48Var.e), hl.O(q48Var.f), hl.O(q48Var.a), hl.O(q48Var.b));
                    }
                }
            }
            this.a.close();
        }
        canvas.drawPath(this.a, paint);
    }
}
