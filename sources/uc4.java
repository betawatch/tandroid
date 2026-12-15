// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uc4 implements kd4, yt5 {
    public final /* synthetic */ fd4 a;

    public /* synthetic */ uc4(fd4 fd4Var) {
        this.a = fd4Var;
    }

    @Override // yt5
    public final void t(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        if (!z || z2) {
            return;
        }
        fd4 fd4Var = this.a;
        if (fd4Var.d0 >= 1.0f) {
            fd4Var.post(new tc4(fd4Var, (byte) 1));
        }
    }

    @Override // yt5
    public final void q(ImageReceiver imageReceiver) {
    }

    @Override // yt5
    public final void x(int i, Drawable drawable) {
    }
}
