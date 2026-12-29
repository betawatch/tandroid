// default package

import android.view.SurfaceView;
import org.telegram.messenger.video.VideoPlayerHolderBase;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class kmb extends VideoPlayerHolderBase {
    public boolean a;
    public final /* synthetic */ lmb b;

    public kmb(lmb lmbVar, SurfaceView surfaceView, dmb dmbVar) {
        this.b = lmbVar;
        if (lmbVar.a) {
            with(surfaceView);
        } else {
            with(dmbVar);
        }
    }

    @Override // org.telegram.messenger.video.VideoPlayerHolderBase
    public final boolean needRepeat() {
        return this.b.p1;
    }

    @Override // org.telegram.messenger.video.VideoPlayerHolderBase
    public final void onRenderedFirstFrame() {
        lmb lmbVar = this.b;
        d50 d50Var = lmbVar.J0;
        if (d50Var != null) {
            d50Var.a = true;
            this.firstFrameRendered = true;
            d50Var.m();
            if (!this.paused || lmbVar.G0 == null) {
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
                nm.h3(new Runnable(this) { // from class: jmb
                    public final /* synthetic */ kmb b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        kmb kmbVar = this.b;
                        switch (b2) {
                            case 0:
                                tg8 x = kmbVar.b.x();
                                if (x != null) {
                                    sg8 sg8Var = x.s1;
                                    if (sg8Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(x.getCurrentPeer());
                                        sb.append(" storyId=");
                                        h50.q(sg8Var.a.id, sb);
                                        break;
                                    }
                                }
                                break;
                            default:
                                tg8 x2 = kmbVar.b.x();
                                if (x2 != null) {
                                    sg8 sg8Var2 = x2.s1;
                                    if (sg8Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(x2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        h50.q(sg8Var2.a.id, sb2);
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
                nm.h3(new Runnable(this) { // from class: jmb
                    public final /* synthetic */ kmb b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b2;
                        kmb kmbVar = this.b;
                        switch (b22) {
                            case 0:
                                tg8 x = kmbVar.b.x();
                                if (x != null) {
                                    sg8 sg8Var = x.s1;
                                    if (sg8Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(x.getCurrentPeer());
                                        sb.append(" storyId=");
                                        h50.q(sg8Var.a.id, sb);
                                        break;
                                    }
                                }
                                break;
                            default:
                                tg8 x2 = kmbVar.b.x();
                                if (x2 != null) {
                                    sg8 sg8Var2 = x2.s1;
                                    if (sg8Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(x2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        h50.q(sg8Var2.a.id, sb2);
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
