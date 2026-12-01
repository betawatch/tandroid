// default package

import android.os.SystemClock;
import android.view.ViewGroup;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class ba1 implements VideoSink {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ViewGroup b;

    public /* synthetic */ ba1(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.b = viewGroup;
    }

    @Override // org.webrtc.VideoSink
    public final void onFrame(VideoFrame videoFrame) {
        switch (this.a) {
            case 0:
                boolean z = SystemClock.elapsedRealtime() - ((ca1) this.b).r > 1000;
                ((ca1) this.b).r = SystemClock.elapsedRealtime();
                ((ca1) this.b).s = videoFrame.getRotatedWidth();
                ((ca1) this.b).w = videoFrame.getRotatedHeight();
                ((ca1) this.b).b.d.onFrame(videoFrame);
                if (z && !((ca1) this.b).x) {
                    ((ca1) this.b).x = true;
                    gl.d3(((ca1) this.b).y);
                    break;
                }
                break;
            default:
                ((be5) this.b).s = SystemClock.elapsedRealtime();
                ((be5) this.b).w = videoFrame.getRotatedWidth();
                ((be5) this.b).x = videoFrame.getRotatedHeight();
                prc prcVar = ((be5) this.b).c;
                if (prcVar != null) {
                    prcVar.d.onFrame(videoFrame);
                    break;
                }
                break;
        }
    }
}
