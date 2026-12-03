// default package

import android.os.SystemClock;
import android.view.ViewGroup;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class na1 implements VideoSink {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ViewGroup b;

    public /* synthetic */ na1(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.b = viewGroup;
    }

    @Override // org.webrtc.VideoSink
    public final void onFrame(VideoFrame videoFrame) {
        switch (this.a) {
            case 0:
                boolean z = SystemClock.elapsedRealtime() - ((oa1) this.b).r > 1000;
                ((oa1) this.b).r = SystemClock.elapsedRealtime();
                ((oa1) this.b).s = videoFrame.getRotatedWidth();
                ((oa1) this.b).w = videoFrame.getRotatedHeight();
                ((oa1) this.b).b.d.onFrame(videoFrame);
                if (z && !((oa1) this.b).x) {
                    ((oa1) this.b).x = true;
                    ol.d3(((oa1) this.b).y);
                    break;
                }
                break;
            default:
                ((ve5) this.b).s = SystemClock.elapsedRealtime();
                ((ve5) this.b).w = videoFrame.getRotatedWidth();
                ((ve5) this.b).x = videoFrame.getRotatedHeight();
                jsc jscVar = ((ve5) this.b).c;
                if (jscVar != null) {
                    jscVar.d.onFrame(videoFrame);
                    break;
                }
                break;
        }
    }
}
