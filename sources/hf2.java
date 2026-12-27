// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hf2 implements zs4, rz5 {
    public final /* synthetic */ wf2 a;

    public /* synthetic */ hf2(wf2 wf2Var) {
        this.a = wf2Var;
    }

    @Override // rz5
    public final void f(Canvas canvas, Bitmap bitmap, BitmapShader bitmapShader, int i, float f, int i2, int i3) {
        this.a.e3(canvas, bitmap, bitmapShader, i, f, i2, i3);
    }

    @Override // zs4
    public final boolean run() {
        TLRPC.Message message;
        jp5 jp5Var;
        wf2 wf2Var = this.a;
        vh7 vh7Var = wf2Var.W5;
        if (vh7Var == null || (message = vh7Var.k) == null) {
            return false;
        }
        if (vh7Var.D != 29 || ((jp5Var = wf2Var.d6) != null && jp5Var.i)) {
            return (message.noforwards && !vh7.o3(message)) || wf2Var.W5.e5() || wf2Var.W5.H2();
        }
        return true;
    }
}
