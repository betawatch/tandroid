// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class cb5 extends py8 {
    public final /* synthetic */ fd5 t1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cb5(fd5 fd5Var, LaunchActivity launchActivity, yb5 yb5Var, nc5 nc5Var, bb5 bb5Var) {
        super(launchActivity, yb5Var, nc5Var, bb5Var);
        this.t1 = fd5Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.t1.b.invalidate();
    }
}
