// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
