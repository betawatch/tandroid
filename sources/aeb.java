// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class aeb extends jgc {
    public final /* synthetic */ StickersActivity b;

    public aeb(StickersActivity stickersActivity) {
        this.b = stickersActivity;
    }

    @Override // jgc
    public final void g(TLRPC.StickerSetCovered stickerSetCovered, boolean z) {
        int i;
        StickersActivity stickersActivity = this.b;
        i = ((e) stickersActivity).currentAccount;
        qy6.d0(i).i2(stickersActivity.getParentActivity(), stickerSetCovered, 2, this.b, false, false);
    }

    @Override // jgc
    public final void h(TLRPC.StickerSetCovered stickerSetCovered) {
        int i;
        StickersActivity stickersActivity = this.b;
        i = ((e) stickersActivity).currentAccount;
        qy6.d0(i).i2(stickersActivity.getParentActivity(), stickerSetCovered, 0, this.b, false, false);
    }
}
