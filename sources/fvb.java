// default package

import android.view.SurfaceView;
import org.telegram.messenger.video.VideoPlayerHolderBase;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class fvb extends VideoPlayerHolderBase {
    public boolean a;
    public final /* synthetic */ gvb b;

    public fvb(gvb gvbVar, SurfaceView surfaceView, yub yubVar) {
        this.b = gvbVar;
        if (gvbVar.a) {
            with(surfaceView);
        } else {
            with(yubVar);
        }
    }

    @Override // org.telegram.messenger.video.VideoPlayerHolderBase
    public final boolean needRepeat() {
        return this.b.p1;
    }

    @Override // org.telegram.messenger.video.VideoPlayerHolderBase
    public final void onRenderedFirstFrame() {
        gvb gvbVar = this.b;
        s50 s50Var = gvbVar.J0;
        if (s50Var != null) {
            s50Var.a = true;
            this.firstFrameRendered = true;
            s50Var.m();
            if (!this.paused || gvbVar.G0 == null) {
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
                an.h3(new Runnable(this) { // from class: evb
                    public final /* synthetic */ fvb b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        fvb fvbVar = this.b;
                        switch (b2) {
                            case 0:
                                fm8 x = fvbVar.b.x();
                                if (x != null) {
                                    em8 em8Var = x.s1;
                                    if (em8Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(x.getCurrentPeer());
                                        sb.append(" storyId=");
                                        w50.q(em8Var.a.id, sb);
                                        break;
                                    }
                                }
                                break;
                            default:
                                fm8 x2 = fvbVar.b.x();
                                if (x2 != null) {
                                    em8 em8Var2 = x2.s1;
                                    if (em8Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(x2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        w50.q(em8Var2.a.id, sb2);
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
                an.h3(new Runnable(this) { // from class: evb
                    public final /* synthetic */ fvb b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b2;
                        fvb fvbVar = this.b;
                        switch (b22) {
                            case 0:
                                fm8 x = fvbVar.b.x();
                                if (x != null) {
                                    em8 em8Var = x.s1;
                                    if (em8Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(x.getCurrentPeer());
                                        sb.append(" storyId=");
                                        w50.q(em8Var.a.id, sb);
                                        break;
                                    }
                                }
                                break;
                            default:
                                fm8 x2 = fvbVar.b.x();
                                if (x2 != null) {
                                    em8 em8Var2 = x2.s1;
                                    if (em8Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(x2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        w50.q(em8Var2.a.id, sb2);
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
