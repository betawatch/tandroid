// default package

import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
            jp5 jp5Var = uwVar.a;
            wo6 wo6Var = jp5Var.E;
            long j = pageblockvideo.video_id;
            vw a = vw.a(jp5Var.x, uwVar);
            uwVar.c(a);
            wo6Var.k(j, a);
        }
    }
}
