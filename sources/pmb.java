// default package

import android.view.SurfaceView;
import org.telegram.messenger.video.VideoPlayerHolderBase;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class pmb extends VideoPlayerHolderBase {
    public boolean a;
    public final /* synthetic */ qmb b;

    public pmb(qmb qmbVar, SurfaceView surfaceView, imb imbVar) {
        this.b = qmbVar;
        if (qmbVar.a) {
            with(surfaceView);
        } else {
            with(imbVar);
        }
    }

    @Override // org.telegram.messenger.video.VideoPlayerHolderBase
    public final boolean needRepeat() {
        return this.b.m1;
    }

    @Override // org.telegram.messenger.video.VideoPlayerHolderBase
    public final void onRenderedFirstFrame() {
        qmb qmbVar = this.b;
        k40 k40Var = qmbVar.G0;
        if (k40Var != null) {
            k40Var.a = true;
            this.firstFrameRendered = true;
            k40Var.m();
            if (!this.paused || qmbVar.D0 == null) {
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
                bm.f3(new Runnable(this) { // from class: omb
                    public final /* synthetic */ pmb b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        pmb pmbVar = this.b;
                        switch (b2) {
                            case 0:
                                ff8 w = pmbVar.b.w();
                                if (w != null) {
                                    ef8 ef8Var = w.p1;
                                    if (ef8Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(w.getCurrentPeer());
                                        sb.append(" storyId=");
                                        o40.q(ef8Var.a.id, sb);
                                        break;
                                    }
                                }
                                break;
                            default:
                                ff8 w2 = pmbVar.b.w();
                                if (w2 != null) {
                                    ef8 ef8Var2 = w2.p1;
                                    if (ef8Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(w2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        o40.q(ef8Var2.a.id, sb2);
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
                bm.f3(new Runnable(this) { // from class: omb
                    public final /* synthetic */ pmb b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b2;
                        pmb pmbVar = this.b;
                        switch (b22) {
                            case 0:
                                ff8 w = pmbVar.b.w();
                                if (w != null) {
                                    ef8 ef8Var = w.p1;
                                    if (ef8Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(w.getCurrentPeer());
                                        sb.append(" storyId=");
                                        o40.q(ef8Var.a.id, sb);
                                        break;
                                    }
                                }
                                break;
                            default:
                                ff8 w2 = pmbVar.b.w();
                                if (w2 != null) {
                                    ef8 ef8Var2 = w2.p1;
                                    if (ef8Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(w2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        o40.q(ef8Var2.a.id, sb2);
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
