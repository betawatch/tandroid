// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ld4 implements ce4, du5 {
    public final /* synthetic */ xd4 a;

    public /* synthetic */ ld4(xd4 xd4Var) {
        this.a = xd4Var;
    }

    @Override // du5
    public final void A(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        if (!z || z2) {
            return;
        }
        xd4 xd4Var = this.a;
        if (xd4Var.h0 >= 1.0f) {
            xd4Var.post(new kd4(xd4Var, (byte) 1));
        }
    }

    @Override // du5
    public final void p(ImageReceiver imageReceiver) {
    }

    @Override // du5
    public final void J(int i, Drawable drawable) {
    }
}
