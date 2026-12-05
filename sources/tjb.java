// default package

import android.view.SurfaceView;
import org.telegram.messenger.video.VideoPlayerHolderBase;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class tjb extends VideoPlayerHolderBase {
    public boolean a;
    public final /* synthetic */ ujb b;

    public tjb(ujb ujbVar, SurfaceView surfaceView, mjb mjbVar) {
        this.b = ujbVar;
        if (ujbVar.a) {
            with(surfaceView);
        } else {
            with(mjbVar);
        }
    }

    @Override // org.telegram.messenger.video.VideoPlayerHolderBase
    public final boolean needRepeat() {
        return this.b.m1;
    }

    @Override // org.telegram.messenger.video.VideoPlayerHolderBase
    public final void onRenderedFirstFrame() {
        ujb ujbVar = this.b;
        a40 a40Var = ujbVar.G0;
        if (a40Var != null) {
            a40Var.a = true;
            this.firstFrameRendered = true;
            a40Var.m();
            if (!this.paused || ujbVar.D0 == null) {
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
                pl.e3(new Runnable(this) { // from class: sjb
                    public final /* synthetic */ tjb b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        tjb tjbVar = this.b;
                        switch (b2) {
                            case 0:
                                wc8 x = tjbVar.b.x();
                                if (x != null) {
                                    vc8 vc8Var = x.I1;
                                    if (vc8Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(x.getCurrentPeer());
                                        sb.append(" storyId=");
                                        a10.q(vc8Var.a.id, sb);
                                        break;
                                    }
                                }
                                break;
                            default:
                                wc8 x2 = tjbVar.b.x();
                                if (x2 != null) {
                                    vc8 vc8Var2 = x2.I1;
                                    if (vc8Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(x2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        a10.q(vc8Var2.a.id, sb2);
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
                pl.e3(new Runnable(this) { // from class: sjb
                    public final /* synthetic */ tjb b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b2;
                        tjb tjbVar = this.b;
                        switch (b22) {
                            case 0:
                                wc8 x = tjbVar.b.x();
                                if (x != null) {
                                    vc8 vc8Var = x.I1;
                                    if (vc8Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(x.getCurrentPeer());
                                        sb.append(" storyId=");
                                        a10.q(vc8Var.a.id, sb);
                                        break;
                                    }
                                }
                                break;
                            default:
                                wc8 x2 = tjbVar.b.x();
                                if (x2 != null) {
                                    vc8 vc8Var2 = x2.I1;
                                    if (vc8Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(x2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        a10.q(vc8Var2.a.id, sb2);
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
