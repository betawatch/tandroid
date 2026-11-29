// default package

import android.os.SystemClock;
import android.view.ViewGroup;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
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
                    hm.c3(((qa1) this.b).y);
                    break;
                }
                break;
            default:
                ((vc5) this.b).s = SystemClock.elapsedRealtime();
                ((vc5) this.b).w = videoFrame.getRotatedWidth();
                ((vc5) this.b).x = videoFrame.getRotatedHeight();
                kpc kpcVar = ((vc5) this.b).c;
                if (kpcVar != null) {
                    kpcVar.d.onFrame(videoFrame);
                    break;
                }
                break;
        }
    }
}
