// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class snb extends grc {
    public final /* synthetic */ StickersActivity b;

    public snb(StickersActivity stickersActivity) {
        this.b = stickersActivity;
    }

    @Override // grc
    public final void g(TLRPC.StickerSetCovered stickerSetCovered, boolean z) {
        int i;
        StickersActivity stickersActivity = this.b;
        i = ((e) stickersActivity).currentAccount;
        x57.e0(i).j2(stickersActivity.getParentActivity(), stickerSetCovered, 2, this.b, false, false);
    }

    @Override // grc
    public final void h(TLRPC.StickerSetCovered stickerSetCovered) {
        int i;
        StickersActivity stickersActivity = this.b;
        i = ((e) stickersActivity).currentAccount;
        x57.e0(i).j2(stickersActivity.getParentActivity(), stickerSetCovered, 0, this.b, false, false);
    }
}
