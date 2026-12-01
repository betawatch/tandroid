// default package

import android.os.SystemClock;
import android.view.ViewGroup;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ba1 implements VideoSink {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ViewGroup b;

    public /* synthetic */ ba1(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.b = viewGroup;
    }

    @Override // org.webrtc.VideoSink
    public final void onFrame(VideoFrame videoFrame) {
        switch (this.a) {
            case 0:
                boolean z = SystemClock.elapsedRealtime() - ((ca1) this.b).r > 1000;
                ((ca1) this.b).r = SystemClock.elapsedRealtime();
                ((ca1) this.b).s = videoFrame.getRotatedWidth();
                ((ca1) this.b).w = videoFrame.getRotatedHeight();
                ((ca1) this.b).b.d.onFrame(videoFrame);
                if (z && !((ca1) this.b).x) {
                    ((ca1) this.b).x = true;
                    gl.d3(((ca1) this.b).y);
                    break;
                }
                break;
            default:
                ((ce5) this.b).s = SystemClock.elapsedRealtime();
                ((ce5) this.b).w = videoFrame.getRotatedWidth();
                ((ce5) this.b).x = videoFrame.getRotatedHeight();
                nrc nrcVar = ((ce5) this.b).c;
                if (nrcVar != null) {
                    nrcVar.d.onFrame(videoFrame);
                    break;
                }
                break;
        }
    }
}
