// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class dt3 {
    public final ct3 b;
    public final ct3 c;
    public long e;
    public final RenderNode a = hm1.k();
    public final Rect d = new Rect();

    public dt3(et3 et3Var) {
        boolean z = et3Var.a;
        boolean z2 = et3Var.c;
        if (!z) {
            if (z2) {
                ct3 ct3Var = new ct3(et3Var, "blur", 0, false);
                this.b = ct3Var;
                byte b = et3Var.b ? (byte) 16 : (byte) 8;
                ct3Var.e = b;
                ct3Var.f = b;
                ct3Var.d(bm.O(40.0f), gz.o());
                this.c = null;
                return;
            }
            ct3 ct3Var2 = new ct3(et3Var, "blur", 1, false);
            this.b = ct3Var2;
            ct3Var2.e = (byte) 8;
            ct3Var2.f = (byte) 8;
            ct3Var2.c(bm.O(40.0f));
            ct3Var2.e(gz.o());
            this.c = null;
            return;
        }
        if (z2) {
            ct3 ct3Var3 = new ct3(et3Var, "glass", 0, true);
            this.c = ct3Var3;
            ct3Var3.e = (byte) 4;
            ct3Var3.f = (byte) 4;
            ct3Var3.d(bm.O(6.0f), gz.o());
        } else {
            ct3 ct3Var4 = new ct3(et3Var, "glass", 1, true);
            this.c = ct3Var4;
            ct3Var4.e = (byte) 4;
            ct3Var4.f = (byte) 4;
            ct3Var4.c(bm.O(6.0f));
            ct3Var4.e(gz.o());
        }
        ct3 ct3Var5 = new ct3(et3Var, "blur", 0, false);
        this.b = ct3Var5;
        ct3Var5.e = (byte) 8;
        ct3Var5.f = (byte) 8;
        ct3Var5.c(bm.O(38.34f));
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
