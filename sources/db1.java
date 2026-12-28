// default package

import android.os.SystemClock;
import android.view.ViewGroup;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class db1 implements VideoSink {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ViewGroup b;

    public /* synthetic */ db1(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.b = viewGroup;
    }

    @Override // org.webrtc.VideoSink
    public final void onFrame(VideoFrame videoFrame) {
        switch (this.a) {
            case 0:
                boolean z = SystemClock.elapsedRealtime() - ((eb1) this.b).r > 1000;
                ((eb1) this.b).r = SystemClock.elapsedRealtime();
                ((eb1) this.b).s = videoFrame.getRotatedWidth();
                ((eb1) this.b).w = videoFrame.getRotatedHeight();
                ((eb1) this.b).b.d.onFrame(videoFrame);
                if (z && !((eb1) this.b).x) {
                    ((eb1) this.b).x = true;
                    nm.h3(((eb1) this.b).y);
                    break;
                }
                break;
            default:
                ((zh5) this.b).s = SystemClock.elapsedRealtime();
                ((zh5) this.b).w = videoFrame.getRotatedWidth();
                ((zh5) this.b).x = videoFrame.getRotatedHeight();
                jjf jjfVar = ((zh5) this.b).c;
                if (jjfVar != null) {
                    jjfVar.d.onFrame(videoFrame);
                    break;
                }
                break;
        }
    }
}
