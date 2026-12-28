// default package

import org.telegram.messenger.voip.Instance;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class my9 implements Instance.OnStateUpdatedListener {
    public final /* synthetic */ ny9 a;

    public my9(ny9 ny9Var) {
        this.a = ny9Var;
    }

    @Override // org.telegram.messenger.voip.Instance.OnStateUpdatedListener
    public final void onStateUpdated(int i, boolean z) {
        tg4.b("[LivePlayer] connectionState = " + i);
        ny9 ny9Var = this.a;
        boolean z2 = true;
        if (i != 3 && i != 1 && i != 2) {
            z2 = false;
        }
        if (ny9Var.J == z2) {
            return;
        }
        ny9Var.J = z2;
        nm.h3(new qg6(ny9Var, (byte) 3));
    }
}
