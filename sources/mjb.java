// default package

import android.content.Context;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class mjb extends xm5 {
    public final /* synthetic */ ujb a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mjb(ujb ujbVar, Context context) {
        super(context);
        this.a = ujbVar;
    }

    @Override // xm5, android.view.View
    public final void invalidate() {
        super.invalidate();
        a40 a40Var = this.a.G0;
        if (a40Var != null) {
            a40Var.m();
        }
    }
}
