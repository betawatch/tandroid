// default package

import org.telegram.messenger.voip.Instance;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class rx9 implements Instance.OnStateUpdatedListener {
    public final /* synthetic */ tx9 a;

    public rx9(tx9 tx9Var) {
        this.a = tx9Var;
    }

    @Override // org.telegram.messenger.voip.Instance.OnStateUpdatedListener
    public final void onStateUpdated(int i, boolean z) {
        lf4.b("[LivePlayer] connectionState = " + i);
        tx9 tx9Var = this.a;
        boolean z2 = true;
        if (i != 3 && i != 1 && i != 2) {
            z2 = false;
        }
        if (tx9Var.G == z2) {
            return;
        }
        tx9Var.G = z2;
        am.f3(new pf6(tx9Var, (byte) 3));
    }
}
