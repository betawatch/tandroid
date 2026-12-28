// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class dcb extends d1f {
    public final /* synthetic */ StickersActivity b;

    public dcb(StickersActivity stickersActivity) {
        this.b = stickersActivity;
    }

    @Override // d1f
    public final void g(rrc rrcVar, boolean z) {
        int i;
        StickersActivity stickersActivity = this.b;
        i = ((e) stickersActivity).currentAccount;
        sy6.e0(i).j2(stickersActivity.getParentActivity(), rrcVar, 2, this.b, false, false);
    }

    @Override // d1f
    public final void h(rrc rrcVar) {
        int i;
        StickersActivity stickersActivity = this.b;
        i = ((e) stickersActivity).currentAccount;
        sy6.e0(i).j2(stickersActivity.getParentActivity(), rrcVar, 0, this.b, false, false);
    }
}
