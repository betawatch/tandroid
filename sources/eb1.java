// default package

import android.os.SystemClock;
import android.view.ViewGroup;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class eb1 implements VideoSink {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ViewGroup b;

    public /* synthetic */ eb1(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.b = viewGroup;
    }

    @Override // org.webrtc.VideoSink
    public final void onFrame(VideoFrame videoFrame) {
        switch (this.a) {
            case 0:
                boolean z = SystemClock.elapsedRealtime() - ((fb1) this.b).r > 1000;
                ((fb1) this.b).r = SystemClock.elapsedRealtime();
                ((fb1) this.b).s = videoFrame.getRotatedWidth();
                ((fb1) this.b).w = videoFrame.getRotatedHeight();
                ((fb1) this.b).b.d.onFrame(videoFrame);
                if (z && !((fb1) this.b).x) {
                    ((fb1) this.b).x = true;
                    nm.h3(((fb1) this.b).y);
                    break;
                }
                break;
            default:
                ((bi5) this.b).s = SystemClock.elapsedRealtime();
                ((bi5) this.b).w = videoFrame.getRotatedWidth();
                ((bi5) this.b).x = videoFrame.getRotatedHeight();
                enf enfVar = ((bi5) this.b).c;
                if (enfVar != null) {
                    enfVar.d.onFrame(videoFrame);
                    break;
                }
                break;
        }
    }
}
