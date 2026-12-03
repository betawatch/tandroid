// default package

import android.view.SurfaceView;
import org.telegram.messenger.video.VideoPlayerHolderBase;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class gib extends VideoPlayerHolderBase {
    public boolean a;
    public final /* synthetic */ hib b;

    public gib(hib hibVar, SurfaceView surfaceView, zhb zhbVar) {
        this.b = hibVar;
        if (hibVar.a) {
            with(surfaceView);
        } else {
            with(zhbVar);
        }
    }

    @Override // org.telegram.messenger.video.VideoPlayerHolderBase
    public final boolean needRepeat() {
        return this.b.m1;
    }

    @Override // org.telegram.messenger.video.VideoPlayerHolderBase
    public final void onRenderedFirstFrame() {
        hib hibVar = this.b;
        z30 z30Var = hibVar.G0;
        if (z30Var != null) {
            z30Var.a = true;
            this.firstFrameRendered = true;
            z30Var.m();
            if (!this.paused || hibVar.D0 == null) {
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
                ol.d3(new Runnable(this) { // from class: fib
                    public final /* synthetic */ gib b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        gib gibVar = this.b;
                        switch (b2) {
                            case 0:
                                ob8 x = gibVar.b.x();
                                if (x != null) {
                                    nb8 nb8Var = x.I1;
                                    if (nb8Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(x.getCurrentPeer());
                                        sb.append(" storyId=");
                                        z00.q(nb8Var.a.id, sb);
                                        break;
                                    }
                                }
                                break;
                            default:
                                ob8 x2 = gibVar.b.x();
                                if (x2 != null) {
                                    nb8 nb8Var2 = x2.I1;
                                    if (nb8Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(x2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        z00.q(nb8Var2.a.id, sb2);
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
                ol.d3(new Runnable(this) { // from class: fib
                    public final /* synthetic */ gib b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b2;
                        gib gibVar = this.b;
                        switch (b22) {
                            case 0:
                                ob8 x = gibVar.b.x();
                                if (x != null) {
                                    nb8 nb8Var = x.I1;
                                    if (nb8Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(x.getCurrentPeer());
                                        sb.append(" storyId=");
                                        z00.q(nb8Var.a.id, sb);
                                        break;
                                    }
                                }
                                break;
                            default:
                                ob8 x2 = gibVar.b.x();
                                if (x2 != null) {
                                    nb8 nb8Var2 = x2.I1;
                                    if (nb8Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(x2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        z00.q(nb8Var2.a.id, sb2);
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
