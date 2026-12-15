// default package

import android.os.SystemClock;
import android.view.ViewGroup;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
                ((lh5) this.b).s = SystemClock.elapsedRealtime();
                ((lh5) this.b).w = videoFrame.getRotatedWidth();
                ((lh5) this.b).x = videoFrame.getRotatedHeight();
                qwc qwcVar = ((lh5) this.b).c;
                if (qwcVar != null) {
                    qwcVar.d.onFrame(videoFrame);
                    break;
                }
                break;
        }
    }
}
