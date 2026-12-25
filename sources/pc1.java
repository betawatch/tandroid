// default package

import android.os.SystemClock;
import android.view.ViewGroup;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class pc1 implements VideoSink {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ViewGroup b;

    public /* synthetic */ pc1(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.b = viewGroup;
    }

    @Override // org.webrtc.VideoSink
    public final void onFrame(VideoFrame videoFrame) {
        switch (this.a) {
            case 0:
                boolean z = SystemClock.elapsedRealtime() - ((qc1) this.b).r > 1000;
                ((qc1) this.b).r = SystemClock.elapsedRealtime();
                ((qc1) this.b).s = videoFrame.getRotatedWidth();
                ((qc1) this.b).w = videoFrame.getRotatedHeight();
                ((qc1) this.b).b.d.onFrame(videoFrame);
                if (z && !((qc1) this.b).x) {
                    ((qc1) this.b).x = true;
                    cn.g3(((qc1) this.b).y);
                    break;
                }
                break;
            default:
                ((kn5) this.b).s = SystemClock.elapsedRealtime();
                ((kn5) this.b).w = videoFrame.getRotatedWidth();
                ((kn5) this.b).x = videoFrame.getRotatedHeight();
                f8d f8dVar = ((kn5) this.b).c;
                if (f8dVar != null) {
                    f8dVar.d.onFrame(videoFrame);
                    break;
                }
                break;
        }
    }
}
