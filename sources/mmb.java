// default package

import android.view.SurfaceView;
import org.telegram.messenger.video.VideoPlayerHolderBase;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class mmb extends VideoPlayerHolderBase {
    public boolean a;
    public final /* synthetic */ nmb b;

    public mmb(nmb nmbVar, SurfaceView surfaceView, fmb fmbVar) {
        this.b = nmbVar;
        if (nmbVar.a) {
            with(surfaceView);
        } else {
            with(fmbVar);
        }
    }

    @Override // org.telegram.messenger.video.VideoPlayerHolderBase
    public final boolean needRepeat() {
        return this.b.m1;
    }

    @Override // org.telegram.messenger.video.VideoPlayerHolderBase
    public final void onRenderedFirstFrame() {
        nmb nmbVar = this.b;
        k40 k40Var = nmbVar.G0;
        if (k40Var != null) {
            k40Var.a = true;
            this.firstFrameRendered = true;
            k40Var.m();
            if (!this.paused || nmbVar.D0 == null) {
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
                bm.f3(new Runnable(this) { // from class: lmb
                    public final /* synthetic */ mmb b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        mmb mmbVar = this.b;
                        switch (b2) {
                            case 0:
                                ef8 w = mmbVar.b.w();
                                if (w != null) {
                                    df8 df8Var = w.p1;
                                    if (df8Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(w.getCurrentPeer());
                                        sb.append(" storyId=");
                                        o40.q(df8Var.a.id, sb);
                                        break;
                                    }
                                }
                                break;
                            default:
                                ef8 w2 = mmbVar.b.w();
                                if (w2 != null) {
                                    df8 df8Var2 = w2.p1;
                                    if (df8Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(w2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        o40.q(df8Var2.a.id, sb2);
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
                bm.f3(new Runnable(this) { // from class: lmb
                    public final /* synthetic */ mmb b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b2;
                        mmb mmbVar = this.b;
                        switch (b22) {
                            case 0:
                                ef8 w = mmbVar.b.w();
                                if (w != null) {
                                    df8 df8Var = w.p1;
                                    if (df8Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(w.getCurrentPeer());
                                        sb.append(" storyId=");
                                        o40.q(df8Var.a.id, sb);
                                        break;
                                    }
                                }
                                break;
                            default:
                                ef8 w2 = mmbVar.b.w();
                                if (w2 != null) {
                                    df8 df8Var2 = w2.p1;
                                    if (df8Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(w2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        o40.q(df8Var2.a.id, sb2);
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
