// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
        if (mb4Var.S >= 1.0f) {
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
