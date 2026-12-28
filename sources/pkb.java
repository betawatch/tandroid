// default package

import android.view.SurfaceView;
import org.telegram.messenger.video.VideoPlayerHolderBase;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class pkb extends VideoPlayerHolderBase {
    public boolean a;
    public final /* synthetic */ qkb b;

    public pkb(qkb qkbVar, SurfaceView surfaceView, ikb ikbVar) {
        this.b = qkbVar;
        if (qkbVar.a) {
            with(surfaceView);
        } else {
            with(ikbVar);
        }
    }

    @Override // org.telegram.messenger.video.VideoPlayerHolderBase
    public final boolean needRepeat() {
        return this.b.p1;
    }

    @Override // org.telegram.messenger.video.VideoPlayerHolderBase
    public final void onRenderedFirstFrame() {
        qkb qkbVar = this.b;
        d50 d50Var = qkbVar.J0;
        if (d50Var != null) {
            d50Var.a = true;
            this.firstFrameRendered = true;
            d50Var.m();
            if (!this.paused || qkbVar.G0 == null) {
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
                nm.h3(new Runnable(this) { // from class: okb
                    public final /* synthetic */ pkb b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        pkb pkbVar = this.b;
                        switch (b2) {
                            case 0:
                                bf8 x = pkbVar.b.x();
                                if (x != null) {
                                    af8 af8Var = x.s1;
                                    if (af8Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(x.getCurrentPeer());
                                        sb.append(" storyId=");
                                        h50.q(af8Var.a.id, sb);
                                        break;
                                    }
                                }
                                break;
                            default:
                                bf8 x2 = pkbVar.b.x();
                                if (x2 != null) {
                                    af8 af8Var2 = x2.s1;
                                    if (af8Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(x2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        h50.q(af8Var2.a.id, sb2);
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
                nm.h3(new Runnable(this) { // from class: okb
                    public final /* synthetic */ pkb b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b2;
                        pkb pkbVar = this.b;
                        switch (b22) {
                            case 0:
                                bf8 x = pkbVar.b.x();
                                if (x != null) {
                                    af8 af8Var = x.s1;
                                    if (af8Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(x.getCurrentPeer());
                                        sb.append(" storyId=");
                                        h50.q(af8Var.a.id, sb);
                                        break;
                                    }
                                }
                                break;
                            default:
                                bf8 x2 = pkbVar.b.x();
                                if (x2 != null) {
                                    af8 af8Var2 = x2.s1;
                                    if (af8Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(x2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        h50.q(af8Var2.a.id, sb2);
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
