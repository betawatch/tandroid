// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class rt3 {
    public final qt3 b;
    public final qt3 c;
    public long e;
    public final RenderNode a = iw1.k();
    public final Rect d = new Rect();

    public rt3(st3 st3Var) {
        boolean z = st3Var.a;
        boolean z2 = st3Var.c;
        if (!z) {
            if (z2) {
                qt3 qt3Var = new qt3(st3Var, "blur", 0, false);
                this.b = qt3Var;
                byte b = st3Var.b ? (byte) 16 : (byte) 8;
                qt3Var.e = b;
                qt3Var.f = b;
                qt3Var.d(bm.O(40.0f), fz.o());
                this.c = null;
                return;
            }
            qt3 qt3Var2 = new qt3(st3Var, "blur", 1, false);
            this.b = qt3Var2;
            qt3Var2.e = (byte) 8;
            qt3Var2.f = (byte) 8;
            qt3Var2.c(bm.O(40.0f));
            qt3Var2.e(fz.o());
            this.c = null;
            return;
        }
        if (z2) {
            qt3 qt3Var3 = new qt3(st3Var, "glass", 0, true);
            this.c = qt3Var3;
            qt3Var3.e = (byte) 4;
            qt3Var3.f = (byte) 4;
            qt3Var3.d(bm.O(6.0f), fz.o());
        } else {
            qt3 qt3Var4 = new qt3(st3Var, "glass", 1, true);
            this.c = qt3Var4;
            qt3Var4.e = (byte) 4;
            qt3Var4.f = (byte) 4;
            qt3Var4.c(bm.O(6.0f));
            qt3Var4.e(fz.o());
        }
        qt3 qt3Var5 = new qt3(st3Var, "blur", 0, false);
        this.b = qt3Var5;
        qt3Var5.e = (byte) 8;
        qt3Var5.f = (byte) 8;
        qt3Var5.c(bm.O(38.34f));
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
