// default package

import android.view.TextureView;
import org.telegram.messenger.video.VideoPlayerHolderBase;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class rp2 extends VideoPlayerHolderBase {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rp2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // org.telegram.messenger.video.VideoPlayerHolderBase
    public final boolean needRepeat() {
        switch (this.a) {
            case 0:
                return !((sp2) this.b).p.r0;
            default:
                return super.needRepeat();
        }
    }

    @Override // org.telegram.messenger.video.VideoPlayerHolderBase
    public final void onRenderedFirstFrame() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                sp2 sp2Var = (sp2) obj;
                sp2Var.f = true;
                sp2Var.p.invalidate();
                break;
            default:
                ime imeVar = (ime) obj;
                TextureView textureView = imeVar.R;
                if (textureView != null && !imeVar.N) {
                    textureView.setAlpha(0.0f);
                    textureView.animate().alpha(1.0f).setListener(new wcb(this, (byte) 27)).setDuration(200L);
                    break;
                }
                break;
        }
    }

    @Override // org.telegram.messenger.video.VideoPlayerHolderBase
    public final void onStateChanged(boolean z, int i) {
        switch (this.a) {
            case 1:
                ime imeVar = (ime) this.b;
                rp2 rp2Var = imeVar.P;
                if (rp2Var != null) {
                    if (i != 4) {
                        if (i == 1) {
                            rp2Var.play();
                            break;
                        }
                    } else {
                        rp2Var.seekTo(0L);
                        imeVar.P.play();
                        break;
                    }
                }
                break;
            default:
                super.onStateChanged(z, i);
                break;
        }
    }

    @Override // org.telegram.messenger.video.VideoPlayerHolderBase
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        switch (this.a) {
            case 0:
                an.h3(new qp2(this, i, i2, i3, (byte) 0));
                break;
            default:
                super.onVideoSizeChanged(i, i2, i3, f);
                break;
        }
    }
}
