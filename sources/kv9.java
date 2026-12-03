// default package

import org.telegram.messenger.voip.Instance;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class kv9 implements Instance.OnStateUpdatedListener {
    public final /* synthetic */ mv9 a;

    public kv9(mv9 mv9Var) {
        this.a = mv9Var;
    }

    @Override // org.telegram.messenger.voip.Instance.OnStateUpdatedListener
    public final void onStateUpdated(int i, boolean z) {
        ue4.b("[LivePlayer] connectionState = " + i);
        mv9 mv9Var = this.a;
        boolean z2 = true;
        if (i != 3 && i != 1 && i != 2) {
            z2 = false;
        }
        if (mv9Var.G == z2) {
            return;
        }
        mv9Var.G = z2;
        ol.d3(new ud6(mv9Var, (byte) 3));
    }
}
