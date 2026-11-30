// default package

import android.view.SurfaceView;
import org.telegram.messenger.video.VideoPlayerHolderBase;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class bfb extends VideoPlayerHolderBase {
    public boolean a;
    public final /* synthetic */ cfb b;

    public bfb(cfb cfbVar, SurfaceView surfaceView, ueb uebVar) {
        this.b = cfbVar;
        if (cfbVar.a) {
            with(surfaceView);
        } else {
            with(uebVar);
        }
    }

    @Override // org.telegram.messenger.video.VideoPlayerHolderBase
    public final boolean needRepeat() {
        return this.b.m1;
    }

    @Override // org.telegram.messenger.video.VideoPlayerHolderBase
    public final void onRenderedFirstFrame() {
        cfb cfbVar = this.b;
        c30 c30Var = cfbVar.G0;
        if (c30Var != null) {
            c30Var.a = true;
            this.firstFrameRendered = true;
            c30Var.m();
            if (!this.paused || cfbVar.D0 == null) {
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
                gl.d3(new Runnable(this) { // from class: afb
                    public final /* synthetic */ bfb b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        bfb bfbVar = this.b;
                        switch (b2) {
                            case 0:
                                m88 w = bfbVar.b.w();
                                if (w != null) {
                                    l88 l88Var = w.y1;
                                    if (l88Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(w.getCurrentPeer());
                                        sb.append(" storyId=");
                                        b00.q(l88Var.a.id, sb);
                                        break;
                                    }
                                }
                                break;
                            default:
                                m88 w2 = bfbVar.b.w();
                                if (w2 != null) {
                                    l88 l88Var2 = w2.y1;
                                    if (l88Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(w2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        b00.q(l88Var2.a.id, sb2);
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
                gl.d3(new Runnable(this) { // from class: afb
                    public final /* synthetic */ bfb b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b2;
                        bfb bfbVar = this.b;
                        switch (b22) {
                            case 0:
                                m88 w = bfbVar.b.w();
                                if (w != null) {
                                    l88 l88Var = w.y1;
                                    if (l88Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(w.getCurrentPeer());
                                        sb.append(" storyId=");
                                        b00.q(l88Var.a.id, sb);
                                        break;
                                    }
                                }
                                break;
                            default:
                                m88 w2 = bfbVar.b.w();
                                if (w2 != null) {
                                    l88 l88Var2 = w2.y1;
                                    if (l88Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(w2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        b00.q(l88Var2.a.id, sb2);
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
