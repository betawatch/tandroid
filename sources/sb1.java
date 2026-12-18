// default package

import android.os.SystemClock;
import android.view.ViewGroup;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class sb1 implements VideoSink {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ViewGroup b;

    public /* synthetic */ sb1(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.b = viewGroup;
    }

    @Override // org.webrtc.VideoSink
    public final void onFrame(VideoFrame videoFrame) {
        switch (this.a) {
            case 0:
                boolean z = SystemClock.elapsedRealtime() - ((tb1) this.b).r > 1000;
                ((tb1) this.b).r = SystemClock.elapsedRealtime();
                ((tb1) this.b).s = videoFrame.getRotatedWidth();
                ((tb1) this.b).w = videoFrame.getRotatedHeight();
                ((tb1) this.b).b.d.onFrame(videoFrame);
                if (z && !((tb1) this.b).x) {
                    ((tb1) this.b).x = true;
                    cm.f3(((tb1) this.b).y);
                    break;
                }
                break;
            default:
                ((hm5) this.b).s = SystemClock.elapsedRealtime();
                ((hm5) this.b).w = videoFrame.getRotatedWidth();
                ((hm5) this.b).x = videoFrame.getRotatedHeight();
                e7d e7dVar = ((hm5) this.b).c;
                if (e7dVar != null) {
                    e7dVar.d.onFrame(videoFrame);
                    break;
                }
                break;
        }
    }
}
