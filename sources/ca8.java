// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ca8 {
    private Path a = new Path();
    public float b = -1.0f;
    public final ArrayList c = new ArrayList();

    public final void a(String str, float f) {
        try {
            z98 z98Var = new z98();
            z98Var.a = new ArrayList();
            z98Var.b = f * 1.0f;
            String[] split = str.split(" ");
            int i = 0;
            while (i < split.length) {
                char charAt = split[i].charAt(0);
                if (charAt == 'C') {
                    y98 y98Var = new y98();
                    y98Var.c = (Float.parseFloat(split[i + 1]) - 26.0f) * 0.293f;
                    y98Var.d = (Float.parseFloat(split[i + 2]) - 28.0f) * 0.293f;
                    y98Var.e = (Float.parseFloat(split[i + 3]) - 26.0f) * 0.293f;
                    y98Var.f = (Float.parseFloat(split[i + 4]) - 28.0f) * 0.293f;
                    y98Var.a = (Float.parseFloat(split[i + 5]) - 26.0f) * 0.293f;
                    i += 6;
                    y98Var.b = (Float.parseFloat(split[i]) - 28.0f) * 0.293f;
                    z98Var.a.add(y98Var);
                } else if (charAt == 'L') {
                    aa8 aa8Var = new aa8();
                    aa8Var.a = (Float.parseFloat(split[i + 1]) - 26.0f) * 0.293f;
                    i += 2;
                    aa8Var.b = (Float.parseFloat(split[i]) - 28.0f) * 0.293f;
                    z98Var.a.add(aa8Var);
                } else if (charAt == 'M') {
                    ba8 ba8Var = new ba8();
                    ba8Var.a = (Float.parseFloat(split[i + 1]) - 26.0f) * 0.293f;
                    i += 2;
                    ba8Var.b = (Float.parseFloat(split[i]) - 28.0f) * 0.293f;
                    z98Var.a.add(ba8Var);
                }
                i++;
            }
            this.c.add(z98Var);
        } catch (Exception e) {
            zf4.g(e, true);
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
            z98 z98Var = null;
            z98 z98Var2 = null;
            for (int i = 0; i < size; i++) {
                z98 z98Var3 = (z98) arrayList.get(i);
                if (z98Var2 != null) {
                    float f4 = z98Var2.b;
                    f3 = z98Var3.b;
                }
                f3 = z98Var3.b;
                if (f3 <= f) {
                    z98Var2 = z98Var3;
                }
                if ((z98Var == null || z98Var.b > f3) && f3 >= f) {
                    z98Var = z98Var3;
                }
            }
            if (z98Var == z98Var2) {
                z98Var2 = null;
            }
            if (z98Var2 != null && z98Var == null) {
                z98Var = z98Var2;
                z98Var2 = null;
            }
            if (z98Var == null) {
                return;
            }
            ArrayList arrayList2 = z98Var.a;
            if (z98Var2 != null && z98Var2.a.size() != arrayList2.size()) {
                return;
            }
            this.a.reset();
            int size2 = arrayList2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                Object obj = z98Var2 != null ? z98Var2.a.get(i2) : null;
                Object obj2 = arrayList2.get(i2);
                if (obj != null && obj.getClass() != obj2.getClass()) {
                    return;
                }
                if (z98Var2 != null) {
                    float f5 = z98Var2.b;
                    f2 = (f - f5) / (z98Var.b - f5);
                } else {
                    f2 = 1.0f;
                }
                if (obj2 instanceof ba8) {
                    ba8 ba8Var = (ba8) obj2;
                    ba8 ba8Var2 = (ba8) obj;
                    Path path = this.a;
                    if (ba8Var2 != null) {
                        float f6 = ba8Var2.a;
                        float O = bm.O(((ba8Var.a - f6) * f2) + f6);
                        float f7 = ba8Var2.b;
                        path.moveTo(O, bm.O(((ba8Var.b - f7) * f2) + f7));
                    } else {
                        path.moveTo(bm.O(ba8Var.a), bm.O(ba8Var.b));
                    }
                } else if (obj2 instanceof aa8) {
                    aa8 aa8Var = (aa8) obj2;
                    aa8 aa8Var2 = (aa8) obj;
                    Path path2 = this.a;
                    if (aa8Var2 != null) {
                        float f8 = aa8Var2.a;
                        float O2 = bm.O(((aa8Var.a - f8) * f2) + f8);
                        float f9 = aa8Var2.b;
                        path2.lineTo(O2, bm.O(((aa8Var.b - f9) * f2) + f9));
                    } else {
                        path2.lineTo(bm.O(aa8Var.a), bm.O(aa8Var.b));
                    }
                } else if (obj2 instanceof y98) {
                    y98 y98Var = (y98) obj2;
                    y98 y98Var2 = (y98) obj;
                    Path path3 = this.a;
                    if (y98Var2 != null) {
                        float f10 = y98Var2.c;
                        float O3 = bm.O(((y98Var.c - f10) * f2) + f10);
                        float f11 = y98Var2.d;
                        float O4 = bm.O(((y98Var.d - f11) * f2) + f11);
                        float f12 = y98Var2.e;
                        float O5 = bm.O(((y98Var.e - f12) * f2) + f12);
                        float f13 = y98Var2.f;
                        float O6 = bm.O(((y98Var.f - f13) * f2) + f13);
                        float f14 = y98Var2.a;
                        float O7 = bm.O(((y98Var.a - f14) * f2) + f14);
                        float f15 = y98Var2.b;
                        path3.cubicTo(O3, O4, O5, O6, O7, bm.O(((y98Var.b - f15) * f2) + f15));
                    } else {
                        path3.cubicTo(bm.O(y98Var.c), bm.O(y98Var.d), bm.O(y98Var.e), bm.O(y98Var.f), bm.O(y98Var.a), bm.O(y98Var.b));
                    }
                }
            }
            this.a.close();
        }
        canvas.drawPath(this.a, paint);
    }
}
