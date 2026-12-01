// default package

import android.view.SurfaceView;
import org.telegram.messenger.video.VideoPlayerHolderBase;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class mhb extends VideoPlayerHolderBase {
    public boolean a;
    public final /* synthetic */ nhb b;

    public mhb(nhb nhbVar, SurfaceView surfaceView, fhb fhbVar) {
        this.b = nhbVar;
        if (nhbVar.a) {
            with(surfaceView);
        } else {
            with(fhbVar);
        }
    }

    @Override // org.telegram.messenger.video.VideoPlayerHolderBase
    public final boolean needRepeat() {
        return this.b.m1;
    }

    @Override // org.telegram.messenger.video.VideoPlayerHolderBase
    public final void onRenderedFirstFrame() {
        nhb nhbVar = this.b;
        m30 m30Var = nhbVar.G0;
        if (m30Var != null) {
            m30Var.a = true;
            this.firstFrameRendered = true;
            m30Var.m();
            if (!this.paused || nhbVar.D0 == null) {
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
                gl.d3(new Runnable(this) { // from class: lhb
                    public final /* synthetic */ mhb b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        mhb mhbVar = this.b;
                        switch (b2) {
                            case 0:
                                xa8 w = mhbVar.b.w();
                                if (w != null) {
                                    wa8 wa8Var = w.E1;
                                    if (wa8Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(w.getCurrentPeer());
                                        sb.append(" storyId=");
                                        m00.q(wa8Var.a.id, sb);
                                        break;
                                    }
                                }
                                break;
                            default:
                                xa8 w2 = mhbVar.b.w();
                                if (w2 != null) {
                                    wa8 wa8Var2 = w2.E1;
                                    if (wa8Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(w2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        m00.q(wa8Var2.a.id, sb2);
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
                gl.d3(new Runnable(this) { // from class: lhb
                    public final /* synthetic */ mhb b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b2;
                        mhb mhbVar = this.b;
                        switch (b22) {
                            case 0:
                                xa8 w = mhbVar.b.w();
                                if (w != null) {
                                    wa8 wa8Var = w.E1;
                                    if (wa8Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(w.getCurrentPeer());
                                        sb.append(" storyId=");
                                        m00.q(wa8Var.a.id, sb);
                                        break;
                                    }
                                }
                                break;
                            default:
                                xa8 w2 = mhbVar.b.w();
                                if (w2 != null) {
                                    wa8 wa8Var2 = w2.E1;
                                    if (wa8Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(w2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        m00.q(wa8Var2.a.id, sb2);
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
