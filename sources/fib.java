// default package

import android.view.SurfaceView;
import org.telegram.messenger.video.VideoPlayerHolderBase;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class fib extends VideoPlayerHolderBase {
    public boolean a;
    public final /* synthetic */ gib b;

    public fib(gib gibVar, SurfaceView surfaceView, yhb yhbVar) {
        this.b = gibVar;
        if (gibVar.a) {
            with(surfaceView);
        } else {
            with(yhbVar);
        }
    }

    @Override // org.telegram.messenger.video.VideoPlayerHolderBase
    public final boolean needRepeat() {
        return this.b.m1;
    }

    @Override // org.telegram.messenger.video.VideoPlayerHolderBase
    public final void onRenderedFirstFrame() {
        gib gibVar = this.b;
        z30 z30Var = gibVar.G0;
        if (z30Var != null) {
            z30Var.a = true;
            this.firstFrameRendered = true;
            z30Var.m();
            if (!this.paused || gibVar.D0 == null) {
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
                ol.d3(new Runnable(this) { // from class: eib
                    public final /* synthetic */ fib b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        fib fibVar = this.b;
                        switch (b2) {
                            case 0:
                                nb8 x = fibVar.b.x();
                                if (x != null) {
                                    mb8 mb8Var = x.I1;
                                    if (mb8Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(x.getCurrentPeer());
                                        sb.append(" storyId=");
                                        z00.q(mb8Var.a.id, sb);
                                        break;
                                    }
                                }
                                break;
                            default:
                                nb8 x2 = fibVar.b.x();
                                if (x2 != null) {
                                    mb8 mb8Var2 = x2.I1;
                                    if (mb8Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(x2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        z00.q(mb8Var2.a.id, sb2);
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
                ol.d3(new Runnable(this) { // from class: eib
                    public final /* synthetic */ fib b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b2;
                        fib fibVar = this.b;
                        switch (b22) {
                            case 0:
                                nb8 x = fibVar.b.x();
                                if (x != null) {
                                    mb8 mb8Var = x.I1;
                                    if (mb8Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(x.getCurrentPeer());
                                        sb.append(" storyId=");
                                        z00.q(mb8Var.a.id, sb);
                                        break;
                                    }
                                }
                                break;
                            default:
                                nb8 x2 = fibVar.b.x();
                                if (x2 != null) {
                                    mb8 mb8Var2 = x2.I1;
                                    if (mb8Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(x2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        z00.q(mb8Var2.a.id, sb2);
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
