// default package

import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class iw extends VideoPlayerHolderBase {
    public final /* synthetic */ jw a;

    public iw(jw jwVar) {
        this.a = jwVar;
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
        jw jwVar = this.a;
        jwVar.n.setAlpha(1.0f);
        TL_iv.pageBlockVideo pageblockvideo = jwVar.M;
        if (pageblockvideo != null) {
            sm5 sm5Var = jwVar.a;
            am6 am6Var = sm5Var.E;
            long j = pageblockvideo.video_id;
            kw a = kw.a(sm5Var.x, jwVar);
            jwVar.c(a);
            am6Var.k(j, a);
        }
    }
}
