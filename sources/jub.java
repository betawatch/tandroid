// default package

import android.view.SurfaceView;
import org.telegram.messenger.video.VideoPlayerHolderBase;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class jub extends VideoPlayerHolderBase {
    public boolean a;
    public final /* synthetic */ kub b;

    public jub(kub kubVar, SurfaceView surfaceView, cub cubVar) {
        this.b = kubVar;
        if (kubVar.a) {
            with(surfaceView);
        } else {
            with(cubVar);
        }
    }

    @Override // org.telegram.messenger.video.VideoPlayerHolderBase
    public final boolean needRepeat() {
        return this.b.p1;
    }

    @Override // org.telegram.messenger.video.VideoPlayerHolderBase
    public final void onRenderedFirstFrame() {
        kub kubVar = this.b;
        u40 u40Var = kubVar.J0;
        if (u40Var != null) {
            u40Var.a = true;
            this.firstFrameRendered = true;
            u40Var.m();
            if (!this.paused || kubVar.G0 == null) {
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
                cm.f3(new Runnable(this) { // from class: iub
                    public final /* synthetic */ jub b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        jub jubVar = this.b;
                        switch (b2) {
                            case 0:
                                xl8 x = jubVar.b.x();
                                if (x != null) {
                                    wl8 wl8Var = x.s1;
                                    if (wl8Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(x.getCurrentPeer());
                                        sb.append(" storyId=");
                                        y40.q(wl8Var.a.id, sb);
                                        break;
                                    }
                                }
                                break;
                            default:
                                xl8 x2 = jubVar.b.x();
                                if (x2 != null) {
                                    wl8 wl8Var2 = x2.s1;
                                    if (wl8Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(x2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        y40.q(wl8Var2.a.id, sb2);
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
                cm.f3(new Runnable(this) { // from class: iub
                    public final /* synthetic */ jub b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b2;
                        jub jubVar = this.b;
                        switch (b22) {
                            case 0:
                                xl8 x = jubVar.b.x();
                                if (x != null) {
                                    wl8 wl8Var = x.s1;
                                    if (wl8Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(x.getCurrentPeer());
                                        sb.append(" storyId=");
                                        y40.q(wl8Var.a.id, sb);
                                        break;
                                    }
                                }
                                break;
                            default:
                                xl8 x2 = jubVar.b.x();
                                if (x2 != null) {
                                    wl8 wl8Var2 = x2.s1;
                                    if (wl8Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(x2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        y40.q(wl8Var2.a.id, sb2);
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
