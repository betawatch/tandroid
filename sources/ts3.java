// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ts3 {
    public final ss3 b;
    public final ss3 c;
    public long e;
    public final RenderNode a = wl1.k();
    public final Rect d = new Rect();

    public ts3(us3 us3Var) {
        boolean z = us3Var.a;
        boolean z2 = us3Var.c;
        if (!z) {
            if (z2) {
                ss3 ss3Var = new ss3(us3Var, "blur", 0, false);
                this.b = ss3Var;
                byte b = us3Var.b ? (byte) 16 : (byte) 8;
                ss3Var.e = b;
                ss3Var.f = b;
                ss3Var.d(ol.O(40.0f), uy.o());
                this.c = null;
                return;
            }
            ss3 ss3Var2 = new ss3(us3Var, "blur", 1, false);
            this.b = ss3Var2;
            ss3Var2.e = (byte) 8;
            ss3Var2.f = (byte) 8;
            ss3Var2.c(ol.O(40.0f));
            ss3Var2.e(uy.o());
            this.c = null;
            return;
        }
        if (z2) {
            ss3 ss3Var3 = new ss3(us3Var, "glass", 0, true);
            this.c = ss3Var3;
            ss3Var3.e = (byte) 4;
            ss3Var3.f = (byte) 4;
            ss3Var3.d(ol.O(6.0f), uy.o());
        } else {
            ss3 ss3Var4 = new ss3(us3Var, "glass", 1, true);
            this.c = ss3Var4;
            ss3Var4.e = (byte) 4;
            ss3Var4.f = (byte) 4;
            ss3Var4.c(ol.O(6.0f));
            ss3Var4.e(uy.o());
        }
        ss3 ss3Var5 = new ss3(us3Var, "blur", 0, false);
        this.b = ss3Var5;
        ss3Var5.e = (byte) 8;
        ss3Var5.f = (byte) 8;
        ss3Var5.c(ol.O(38.34f));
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
