// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class db4 implements qb4, nq5 {
    public final /* synthetic */ mb4 a;

    public /* synthetic */ db4(mb4 mb4Var) {
        this.a = mb4Var;
    }

    @Override // nq5
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        if (!z || z2) {
            return;
        }
        mb4 mb4Var = this.a;
        if (mb4Var.T >= 1.0f) {
            mb4Var.post(new cb4(mb4Var, (byte) 1));
        }
    }

    @Override // nq5
    public final void L(ImageReceiver imageReceiver) {
    }

    @Override // nq5
    public final void B0(int i, Drawable drawable) {
    }
}
