// default package

import android.view.SurfaceView;
import org.telegram.messenger.video.VideoPlayerHolderBase;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class dfb extends VideoPlayerHolderBase {
    public boolean a;
    public final /* synthetic */ efb b;

    public dfb(efb efbVar, SurfaceView surfaceView, iu5 iu5Var) {
        this.b = efbVar;
        if (efbVar.a) {
            with(surfaceView);
        } else {
            with(iu5Var);
        }
    }

    @Override // org.telegram.messenger.video.VideoPlayerHolderBase
    public final boolean needRepeat() {
        return this.b.p1;
    }

    @Override // org.telegram.messenger.video.VideoPlayerHolderBase
    public final void onRenderedFirstFrame() {
        efb efbVar = this.b;
        y40 y40Var = efbVar.J0;
        if (y40Var != null) {
            y40Var.a = true;
            this.firstFrameRendered = true;
            y40Var.m();
            if (!this.paused || efbVar.G0 == null) {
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
                pm.h3(new Runnable(this) { // from class: cfb
                    public final /* synthetic */ dfb b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        dfb dfbVar = this.b;
                        switch (b2) {
                            case 0:
                                xb8 x = dfbVar.b.x();
                                if (x != null) {
                                    wb8 wb8Var = x.s1;
                                    if (wb8Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(x.getCurrentPeer());
                                        sb.append(" storyId=");
                                        c50.q(wb8Var.a.id, sb);
                                        break;
                                    }
                                }
                                break;
                            default:
                                xb8 x2 = dfbVar.b.x();
                                if (x2 != null) {
                                    wb8 wb8Var2 = x2.s1;
                                    if (wb8Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(x2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        c50.q(wb8Var2.a.id, sb2);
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
                pm.h3(new Runnable(this) { // from class: cfb
                    public final /* synthetic */ dfb b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b2;
                        dfb dfbVar = this.b;
                        switch (b22) {
                            case 0:
                                xb8 x = dfbVar.b.x();
                                if (x != null) {
                                    wb8 wb8Var = x.s1;
                                    if (wb8Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(x.getCurrentPeer());
                                        sb.append(" storyId=");
                                        c50.q(wb8Var.a.id, sb);
                                        break;
                                    }
                                }
                                break;
                            default:
                                xb8 x2 = dfbVar.b.x();
                                if (x2 != null) {
                                    wb8 wb8Var2 = x2.s1;
                                    if (wb8Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(x2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        c50.q(wb8Var2.a.id, sb2);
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
