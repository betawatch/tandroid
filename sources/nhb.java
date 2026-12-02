// default package

import android.view.SurfaceView;
import org.telegram.messenger.video.VideoPlayerHolderBase;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class nhb extends VideoPlayerHolderBase {
    public boolean a;
    public final /* synthetic */ ohb b;

    public nhb(ohb ohbVar, SurfaceView surfaceView, ghb ghbVar) {
        this.b = ohbVar;
        if (ohbVar.a) {
            with(surfaceView);
        } else {
            with(ghbVar);
        }
    }

    @Override // org.telegram.messenger.video.VideoPlayerHolderBase
    public final boolean needRepeat() {
        return this.b.m1;
    }

    @Override // org.telegram.messenger.video.VideoPlayerHolderBase
    public final void onRenderedFirstFrame() {
        ohb ohbVar = this.b;
        m30 m30Var = ohbVar.G0;
        if (m30Var != null) {
            m30Var.a = true;
            this.firstFrameRendered = true;
            m30Var.m();
            if (!this.paused || ohbVar.D0 == null) {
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
                gl.d3(new Runnable(this) { // from class: mhb
                    public final /* synthetic */ nhb b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        nhb nhbVar = this.b;
                        switch (b2) {
                            case 0:
                                ya8 w = nhbVar.b.w();
                                if (w != null) {
                                    xa8 xa8Var = w.E1;
                                    if (xa8Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(w.getCurrentPeer());
                                        sb.append(" storyId=");
                                        m00.q(xa8Var.a.id, sb);
                                        break;
                                    }
                                }
                                break;
                            default:
                                ya8 w2 = nhbVar.b.w();
                                if (w2 != null) {
                                    xa8 xa8Var2 = w2.E1;
                                    if (xa8Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(w2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        m00.q(xa8Var2.a.id, sb2);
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
                gl.d3(new Runnable(this) { // from class: mhb
                    public final /* synthetic */ nhb b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b2;
                        nhb nhbVar = this.b;
                        switch (b22) {
                            case 0:
                                ya8 w = nhbVar.b.w();
                                if (w != null) {
                                    xa8 xa8Var = w.E1;
                                    if (xa8Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(w.getCurrentPeer());
                                        sb.append(" storyId=");
                                        m00.q(xa8Var.a.id, sb);
                                        break;
                                    }
                                }
                                break;
                            default:
                                ya8 w2 = nhbVar.b.w();
                                if (w2 != null) {
                                    xa8 xa8Var2 = w2.E1;
                                    if (xa8Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(w2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        m00.q(xa8Var2.a.id, sb2);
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
