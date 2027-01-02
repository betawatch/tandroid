// default package

import android.view.TextureView;
import org.telegram.messenger.video.VideoPlayerHolderBase;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class bx extends VideoPlayerHolderBase {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bx(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // org.telegram.messenger.video.VideoPlayerHolderBase
    public final boolean needRepeat() {
        switch (this.a) {
            case 0:
                return true;
            case 1:
                return !((uk2) this.b).p.r0;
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
                cx cxVar = (cx) obj;
                super.onRenderedFirstFrame();
                if (!this.firstFrameRendered) {
                    this.firstFrameRendered = true;
                    cxVar.n.setAlpha(1.0f);
                    okc okcVar = cxVar.P;
                    if (okcVar != null) {
                        ik5 ik5Var = cxVar.a;
                        xj6 xj6Var = ik5Var.H;
                        long j = okcVar.video_id;
                        dx a = dx.a(ik5Var.x, cxVar);
                        cxVar.c(a);
                        xj6Var.k(j, a);
                        break;
                    }
                }
                break;
            case 1:
                uk2 uk2Var = (uk2) obj;
                uk2Var.f = true;
                uk2Var.p.invalidate();
                break;
            default:
                rof rofVar = (rof) obj;
                TextureView textureView = rofVar.R;
                if (textureView != null && !rofVar.N) {
                    textureView.setAlpha(0.0f);
                    textureView.animate().alpha(1.0f).setListener(new qna(this, (byte) 28)).setDuration(200L);
                    break;
                }
                break;
        }
    }

    @Override // org.telegram.messenger.video.VideoPlayerHolderBase
    public final void onStateChanged(boolean z, int i) {
        switch (this.a) {
            case 2:
                rof rofVar = (rof) this.b;
                bx bxVar = rofVar.P;
                if (bxVar != null) {
                    if (i != 4) {
                        if (i == 1) {
                            bxVar.play();
                            break;
                        }
                    } else {
                        bxVar.seekTo(0L);
                        rofVar.P.play();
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
            case 1:
                pm.h3(new tk2(this, i, i2, i3, (byte) 0));
                break;
            default:
                super.onVideoSizeChanged(i, i2, i3, f);
                break;
        }
    }
}
