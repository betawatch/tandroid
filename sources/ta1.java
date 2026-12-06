// default package

import android.os.SystemClock;
import android.view.ViewGroup;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ta1 implements VideoSink {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ViewGroup b;

    public /* synthetic */ ta1(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.b = viewGroup;
    }

    @Override // org.webrtc.VideoSink
    public final void onFrame(VideoFrame videoFrame) {
        switch (this.a) {
            case 0:
                boolean z = SystemClock.elapsedRealtime() - ((ua1) this.b).r > 1000;
                ((ua1) this.b).r = SystemClock.elapsedRealtime();
                ((ua1) this.b).s = videoFrame.getRotatedWidth();
                ((ua1) this.b).w = videoFrame.getRotatedHeight();
                ((ua1) this.b).b.d.onFrame(videoFrame);
                if (z && !((ua1) this.b).x) {
                    ((ua1) this.b).x = true;
                    ul.e3(((ua1) this.b).y);
                    break;
                }
                break;
            default:
                ((kf5) this.b).s = SystemClock.elapsedRealtime();
                ((kf5) this.b).w = videoFrame.getRotatedWidth();
                ((kf5) this.b).x = videoFrame.getRotatedHeight();
                guc gucVar = ((kf5) this.b).c;
                if (gucVar != null) {
                    gucVar.d.onFrame(videoFrame);
                    break;
                }
                break;
        }
    }
}
