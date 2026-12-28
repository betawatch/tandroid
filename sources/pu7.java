// default package

import android.app.Activity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class pu7 extends dze {
    public final /* synthetic */ qu7 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pu7(qu7 qu7Var, Activity activity, wie wieVar) {
        super(activity, wieVar);
        this.x = qu7Var;
    }

    @Override // dze, tie
    public final void updateColors() {
        super.updateColors();
        this.c.setTextColor(aje.u0(aje.F6, this.x.getResourceProvider()));
    }
}
