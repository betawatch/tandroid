// default package

import android.view.SurfaceView;
import org.telegram.messenger.video.VideoPlayerHolderBase;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class fmb extends VideoPlayerHolderBase {
    public boolean a;
    public final /* synthetic */ gmb b;

    public fmb(gmb gmbVar, SurfaceView surfaceView, ylb ylbVar) {
        this.b = gmbVar;
        if (gmbVar.a) {
            with(surfaceView);
        } else {
            with(ylbVar);
        }
    }

    @Override // org.telegram.messenger.video.VideoPlayerHolderBase
    public final boolean needRepeat() {
        return this.b.m1;
    }

    @Override // org.telegram.messenger.video.VideoPlayerHolderBase
    public final void onRenderedFirstFrame() {
        gmb gmbVar = this.b;
        k40 k40Var = gmbVar.G0;
        if (k40Var != null) {
            k40Var.a = true;
            this.firstFrameRendered = true;
            k40Var.m();
            if (!this.paused || gmbVar.D0 == null) {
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
                bm.f3(new Runnable(this) { // from class: emb
                    public final /* synthetic */ fmb b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        fmb fmbVar = this.b;
                        switch (b2) {
                            case 0:
                                bf8 w = fmbVar.b.w();
                                if (w != null) {
                                    af8 af8Var = w.p1;
                                    if (af8Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(w.getCurrentPeer());
                                        sb.append(" storyId=");
                                        o40.q(af8Var.a.id, sb);
                                        break;
                                    }
                                }
                                break;
                            default:
                                bf8 w2 = fmbVar.b.w();
                                if (w2 != null) {
                                    af8 af8Var2 = w2.p1;
                                    if (af8Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(w2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        o40.q(af8Var2.a.id, sb2);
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
                bm.f3(new Runnable(this) { // from class: emb
                    public final /* synthetic */ fmb b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b2;
                        fmb fmbVar = this.b;
                        switch (b22) {
                            case 0:
                                bf8 w = fmbVar.b.w();
                                if (w != null) {
                                    af8 af8Var = w.p1;
                                    if (af8Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(w.getCurrentPeer());
                                        sb.append(" storyId=");
                                        o40.q(af8Var.a.id, sb);
                                        break;
                                    }
                                }
                                break;
                            default:
                                bf8 w2 = fmbVar.b.w();
                                if (w2 != null) {
                                    af8 af8Var2 = w2.p1;
                                    if (af8Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(w2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        o40.q(af8Var2.a.id, sb2);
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
