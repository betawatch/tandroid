// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lh4 implements ci4, b06 {
    public final /* synthetic */ xh4 a;

    public /* synthetic */ lh4(xh4 xh4Var) {
        this.a = xh4Var;
    }

    @Override // b06
    public final void s(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        if (!z || z2) {
            return;
        }
        xh4 xh4Var = this.a;
        if (xh4Var.h0 >= 1.0f) {
            xh4Var.post(new kh4(xh4Var, (byte) 1));
        }
    }

    @Override // b06
    public final void r(ImageReceiver imageReceiver) {
    }

    @Override // b06
    public final void A(int i, Drawable drawable) {
    }
}
