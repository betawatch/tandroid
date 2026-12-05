// default package

import org.telegram.messenger.voip.Instance;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class sw9 implements Instance.OnStateUpdatedListener {
    public final /* synthetic */ uw9 a;

    public sw9(uw9 uw9Var) {
        this.a = uw9Var;
    }

    @Override // org.telegram.messenger.voip.Instance.OnStateUpdatedListener
    public final void onStateUpdated(int i, boolean z) {
        ef4.b("[LivePlayer] connectionState = " + i);
        uw9 uw9Var = this.a;
        boolean z2 = true;
        if (i != 3 && i != 1 && i != 2) {
            z2 = false;
        }
        if (uw9Var.G == z2) {
            return;
        }
        uw9Var.G = z2;
        pl.e3(new ge6(uw9Var, (byte) 3));
    }
}
