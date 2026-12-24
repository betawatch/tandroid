// default package

import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
            up5 up5Var = uwVar.a;
            kp6 kp6Var = up5Var.E;
            long j = pageblockvideo.video_id;
            vw a = vw.a(up5Var.x, uwVar);
            uwVar.c(a);
            kp6Var.k(j, a);
        }
    }
}
