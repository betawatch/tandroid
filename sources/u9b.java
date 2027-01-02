// default package

import android.view.SurfaceView;
import org.telegram.messenger.video.VideoPlayerHolderBase;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class u9b extends VideoPlayerHolderBase {
    public boolean a;
    public final /* synthetic */ v9b b;

    public u9b(v9b v9bVar, SurfaceView surfaceView, js5 js5Var) {
        this.b = v9bVar;
        if (v9bVar.a) {
            with(surfaceView);
        } else {
            with(js5Var);
        }
    }

    @Override // org.telegram.messenger.video.VideoPlayerHolderBase
    public final boolean needRepeat() {
        return this.b.p1;
    }

    @Override // org.telegram.messenger.video.VideoPlayerHolderBase
    public final void onRenderedFirstFrame() {
        v9b v9bVar = this.b;
        x40 x40Var = v9bVar.J0;
        if (x40Var != null) {
            x40Var.a = true;
            this.firstFrameRendered = true;
            x40Var.m();
            if (!this.paused || v9bVar.G0 == null) {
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
                pm.h3(new Runnable(this) { // from class: t9b
                    public final /* synthetic */ u9b b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        u9b u9bVar = this.b;
                        switch (b2) {
                            case 0:
                                f98 x = u9bVar.b.x();
                                if (x != null) {
                                    e98 e98Var = x.s1;
                                    if (e98Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(x.getCurrentPeer());
                                        sb.append(" storyId=");
                                        b50.q(e98Var.a.id, sb);
                                        break;
                                    }
                                }
                                break;
                            default:
                                f98 x2 = u9bVar.b.x();
                                if (x2 != null) {
                                    e98 e98Var2 = x2.s1;
                                    if (e98Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(x2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        b50.q(e98Var2.a.id, sb2);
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
                pm.h3(new Runnable(this) { // from class: t9b
                    public final /* synthetic */ u9b b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b2;
                        u9b u9bVar = this.b;
                        switch (b22) {
                            case 0:
                                f98 x = u9bVar.b.x();
                                if (x != null) {
                                    e98 e98Var = x.s1;
                                    if (e98Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(x.getCurrentPeer());
                                        sb.append(" storyId=");
                                        b50.q(e98Var.a.id, sb);
                                        break;
                                    }
                                }
                                break;
                            default:
                                f98 x2 = u9bVar.b.x();
                                if (x2 != null) {
                                    e98 e98Var2 = x2.s1;
                                    if (e98Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(x2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        b50.q(e98Var2.a.id, sb2);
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
