// default package

import android.os.SystemClock;
import android.view.ViewGroup;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
                ((jh5) this.b).s = SystemClock.elapsedRealtime();
                ((jh5) this.b).w = videoFrame.getRotatedWidth();
                ((jh5) this.b).x = videoFrame.getRotatedHeight();
                iwc iwcVar = ((jh5) this.b).c;
                if (iwcVar != null) {
                    iwcVar.d.onFrame(videoFrame);
                    break;
                }
                break;
        }
    }
}
