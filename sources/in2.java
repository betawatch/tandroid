// default package

import android.view.TextureView;
import org.telegram.messenger.video.VideoPlayerHolderBase;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class in2 extends VideoPlayerHolderBase {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ in2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // org.telegram.messenger.video.VideoPlayerHolderBase
    public final boolean needRepeat() {
        switch (this.a) {
            case 0:
                return !((jn2) this.b).p.o0;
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
                jn2 jn2Var = (jn2) obj;
                jn2Var.f = true;
                jn2Var.p.invalidate();
                break;
            default:
                roc rocVar = (roc) obj;
                TextureView textureView = rocVar.K;
                if (textureView != null && !rocVar.G) {
                    textureView.setAlpha(0.0f);
                    textureView.animate().alpha(1.0f).setListener(new tcb(this, (byte) 23)).setDuration(200L);
                    break;
                }
                break;
        }
    }

    @Override // org.telegram.messenger.video.VideoPlayerHolderBase
    public final void onStateChanged(boolean z, int i) {
        switch (this.a) {
            case 1:
                roc rocVar = (roc) this.b;
                in2 in2Var = rocVar.I;
                if (in2Var != null) {
                    if (i != 4) {
                        if (i == 1) {
                            in2Var.play();
                            break;
                        }
                    } else {
                        in2Var.seekTo(0L);
                        rocVar.I.play();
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
                bm.f3(new hn2(this, i, i2, i3, (byte) 0));
                break;
            default:
                super.onVideoSizeChanged(i, i2, i3, f);
                break;
        }
    }
}
