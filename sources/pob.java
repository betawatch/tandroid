// default package

import android.view.SurfaceView;
import org.telegram.messenger.video.VideoPlayerHolderBase;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class pob extends VideoPlayerHolderBase {
    public boolean a;
    public final /* synthetic */ qob b;

    public pob(qob qobVar, SurfaceView surfaceView, iob iobVar) {
        this.b = qobVar;
        if (qobVar.a) {
            with(surfaceView);
        } else {
            with(iobVar);
        }
    }

    @Override // org.telegram.messenger.video.VideoPlayerHolderBase
    public final boolean needRepeat() {
        return this.b.m1;
    }

    @Override // org.telegram.messenger.video.VideoPlayerHolderBase
    public final void onRenderedFirstFrame() {
        qob qobVar = this.b;
        k40 k40Var = qobVar.G0;
        if (k40Var != null) {
            k40Var.a = true;
            this.firstFrameRendered = true;
            k40Var.m();
            if (!this.paused || qobVar.D0 == null) {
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
                bm.g3(new Runnable(this) { // from class: oob
                    public final /* synthetic */ pob b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        pob pobVar = this.b;
                        switch (b2) {
                            case 0:
                                vg8 x = pobVar.b.x();
                                if (x != null) {
                                    ug8 ug8Var = x.p1;
                                    if (ug8Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(x.getCurrentPeer());
                                        sb.append(" storyId=");
                                        o40.q(ug8Var.a.id, sb);
                                        break;
                                    }
                                }
                                break;
                            default:
                                vg8 x2 = pobVar.b.x();
                                if (x2 != null) {
                                    ug8 ug8Var2 = x2.p1;
                                    if (ug8Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(x2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        o40.q(ug8Var2.a.id, sb2);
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
                bm.g3(new Runnable(this) { // from class: oob
                    public final /* synthetic */ pob b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b2;
                        pob pobVar = this.b;
                        switch (b22) {
                            case 0:
                                vg8 x = pobVar.b.x();
                                if (x != null) {
                                    ug8 ug8Var = x.p1;
                                    if (ug8Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(x.getCurrentPeer());
                                        sb.append(" storyId=");
                                        o40.q(ug8Var.a.id, sb);
                                        break;
                                    }
                                }
                                break;
                            default:
                                vg8 x2 = pobVar.b.x();
                                if (x2 != null) {
                                    ug8 ug8Var2 = x2.p1;
                                    if (ug8Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(x2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        o40.q(ug8Var2.a.id, sb2);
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
