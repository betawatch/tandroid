// default package

import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ow extends VideoPlayerHolderBase {
    public final /* synthetic */ pw a;

    public ow(pw pwVar) {
        this.a = pwVar;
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
        pw pwVar = this.a;
        pwVar.n.setAlpha(1.0f);
        TL_iv.pageBlockVideo pageblockvideo = pwVar.M;
        if (pageblockvideo != null) {
            gn5 gn5Var = pwVar.a;
            qm6 qm6Var = gn5Var.E;
            long j = pageblockvideo.video_id;
            qw a = qw.a(gn5Var.x, pwVar);
            pwVar.c(a);
            qm6Var.k(j, a);
        }
    }
}
