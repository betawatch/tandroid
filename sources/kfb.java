// default package

import android.view.SurfaceView;
import org.telegram.messenger.video.VideoPlayerHolderBase;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class kfb extends VideoPlayerHolderBase {
    public boolean a;
    public final /* synthetic */ lfb b;

    public kfb(lfb lfbVar, SurfaceView surfaceView, dfb dfbVar) {
        this.b = lfbVar;
        if (lfbVar.a) {
            with(surfaceView);
        } else {
            with(dfbVar);
        }
    }

    @Override // org.telegram.messenger.video.VideoPlayerHolderBase
    public final boolean needRepeat() {
        return this.b.m1;
    }

    @Override // org.telegram.messenger.video.VideoPlayerHolderBase
    public final void onRenderedFirstFrame() {
        lfb lfbVar = this.b;
        c40 c40Var = lfbVar.G0;
        if (c40Var != null) {
            c40Var.a = true;
            this.firstFrameRendered = true;
            c40Var.m();
            if (!this.paused || lfbVar.D0 == null) {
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
                hm.c3(new Runnable(this) { // from class: jfb
                    public final /* synthetic */ kfb b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        kfb kfbVar = this.b;
                        switch (b2) {
                            case 0:
                                x88 w = kfbVar.b.w();
                                if (w != null) {
                                    w88 w88Var = w.E1;
                                    if (w88Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(w.getCurrentPeer());
                                        sb.append(" storyId=");
                                        b10.q(w88Var.a.id, sb);
                                        break;
                                    }
                                }
                                break;
                            default:
                                x88 w2 = kfbVar.b.w();
                                if (w2 != null) {
                                    w88 w88Var2 = w2.E1;
                                    if (w88Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(w2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        b10.q(w88Var2.a.id, sb2);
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
                hm.c3(new Runnable(this) { // from class: jfb
                    public final /* synthetic */ kfb b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b2;
                        kfb kfbVar = this.b;
                        switch (b22) {
                            case 0:
                                x88 w = kfbVar.b.w();
                                if (w != null) {
                                    w88 w88Var = w.E1;
                                    if (w88Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(w.getCurrentPeer());
                                        sb.append(" storyId=");
                                        b10.q(w88Var.a.id, sb);
                                        break;
                                    }
                                }
                                break;
                            default:
                                x88 w2 = kfbVar.b.w();
                                if (w2 != null) {
                                    w88 w88Var2 = w2.E1;
                                    if (w88Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(w2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        b10.q(w88Var2.a.id, sb2);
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
