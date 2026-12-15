// default package

import org.telegram.messenger.voip.Instance;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class az9 implements Instance.OnStateUpdatedListener {
    public final /* synthetic */ cz9 a;

    public az9(cz9 cz9Var) {
        this.a = cz9Var;
    }

    @Override // org.telegram.messenger.voip.Instance.OnStateUpdatedListener
    public final void onStateUpdated(int i, boolean z) {
        cg4.b("[LivePlayer] connectionState = " + i);
        cz9 cz9Var = this.a;
        boolean z2 = true;
        if (i != 3 && i != 1 && i != 2) {
            z2 = false;
        }
        if (cz9Var.G == z2) {
            return;
        }
        cz9Var.G = z2;
        bm.f3(new og6(cz9Var, (byte) 3));
    }
}
