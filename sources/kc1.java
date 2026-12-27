// default package

import android.os.SystemClock;
import android.view.ViewGroup;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class kc1 implements VideoSink {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ViewGroup b;

    public /* synthetic */ kc1(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.b = viewGroup;
    }

    @Override // org.webrtc.VideoSink
    public final void onFrame(VideoFrame videoFrame) {
        switch (this.a) {
            case 0:
                boolean z = SystemClock.elapsedRealtime() - ((lc1) this.b).r > 1000;
                ((lc1) this.b).r = SystemClock.elapsedRealtime();
                ((lc1) this.b).s = videoFrame.getRotatedWidth();
                ((lc1) this.b).w = videoFrame.getRotatedHeight();
                ((lc1) this.b).b.d.onFrame(videoFrame);
                if (z && !((lc1) this.b).x) {
                    ((lc1) this.b).x = true;
                    an.h3(((lc1) this.b).y);
                    break;
                }
                break;
            default:
                ((dn5) this.b).s = SystemClock.elapsedRealtime();
                ((dn5) this.b).w = videoFrame.getRotatedWidth();
                ((dn5) this.b).x = videoFrame.getRotatedHeight();
                ire ireVar = ((dn5) this.b).c;
                if (ireVar != null) {
                    ireVar.d.onFrame(videoFrame);
                    break;
                }
                break;
        }
    }
}
