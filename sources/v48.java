// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class v48 {
    private Path a = new Path();
    public float b = -1.0f;
    public final ArrayList c = new ArrayList();

    public final void a(String str, float f) {
        try {
            s48 s48Var = new s48();
            s48Var.a = new ArrayList();
            s48Var.b = f * 1.0f;
            String[] split = str.split(" ");
            int i = 0;
            while (i < split.length) {
                char charAt = split[i].charAt(0);
                if (charAt == 'C') {
                    r48 r48Var = new r48();
                    r48Var.c = (Float.parseFloat(split[i + 1]) - 26.0f) * 0.293f;
                    r48Var.d = (Float.parseFloat(split[i + 2]) - 28.0f) * 0.293f;
                    r48Var.e = (Float.parseFloat(split[i + 3]) - 26.0f) * 0.293f;
                    r48Var.f = (Float.parseFloat(split[i + 4]) - 28.0f) * 0.293f;
                    r48Var.a = (Float.parseFloat(split[i + 5]) - 26.0f) * 0.293f;
                    i += 6;
                    r48Var.b = (Float.parseFloat(split[i]) - 28.0f) * 0.293f;
                    s48Var.a.add(r48Var);
                } else if (charAt == 'L') {
                    t48 t48Var = new t48();
                    t48Var.a = (Float.parseFloat(split[i + 1]) - 26.0f) * 0.293f;
                    i += 2;
                    t48Var.b = (Float.parseFloat(split[i]) - 28.0f) * 0.293f;
                    s48Var.a.add(t48Var);
                } else if (charAt == 'M') {
                    u48 u48Var = new u48();
                    u48Var.a = (Float.parseFloat(split[i + 1]) - 26.0f) * 0.293f;
                    i += 2;
                    u48Var.b = (Float.parseFloat(split[i]) - 28.0f) * 0.293f;
                    s48Var.a.add(u48Var);
                }
                i++;
            }
            this.c.add(s48Var);
        } catch (Exception e) {
            xc4.g(e, true);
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
            s48 s48Var = null;
            s48 s48Var2 = null;
            for (int i = 0; i < size; i++) {
                s48 s48Var3 = (s48) arrayList.get(i);
                if (s48Var2 != null) {
                    float f4 = s48Var2.b;
                    f3 = s48Var3.b;
                }
                f3 = s48Var3.b;
                if (f3 <= f) {
                    s48Var2 = s48Var3;
                }
                if ((s48Var == null || s48Var.b > f3) && f3 >= f) {
                    s48Var = s48Var3;
                }
            }
            if (s48Var == s48Var2) {
                s48Var2 = null;
            }
            if (s48Var2 != null && s48Var == null) {
                s48Var = s48Var2;
                s48Var2 = null;
            }
            if (s48Var == null) {
                return;
            }
            ArrayList arrayList2 = s48Var.a;
            if (s48Var2 != null && s48Var2.a.size() != arrayList2.size()) {
                return;
            }
            this.a.reset();
            int size2 = arrayList2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                Object obj = s48Var2 != null ? s48Var2.a.get(i2) : null;
                Object obj2 = arrayList2.get(i2);
                if (obj != null && obj.getClass() != obj2.getClass()) {
                    return;
                }
                if (s48Var2 != null) {
                    float f5 = s48Var2.b;
                    f2 = (f - f5) / (s48Var.b - f5);
                } else {
                    f2 = 1.0f;
                }
                if (obj2 instanceof u48) {
                    u48 u48Var = (u48) obj2;
                    u48 u48Var2 = (u48) obj;
                    Path path = this.a;
                    if (u48Var2 != null) {
                        float f6 = u48Var2.a;
                        float O = pm.O(((u48Var.a - f6) * f2) + f6);
                        float f7 = u48Var2.b;
                        path.moveTo(O, pm.O(((u48Var.b - f7) * f2) + f7));
                    } else {
                        path.moveTo(pm.O(u48Var.a), pm.O(u48Var.b));
                    }
                } else if (obj2 instanceof t48) {
                    t48 t48Var = (t48) obj2;
                    t48 t48Var2 = (t48) obj;
                    Path path2 = this.a;
                    if (t48Var2 != null) {
                        float f8 = t48Var2.a;
                        float O2 = pm.O(((t48Var.a - f8) * f2) + f8);
                        float f9 = t48Var2.b;
                        path2.lineTo(O2, pm.O(((t48Var.b - f9) * f2) + f9));
                    } else {
                        path2.lineTo(pm.O(t48Var.a), pm.O(t48Var.b));
                    }
                } else if (obj2 instanceof r48) {
                    r48 r48Var = (r48) obj2;
                    r48 r48Var2 = (r48) obj;
                    Path path3 = this.a;
                    if (r48Var2 != null) {
                        float f10 = r48Var2.c;
                        float O3 = pm.O(((r48Var.c - f10) * f2) + f10);
                        float f11 = r48Var2.d;
                        float O4 = pm.O(((r48Var.d - f11) * f2) + f11);
                        float f12 = r48Var2.e;
                        float O5 = pm.O(((r48Var.e - f12) * f2) + f12);
                        float f13 = r48Var2.f;
                        float O6 = pm.O(((r48Var.f - f13) * f2) + f13);
                        float f14 = r48Var2.a;
                        float O7 = pm.O(((r48Var.a - f14) * f2) + f14);
                        float f15 = r48Var2.b;
                        path3.cubicTo(O3, O4, O5, O6, O7, pm.O(((r48Var.b - f15) * f2) + f15));
                    } else {
                        path3.cubicTo(pm.O(r48Var.c), pm.O(r48Var.d), pm.O(r48Var.e), pm.O(r48Var.f), pm.O(r48Var.a), pm.O(r48Var.b));
                    }
                }
            }
            this.a.close();
        }
        canvas.drawPath(this.a, paint);
    }
}
