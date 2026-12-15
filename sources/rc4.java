// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rc4 implements hd4, vt5 {
    public final /* synthetic */ cd4 a;

    public /* synthetic */ rc4(cd4 cd4Var) {
        this.a = cd4Var;
    }

    @Override // vt5
    public final void t(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        if (!z || z2) {
            return;
        }
        cd4 cd4Var = this.a;
        if (cd4Var.d0 >= 1.0f) {
            cd4Var.post(new qc4(cd4Var, (byte) 1));
        }
    }

    @Override // vt5
    public final void q(ImageReceiver imageReceiver) {
    }

    @Override // vt5
    public final void x(int i, Drawable drawable) {
    }
}
