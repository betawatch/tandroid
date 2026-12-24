// default package

import android.os.SystemClock;
import android.view.ViewGroup;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class rc1 implements VideoSink {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ViewGroup b;

    public /* synthetic */ rc1(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.b = viewGroup;
    }

    @Override // org.webrtc.VideoSink
    public final void onFrame(VideoFrame videoFrame) {
        switch (this.a) {
            case 0:
                boolean z = SystemClock.elapsedRealtime() - ((sc1) this.b).r > 1000;
                ((sc1) this.b).r = SystemClock.elapsedRealtime();
                ((sc1) this.b).s = videoFrame.getRotatedWidth();
                ((sc1) this.b).w = videoFrame.getRotatedHeight();
                ((sc1) this.b).b.d.onFrame(videoFrame);
                if (z && !((sc1) this.b).x) {
                    ((sc1) this.b).x = true;
                    cn.g3(((sc1) this.b).y);
                    break;
                }
                break;
            default:
                ((on5) this.b).s = SystemClock.elapsedRealtime();
                ((on5) this.b).w = videoFrame.getRotatedWidth();
                ((on5) this.b).x = videoFrame.getRotatedHeight();
                r9d r9dVar = ((on5) this.b).c;
                if (r9dVar != null) {
                    r9dVar.d.onFrame(videoFrame);
                    break;
                }
                break;
        }
    }
}
