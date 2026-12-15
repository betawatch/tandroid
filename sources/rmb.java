// default package

import android.view.SurfaceView;
import org.telegram.messenger.video.VideoPlayerHolderBase;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class rmb extends VideoPlayerHolderBase {
    public boolean a;
    public final /* synthetic */ smb b;

    public rmb(smb smbVar, SurfaceView surfaceView, kmb kmbVar) {
        this.b = smbVar;
        if (smbVar.a) {
            with(surfaceView);
        } else {
            with(kmbVar);
        }
    }

    @Override // org.telegram.messenger.video.VideoPlayerHolderBase
    public final boolean needRepeat() {
        return this.b.m1;
    }

    @Override // org.telegram.messenger.video.VideoPlayerHolderBase
    public final void onRenderedFirstFrame() {
        smb smbVar = this.b;
        k40 k40Var = smbVar.G0;
        if (k40Var != null) {
            k40Var.a = true;
            this.firstFrameRendered = true;
            k40Var.m();
            if (!this.paused || smbVar.D0 == null) {
                return;
            }
            prepareStub();
        }
    }

    @Override // org.telegram.messenger.video.VideoPlayerHolderBase
    public final void onStateChanged(boolean z, int i) {
        if (i == 3 || i == 2) {
            if (this.firstFrameRendered && i == 2) {
                this.a = true;
                final byte b = 0;
                bm.f3(new Runnable(this) { // from class: qmb
                    public final /* synthetic */ rmb b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        rmb rmbVar = this.b;
                        switch (b2) {
                            case 0:
                                hf8 w = rmbVar.b.w();
                                if (w != null) {
                                    gf8 gf8Var = w.p1;
                                    if (gf8Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(w.getCurrentPeer());
                                        sb.append(" storyId=");
                                        o40.q(gf8Var.a.id, sb);
                                        break;
                                    }
                                }
                                break;
                            default:
                                hf8 w2 = rmbVar.b.w();
                                if (w2 != null) {
                                    gf8 gf8Var2 = w2.p1;
                                    if (gf8Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(w2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        o40.q(gf8Var2.a.id, sb2);
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                });
            }
            if (this.a && i == 3) {
                this.a = false;
                final byte b2 = 1;
                bm.f3(new Runnable(this) { // from class: qmb
                    public final /* synthetic */ rmb b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b2;
                        rmb rmbVar = this.b;
                        switch (b22) {
                            case 0:
                                hf8 w = rmbVar.b.w();
                                if (w != null) {
                                    gf8 gf8Var = w.p1;
                                    if (gf8Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(w.getCurrentPeer());
                                        sb.append(" storyId=");
                                        o40.q(gf8Var.a.id, sb);
                                        break;
                                    }
                                }
                                break;
                            default:
                                hf8 w2 = rmbVar.b.w();
                                if (w2 != null) {
                                    gf8 gf8Var2 = w2.p1;
                                    if (gf8Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(w2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        o40.q(gf8Var2.a.id, sb2);
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                });
            }
        }
    }
}
