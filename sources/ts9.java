// default package

import org.telegram.messenger.voip.Instance;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ts9 implements Instance.OnStateUpdatedListener {
    public final /* synthetic */ vs9 a;

    public ts9(vs9 vs9Var) {
        this.a = vs9Var;
    }

    @Override // org.telegram.messenger.voip.Instance.OnStateUpdatedListener
    public final void onStateUpdated(int i, boolean z) {
        fd4.b("[LivePlayer] connectionState = " + i);
        vs9 vs9Var = this.a;
        boolean z2 = true;
        if (i != 3 && i != 1 && i != 2) {
            z2 = false;
        }
        if (vs9Var.G == z2) {
            return;
        }
        vs9Var.G = z2;
        hm.c3(new ub6(vs9Var, (byte) 3));
    }
}
