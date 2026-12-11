// default package

import android.view.SurfaceView;
import org.telegram.messenger.video.VideoPlayerHolderBase;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class tkb extends VideoPlayerHolderBase {
    public boolean a;
    public final /* synthetic */ ukb b;

    public tkb(ukb ukbVar, SurfaceView surfaceView, mkb mkbVar) {
        this.b = ukbVar;
        if (ukbVar.a) {
            with(surfaceView);
        } else {
            with(mkbVar);
        }
    }

    @Override // org.telegram.messenger.video.VideoPlayerHolderBase
    public final boolean needRepeat() {
        return this.b.m1;
    }

    @Override // org.telegram.messenger.video.VideoPlayerHolderBase
    public final void onRenderedFirstFrame() {
        ukb ukbVar = this.b;
        k40 k40Var = ukbVar.G0;
        if (k40Var != null) {
            k40Var.a = true;
            this.firstFrameRendered = true;
            k40Var.m();
            if (!this.paused || ukbVar.D0 == null) {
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
                am.f3(new Runnable(this) { // from class: skb
                    public final /* synthetic */ tkb b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        tkb tkbVar = this.b;
                        switch (b2) {
                            case 0:
                                zd8 w = tkbVar.b.w();
                                if (w != null) {
                                    yd8 yd8Var = w.o1;
                                    if (yd8Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(w.getCurrentPeer());
                                        sb.append(" storyId=");
                                        j10.q(yd8Var.a.id, sb);
                                        break;
                                    }
                                }
                                break;
                            default:
                                zd8 w2 = tkbVar.b.w();
                                if (w2 != null) {
                                    yd8 yd8Var2 = w2.o1;
                                    if (yd8Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(w2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        j10.q(yd8Var2.a.id, sb2);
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
                am.f3(new Runnable(this) { // from class: skb
                    public final /* synthetic */ tkb b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b2;
                        tkb tkbVar = this.b;
                        switch (b22) {
                            case 0:
                                zd8 w = tkbVar.b.w();
                                if (w != null) {
                                    yd8 yd8Var = w.o1;
                                    if (yd8Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(w.getCurrentPeer());
                                        sb.append(" storyId=");
                                        j10.q(yd8Var.a.id, sb);
                                        break;
                                    }
                                }
                                break;
                            default:
                                zd8 w2 = tkbVar.b.w();
                                if (w2 != null) {
                                    yd8 yd8Var2 = w2.o1;
                                    if (yd8Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(w2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        j10.q(yd8Var2.a.id, sb2);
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
