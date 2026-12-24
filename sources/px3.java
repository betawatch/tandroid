// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class px3 {
    public final ox3 b;
    public final ox3 c;
    public long e;
    public final RenderNode a = ay1.k();
    public final Rect d = new Rect();

    public px3(qx3 qx3Var) {
        boolean z = qx3Var.a;
        boolean z2 = qx3Var.c;
        if (!z) {
            if (z2) {
                ox3 ox3Var = new ox3(qx3Var, "blur", 0, false);
                this.b = ox3Var;
                byte b = qx3Var.b ? (byte) 16 : (byte) 8;
                ox3Var.e = b;
                ox3Var.f = b;
                ox3Var.d(cn.O(40.0f), m00.o());
                this.c = null;
                return;
            }
            ox3 ox3Var2 = new ox3(qx3Var, "blur", 1, false);
            this.b = ox3Var2;
            ox3Var2.e = (byte) 8;
            ox3Var2.f = (byte) 8;
            ox3Var2.c(cn.O(40.0f));
            ox3Var2.e(m00.o());
            this.c = null;
            return;
        }
        if (z2) {
            ox3 ox3Var3 = new ox3(qx3Var, "glass", 0, true);
            this.c = ox3Var3;
            ox3Var3.e = (byte) 4;
            ox3Var3.f = (byte) 4;
            ox3Var3.d(cn.O(6.0f), m00.o());
        } else {
            ox3 ox3Var4 = new ox3(qx3Var, "glass", 1, true);
            this.c = ox3Var4;
            ox3Var4.e = (byte) 4;
            ox3Var4.f = (byte) 4;
            ox3Var4.c(cn.O(6.0f));
            ox3Var4.e(m00.o());
        }
        ox3 ox3Var5 = new ox3(qx3Var, "blur", 0, false);
        this.b = ox3Var5;
        ox3Var5.e = (byte) 8;
        ox3Var5.f = (byte) 8;
        ox3Var5.c(cn.O(38.34f));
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
