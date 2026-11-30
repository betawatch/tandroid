// default package

import android.view.SurfaceView;
import org.telegram.messenger.video.VideoPlayerHolderBase;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class igb extends VideoPlayerHolderBase {
    public boolean a;
    public final /* synthetic */ jgb b;

    public igb(jgb jgbVar, SurfaceView surfaceView, bgb bgbVar) {
        this.b = jgbVar;
        if (jgbVar.a) {
            with(surfaceView);
        } else {
            with(bgbVar);
        }
    }

    @Override // org.telegram.messenger.video.VideoPlayerHolderBase
    public final boolean needRepeat() {
        return this.b.m1;
    }

    @Override // org.telegram.messenger.video.VideoPlayerHolderBase
    public final void onRenderedFirstFrame() {
        jgb jgbVar = this.b;
        c30 c30Var = jgbVar.G0;
        if (c30Var != null) {
            c30Var.a = true;
            this.firstFrameRendered = true;
            c30Var.m();
            if (!this.paused || jgbVar.D0 == null) {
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
                hl.d3(new Runnable(this) { // from class: hgb
                    public final /* synthetic */ igb b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        igb igbVar = this.b;
                        switch (b2) {
                            case 0:
                                t98 w = igbVar.b.w();
                                if (w != null) {
                                    s98 s98Var = w.E1;
                                    if (s98Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(w.getCurrentPeer());
                                        sb.append(" storyId=");
                                        b00.q(s98Var.a.id, sb);
                                        break;
                                    }
                                }
                                break;
                            default:
                                t98 w2 = igbVar.b.w();
                                if (w2 != null) {
                                    s98 s98Var2 = w2.E1;
                                    if (s98Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(w2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        b00.q(s98Var2.a.id, sb2);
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
                hl.d3(new Runnable(this) { // from class: hgb
                    public final /* synthetic */ igb b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b2;
                        igb igbVar = this.b;
                        switch (b22) {
                            case 0:
                                t98 w = igbVar.b.w();
                                if (w != null) {
                                    s98 s98Var = w.E1;
                                    if (s98Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(w.getCurrentPeer());
                                        sb.append(" storyId=");
                                        b00.q(s98Var.a.id, sb);
                                        break;
                                    }
                                }
                                break;
                            default:
                                t98 w2 = igbVar.b.w();
                                if (w2 != null) {
                                    s98 s98Var2 = w2.E1;
                                    if (s98Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(w2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        b00.q(s98Var2.a.id, sb2);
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
