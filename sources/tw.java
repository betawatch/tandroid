// default package

import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
            gp5 gp5Var = uwVar.a;
            to6 to6Var = gp5Var.E;
            long j = pageblockvideo.video_id;
            vw a = vw.a(gp5Var.x, uwVar);
            uwVar.c(a);
            to6Var.k(j, a);
        }
    }
}
