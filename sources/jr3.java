// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class jr3 {
    public final ir3 b;
    public final ir3 c;
    public long e;
    public final RenderNode a = mu1.k();
    public final Rect d = new Rect();

    public jr3(kr3 kr3Var) {
        boolean z = kr3Var.a;
        boolean z2 = kr3Var.c;
        if (!z) {
            if (z2) {
                ir3 ir3Var = new ir3(kr3Var, "blur", 0, false);
                this.b = ir3Var;
                byte b = kr3Var.b ? (byte) 16 : (byte) 8;
                ir3Var.e = b;
                ir3Var.f = b;
                ir3Var.d(pm.O(40.0f), qz.o());
                this.c = null;
                return;
            }
            ir3 ir3Var2 = new ir3(kr3Var, "blur", 1, false);
            this.b = ir3Var2;
            ir3Var2.e = (byte) 8;
            ir3Var2.f = (byte) 8;
            ir3Var2.c(pm.O(40.0f));
            ir3Var2.e(qz.o());
            this.c = null;
            return;
        }
        if (z2) {
            ir3 ir3Var3 = new ir3(kr3Var, "glass", 0, true);
            this.c = ir3Var3;
            ir3Var3.e = (byte) 4;
            ir3Var3.f = (byte) 4;
            ir3Var3.d(pm.O(6.0f), qz.o());
        } else {
            ir3 ir3Var4 = new ir3(kr3Var, "glass", 1, true);
            this.c = ir3Var4;
            ir3Var4.e = (byte) 4;
            ir3Var4.f = (byte) 4;
            ir3Var4.c(pm.O(6.0f));
            ir3Var4.e(qz.o());
        }
        ir3 ir3Var5 = new ir3(kr3Var, "blur", 0, false);
        this.b = ir3Var5;
        ir3Var5.e = (byte) 8;
        ir3Var5.f = (byte) 8;
        ir3Var5.c(pm.O(38.34f));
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
