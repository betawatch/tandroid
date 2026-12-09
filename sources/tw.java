// default package

import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class tw extends VideoPlayerHolderBase {
    public final /* synthetic */ uw a;

    public tw(uw uwVar) {
        this.a = uwVar;
    }

    @Override // org.telegram.messenger.video.VideoPlayerHolderBase
    public final boolean needRepeat() {
        return true;
    }

    @Override // org.telegram.messenger.video.VideoPlayerHolderBase
    public final void onRenderedFirstFrame() {
        super.onRenderedFirstFrame();
        if (this.firstFrameRendered) {
            return;
        }
        this.firstFrameRendered = true;
        uw uwVar = this.a;
        uwVar.n.setAlpha(1.0f);
        TL_iv.pageBlockVideo pageblockvideo = uwVar.M;
        if (pageblockvideo != null) {
            ko5 ko5Var = uwVar.a;
            wn6 wn6Var = ko5Var.E;
            long j = pageblockvideo.video_id;
            vw a = vw.a(ko5Var.x, uwVar);
            uwVar.c(a);
            wn6Var.k(j, a);
        }
    }
}
