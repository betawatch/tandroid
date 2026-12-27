// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ix3 {
    public final hx3 b;
    public final hx3 c;
    public long e;
    public final RenderNode a = sx1.k();
    public final Rect d = new Rect();

    public ix3(jx3 jx3Var) {
        boolean z = jx3Var.a;
        boolean z2 = jx3Var.c;
        if (!z) {
            if (z2) {
                hx3 hx3Var = new hx3(jx3Var, "blur", 0, false);
                this.b = hx3Var;
                byte b = jx3Var.b ? (byte) 16 : (byte) 8;
                hx3Var.e = b;
                hx3Var.f = b;
                hx3Var.d(an.O(40.0f), k00.o());
                this.c = null;
                return;
            }
            hx3 hx3Var2 = new hx3(jx3Var, "blur", 1, false);
            this.b = hx3Var2;
            hx3Var2.e = (byte) 8;
            hx3Var2.f = (byte) 8;
            hx3Var2.c(an.O(40.0f));
            hx3Var2.e(k00.o());
            this.c = null;
            return;
        }
        if (z2) {
            hx3 hx3Var3 = new hx3(jx3Var, "glass", 0, true);
            this.c = hx3Var3;
            hx3Var3.e = (byte) 4;
            hx3Var3.f = (byte) 4;
            hx3Var3.d(an.O(6.0f), k00.o());
        } else {
            hx3 hx3Var4 = new hx3(jx3Var, "glass", 1, true);
            this.c = hx3Var4;
            hx3Var4.e = (byte) 4;
            hx3Var4.f = (byte) 4;
            hx3Var4.c(an.O(6.0f));
            hx3Var4.e(k00.o());
        }
        hx3 hx3Var5 = new hx3(jx3Var, "blur", 0, false);
        this.b = hx3Var5;
        hx3Var5.e = (byte) 8;
        hx3Var5.f = (byte) 8;
        hx3Var5.c(an.O(38.34f));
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
