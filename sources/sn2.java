// default package

import android.view.TextureView;
import org.telegram.messenger.video.VideoPlayerHolderBase;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class sn2 extends VideoPlayerHolderBase {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ sn2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // org.telegram.messenger.video.VideoPlayerHolderBase
    public final boolean needRepeat() {
        switch (this.a) {
            case 0:
                return !((tn2) this.b).p.o0;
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
                tn2 tn2Var = (tn2) obj;
                tn2Var.f = true;
                tn2Var.p.invalidate();
                break;
            default:
                ttc ttcVar = (ttc) obj;
                TextureView textureView = ttcVar.O;
                if (textureView != null && !ttcVar.K) {
                    textureView.setAlpha(0.0f);
                    textureView.animate().alpha(1.0f).setListener(new eeb(this, (byte) 24)).setDuration(200L);
                    break;
                }
                break;
        }
    }

    @Override // org.telegram.messenger.video.VideoPlayerHolderBase
    public final void onStateChanged(boolean z, int i) {
        switch (this.a) {
            case 1:
                ttc ttcVar = (ttc) this.b;
                sn2 sn2Var = ttcVar.M;
                if (sn2Var != null) {
                    if (i != 4) {
                        if (i == 1) {
                            sn2Var.play();
                            break;
                        }
                    } else {
                        sn2Var.seekTo(0L);
                        ttcVar.M.play();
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
                bm.g3(new rn2(this, i, i2, i3, (byte) 0));
                break;
            default:
                super.onVideoSizeChanged(i, i2, i3, f);
                break;
        }
    }
}
