// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ec4 implements vc4, bt5 {
    public final /* synthetic */ qc4 a;

    public /* synthetic */ ec4(qc4 qc4Var) {
        this.a = qc4Var;
    }

    @Override // bt5
    public final void a0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        if (!z || z2) {
            return;
        }
        qc4 qc4Var = this.a;
        if (qc4Var.d0 >= 1.0f) {
            qc4Var.post(new dc4(qc4Var, (byte) 1));
        }
    }

    @Override // bt5
    public final void K(ImageReceiver imageReceiver) {
    }

    @Override // bt5
    public final void z0(int i, Drawable drawable) {
    }
}
