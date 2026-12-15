// default package

import android.os.SystemClock;
import android.view.ViewGroup;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class bb1 implements VideoSink {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ViewGroup b;

    public /* synthetic */ bb1(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.b = viewGroup;
    }

    @Override // org.webrtc.VideoSink
    public final void onFrame(VideoFrame videoFrame) {
        switch (this.a) {
            case 0:
                boolean z = SystemClock.elapsedRealtime() - ((cb1) this.b).r > 1000;
                ((cb1) this.b).r = SystemClock.elapsedRealtime();
                ((cb1) this.b).s = videoFrame.getRotatedWidth();
                ((cb1) this.b).w = videoFrame.getRotatedHeight();
                ((cb1) this.b).b.d.onFrame(videoFrame);
                if (z && !((cb1) this.b).x) {
                    ((cb1) this.b).x = true;
                    bm.f3(((cb1) this.b).y);
                    break;
                }
                break;
            default:
                ((oh5) this.b).s = SystemClock.elapsedRealtime();
                ((oh5) this.b).w = videoFrame.getRotatedWidth();
                ((oh5) this.b).x = videoFrame.getRotatedHeight();
                vwc vwcVar = ((oh5) this.b).c;
                if (vwcVar != null) {
                    vwcVar.d.onFrame(videoFrame);
                    break;
                }
                break;
        }
    }
}
