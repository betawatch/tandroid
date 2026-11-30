// default package

import org.telegram.messenger.voip.Instance;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class st9 implements Instance.OnStateUpdatedListener {
    public final /* synthetic */ ut9 a;

    public st9(ut9 ut9Var) {
        this.a = ut9Var;
    }

    @Override // org.telegram.messenger.voip.Instance.OnStateUpdatedListener
    public final void onStateUpdated(int i, boolean z) {
        ed4.b("[LivePlayer] connectionState = " + i);
        ut9 ut9Var = this.a;
        boolean z2 = true;
        if (i != 3 && i != 1 && i != 2) {
            z2 = false;
        }
        if (ut9Var.G == z2) {
            return;
        }
        ut9Var.G = z2;
        hl.d3(new dc6(ut9Var, (byte) 3));
    }
}
