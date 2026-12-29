// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ad2 implements cp4, du5 {
    public final /* synthetic */ pd2 a;

    public /* synthetic */ ad2(pd2 pd2Var) {
        this.a = pd2Var;
    }

    @Override // du5
    public final void g(Canvas canvas, Bitmap bitmap, BitmapShader bitmapShader, int i, float f, int i2, int i3) {
        this.a.g3(canvas, bitmap, bitmapShader, i, f, i2, i3);
    }

    @Override // cp4
    public final boolean run() {
        TLRPC.Message message;
        xj5 xj5Var;
        pd2 pd2Var = this.a;
        dc7 dc7Var = pd2Var.W5;
        if (dc7Var == null || (message = dc7Var.k) == null) {
            return false;
        }
        if (dc7Var.D != 29 || ((xj5Var = pd2Var.d6) != null && xj5Var.i)) {
            return (message.noforwards && !dc7.q3(message)) || pd2Var.W5.g5() || pd2Var.W5.J2();
        }
        return true;
    }
}
