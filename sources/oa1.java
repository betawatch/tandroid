// default package

import android.os.SystemClock;
import android.view.ViewGroup;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class oa1 implements VideoSink {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ViewGroup b;

    public /* synthetic */ oa1(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.b = viewGroup;
    }

    @Override // org.webrtc.VideoSink
    public final void onFrame(VideoFrame videoFrame) {
        switch (this.a) {
            case 0:
                boolean z = SystemClock.elapsedRealtime() - ((pa1) this.b).r > 1000;
                ((pa1) this.b).r = SystemClock.elapsedRealtime();
                ((pa1) this.b).s = videoFrame.getRotatedWidth();
                ((pa1) this.b).w = videoFrame.getRotatedHeight();
                ((pa1) this.b).b.d.onFrame(videoFrame);
                if (z && !((pa1) this.b).x) {
                    ((pa1) this.b).x = true;
                    pl.e3(((pa1) this.b).y);
                    break;
                }
                break;
            default:
                ((ef5) this.b).s = SystemClock.elapsedRealtime();
                ((ef5) this.b).w = videoFrame.getRotatedWidth();
                ((ef5) this.b).x = videoFrame.getRotatedHeight();
                ztc ztcVar = ((ef5) this.b).c;
                if (ztcVar != null) {
                    ztcVar.d.onFrame(videoFrame);
                    break;
                }
                break;
        }
    }
}
