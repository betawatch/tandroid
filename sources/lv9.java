// default package

import org.telegram.messenger.voip.Instance;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class lv9 implements Instance.OnStateUpdatedListener {
    public final /* synthetic */ nv9 a;

    public lv9(nv9 nv9Var) {
        this.a = nv9Var;
    }

    @Override // org.telegram.messenger.voip.Instance.OnStateUpdatedListener
    public final void onStateUpdated(int i, boolean z) {
        ve4.b("[LivePlayer] connectionState = " + i);
        nv9 nv9Var = this.a;
        boolean z2 = true;
        if (i != 3 && i != 1 && i != 2) {
            z2 = false;
        }
        if (nv9Var.G == z2) {
            return;
        }
        nv9Var.G = z2;
        pl.e3(new wd6(nv9Var, (byte) 3));
    }
}
