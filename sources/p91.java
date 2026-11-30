// default package

import android.os.SystemClock;
import android.view.ViewGroup;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class p91 implements VideoSink {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ViewGroup b;

    public /* synthetic */ p91(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.b = viewGroup;
    }

    @Override // org.webrtc.VideoSink
    public final void onFrame(VideoFrame videoFrame) {
        switch (this.a) {
            case 0:
                boolean z = SystemClock.elapsedRealtime() - ((q91) this.b).r > 1000;
                ((q91) this.b).r = SystemClock.elapsedRealtime();
                ((q91) this.b).s = videoFrame.getRotatedWidth();
                ((q91) this.b).w = videoFrame.getRotatedHeight();
                ((q91) this.b).b.d.onFrame(videoFrame);
                if (z && !((q91) this.b).x) {
                    ((q91) this.b).x = true;
                    hl.d3(((q91) this.b).y);
                    break;
                }
                break;
            default:
                ((dd5) this.b).s = SystemClock.elapsedRealtime();
                ((dd5) this.b).w = videoFrame.getRotatedWidth();
                ((dd5) this.b).x = videoFrame.getRotatedHeight();
                kqc kqcVar = ((dd5) this.b).c;
                if (kqcVar != null) {
                    kqcVar.d.onFrame(videoFrame);
                    break;
                }
                break;
        }
    }
}
