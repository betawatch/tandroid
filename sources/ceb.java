// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ceb extends lgc {
    public final /* synthetic */ StickersActivity b;

    public ceb(StickersActivity stickersActivity) {
        this.b = stickersActivity;
    }

    @Override // lgc
    public final void g(TLRPC.StickerSetCovered stickerSetCovered, boolean z) {
        int i;
        StickersActivity stickersActivity = this.b;
        i = ((e) stickersActivity).currentAccount;
        sy6.d0(i).i2(stickersActivity.getParentActivity(), stickerSetCovered, 2, this.b, false, false);
    }

    @Override // lgc
    public final void h(TLRPC.StickerSetCovered stickerSetCovered) {
        int i;
        StickersActivity stickersActivity = this.b;
        i = ((e) stickersActivity).currentAccount;
        sy6.d0(i).i2(stickersActivity.getParentActivity(), stickerSetCovered, 0, this.b, false, false);
    }
}
