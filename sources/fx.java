// default package

import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class fx extends VideoPlayerHolderBase {
    public final /* synthetic */ gx a;

    public fx(gx gxVar) {
        this.a = gxVar;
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
        gx gxVar = this.a;
        gxVar.n.setAlpha(1.0f);
        TL_iv.pageBlockVideo pageblockvideo = gxVar.P;
        if (pageblockvideo != null) {
            mp5 mp5Var = gxVar.a;
            sp6 sp6Var = mp5Var.H;
            long j = pageblockvideo.video_id;
            hx a = hx.a(mp5Var.x, gxVar);
            gxVar.c(a);
            sp6Var.k(j, a);
        }
    }
}
