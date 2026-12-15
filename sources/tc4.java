// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tc4 implements jd4, xt5 {
    public final /* synthetic */ ed4 a;

    public /* synthetic */ tc4(ed4 ed4Var) {
        this.a = ed4Var;
    }

    @Override // xt5
    public final void t(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        if (!z || z2) {
            return;
        }
        ed4 ed4Var = this.a;
        if (ed4Var.d0 >= 1.0f) {
            ed4Var.post(new sc4(ed4Var, (byte) 1));
        }
    }

    @Override // xt5
    public final void q(ImageReceiver imageReceiver) {
    }

    @Override // xt5
    public final void x(int i, Drawable drawable) {
    }
}
