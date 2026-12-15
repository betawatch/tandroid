// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uc4 implements kd4, au5 {
    public final /* synthetic */ fd4 a;

    public /* synthetic */ uc4(fd4 fd4Var) {
        this.a = fd4Var;
    }

    @Override // au5
    public final void t(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        if (!z || z2) {
            return;
        }
        fd4 fd4Var = this.a;
        if (fd4Var.d0 >= 1.0f) {
            fd4Var.post(new tc4(fd4Var, (byte) 1));
        }
    }

    @Override // au5
    public final void q(ImageReceiver imageReceiver) {
    }

    @Override // au5
    public final void x(int i, Drawable drawable) {
    }
}
