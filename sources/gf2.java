// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gf2 implements ys4, pz5 {
    public final /* synthetic */ vf2 a;

    public /* synthetic */ gf2(vf2 vf2Var) {
        this.a = vf2Var;
    }

    @Override // pz5
    public final void f(Canvas canvas, Bitmap bitmap, BitmapShader bitmapShader, int i, float f, int i2, int i3) {
        this.a.e3(canvas, bitmap, bitmapShader, i, f, i2, i3);
    }

    @Override // ys4
    public final boolean run() {
        TLRPC.Message message;
        hp5 hp5Var;
        vf2 vf2Var = this.a;
        hh7 hh7Var = vf2Var.W5;
        if (hh7Var == null || (message = hh7Var.k) == null) {
            return false;
        }
        if (hh7Var.D != 29 || ((hp5Var = vf2Var.d6) != null && hp5Var.i)) {
            return (message.noforwards && !hh7.o3(message)) || vf2Var.W5.e5() || vf2Var.W5.H2();
        }
        return true;
    }
}
