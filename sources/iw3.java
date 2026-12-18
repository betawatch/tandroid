// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class iw3 {
    public final hw3 b;
    public final hw3 c;
    public long e;
    public final RenderNode a = bx1.k();
    public final Rect d = new Rect();

    public iw3(jw3 jw3Var) {
        boolean z = jw3Var.a;
        boolean z2 = jw3Var.c;
        if (!z) {
            if (z2) {
                hw3 hw3Var = new hw3(jw3Var, "blur", 0, false);
                this.b = hw3Var;
                byte b = jw3Var.b ? (byte) 16 : (byte) 8;
                hw3Var.e = b;
                hw3Var.f = b;
                hw3Var.d(cm.O(40.0f), kz.o());
                this.c = null;
                return;
            }
            hw3 hw3Var2 = new hw3(jw3Var, "blur", 1, false);
            this.b = hw3Var2;
            hw3Var2.e = (byte) 8;
            hw3Var2.f = (byte) 8;
            hw3Var2.c(cm.O(40.0f));
            hw3Var2.e(kz.o());
            this.c = null;
            return;
        }
        if (z2) {
            hw3 hw3Var3 = new hw3(jw3Var, "glass", 0, true);
            this.c = hw3Var3;
            hw3Var3.e = (byte) 4;
            hw3Var3.f = (byte) 4;
            hw3Var3.d(cm.O(6.0f), kz.o());
        } else {
            hw3 hw3Var4 = new hw3(jw3Var, "glass", 1, true);
            this.c = hw3Var4;
            hw3Var4.e = (byte) 4;
            hw3Var4.f = (byte) 4;
            hw3Var4.c(cm.O(6.0f));
            hw3Var4.e(kz.o());
        }
        hw3 hw3Var5 = new hw3(jw3Var, "blur", 0, false);
        this.b = hw3Var5;
        hw3Var5.e = (byte) 8;
        hw3Var5.f = (byte) 8;
        hw3Var5.c(cm.O(38.34f));
    }

    public final void a(RectF rectF) {
        float f = rectF.left;
        int round = Math.round(f - (f % 16.0f));
        Rect rect = this.d;
        rect.left = round;
        float f2 = rectF.top;
        rect.top = Math.round(f2 - (f2 % 16.0f));
        float f3 = rectF.right;
        rect.right = Math.round((16.0f - (f3 % 16.0f)) + f3);
        float f4 = rectF.bottom;
        rect.bottom = Math.round((16.0f - (f4 % 16.0f)) + f4);
    }
}
