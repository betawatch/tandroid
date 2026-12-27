// default package

import android.os.SystemClock;
import android.view.ViewGroup;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class lc1 implements VideoSink {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ViewGroup b;

    public /* synthetic */ lc1(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.b = viewGroup;
    }

    @Override // org.webrtc.VideoSink
    public final void onFrame(VideoFrame videoFrame) {
        switch (this.a) {
            case 0:
                boolean z = SystemClock.elapsedRealtime() - ((mc1) this.b).r > 1000;
                ((mc1) this.b).r = SystemClock.elapsedRealtime();
                ((mc1) this.b).s = videoFrame.getRotatedWidth();
                ((mc1) this.b).w = videoFrame.getRotatedHeight();
                ((mc1) this.b).b.d.onFrame(videoFrame);
                if (z && !((mc1) this.b).x) {
                    ((mc1) this.b).x = true;
                    an.h3(((mc1) this.b).y);
                    break;
                }
                break;
            default:
                ((fn5) this.b).s = SystemClock.elapsedRealtime();
                ((fn5) this.b).w = videoFrame.getRotatedWidth();
                ((fn5) this.b).x = videoFrame.getRotatedHeight();
                xse xseVar = ((fn5) this.b).c;
                if (xseVar != null) {
                    xseVar.d.onFrame(videoFrame);
                    break;
                }
                break;
        }
    }
}
