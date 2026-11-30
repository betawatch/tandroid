// default package

import org.telegram.messenger.voip.Instance;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ls9 implements Instance.OnStateUpdatedListener {
    public final /* synthetic */ ns9 a;

    public ls9(ns9 ns9Var) {
        this.a = ns9Var;
    }

    @Override // org.telegram.messenger.voip.Instance.OnStateUpdatedListener
    public final void onStateUpdated(int i, boolean z) {
        yc4.b("[LivePlayer] connectionState = " + i);
        ns9 ns9Var = this.a;
        boolean z2 = true;
        if (i != 3 && i != 1 && i != 2) {
            z2 = false;
        }
        if (ns9Var.G == z2) {
            return;
        }
        ns9Var.G = z2;
        gl.d3(new ya6(ns9Var, (byte) 3));
    }
}
