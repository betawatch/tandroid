// default package

import android.os.SystemClock;
import android.view.ViewGroup;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
                ((we5) this.b).s = SystemClock.elapsedRealtime();
                ((we5) this.b).w = videoFrame.getRotatedWidth();
                ((we5) this.b).x = videoFrame.getRotatedHeight();
                ksc kscVar = ((we5) this.b).c;
                if (kscVar != null) {
                    kscVar.d.onFrame(videoFrame);
                    break;
                }
                break;
        }
    }
}
