// default package

import android.os.SystemClock;
import android.view.ViewGroup;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class pa1 implements VideoSink {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ViewGroup b;

    public /* synthetic */ pa1(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.b = viewGroup;
    }

    @Override // org.webrtc.VideoSink
    public final void onFrame(VideoFrame videoFrame) {
        switch (this.a) {
            case 0:
                boolean z = SystemClock.elapsedRealtime() - ((qa1) this.b).r > 1000;
                ((qa1) this.b).r = SystemClock.elapsedRealtime();
                ((qa1) this.b).s = videoFrame.getRotatedWidth();
                ((qa1) this.b).w = videoFrame.getRotatedHeight();
                ((qa1) this.b).b.d.onFrame(videoFrame);
                if (z && !((qa1) this.b).x) {
                    ((qa1) this.b).x = true;
                    pm.h3(((qa1) this.b).y);
                    break;
                }
                break;
            default:
                ((ef5) this.b).s = SystemClock.elapsedRealtime();
                ((ef5) this.b).w = videoFrame.getRotatedWidth();
                ((ef5) this.b).x = videoFrame.getRotatedHeight();
                hvf hvfVar = ((ef5) this.b).c;
                if (hvfVar != null) {
                    hvfVar.d.onFrame(videoFrame);
                    break;
                }
                break;
        }
    }
}
