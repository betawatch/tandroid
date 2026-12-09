// default package

import org.telegram.messenger.voip.Instance;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ay9 implements Instance.OnStateUpdatedListener {
    public final /* synthetic */ cy9 a;

    public ay9(cy9 cy9Var) {
        this.a = cy9Var;
    }

    @Override // org.telegram.messenger.voip.Instance.OnStateUpdatedListener
    public final void onStateUpdated(int i, boolean z) {
        mf4.b("[LivePlayer] connectionState = " + i);
        cy9 cy9Var = this.a;
        boolean z2 = true;
        if (i != 3 && i != 1 && i != 2) {
            z2 = false;
        }
        if (cy9Var.G == z2) {
            return;
        }
        cy9Var.G = z2;
        bm.f3(new qf6(cy9Var, (byte) 3));
    }
}
