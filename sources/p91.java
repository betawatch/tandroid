// default package

import android.os.SystemClock;
import android.view.ViewGroup;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class p91 implements VideoSink {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ViewGroup b;

    public /* synthetic */ p91(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.b = viewGroup;
    }

    @Override // org.webrtc.VideoSink
    public final void onFrame(VideoFrame videoFrame) {
        switch (this.a) {
            case 0:
                boolean z = SystemClock.elapsedRealtime() - ((q91) this.b).r > 1000;
                ((q91) this.b).r = SystemClock.elapsedRealtime();
                ((q91) this.b).s = videoFrame.getRotatedWidth();
                ((q91) this.b).w = videoFrame.getRotatedHeight();
                ((q91) this.b).b.d.onFrame(videoFrame);
                if (z && !((q91) this.b).x) {
                    ((q91) this.b).x = true;
                    gl.d3(((q91) this.b).y);
                    break;
                }
                break;
            default:
                ((zb5) this.b).s = SystemClock.elapsedRealtime();
                ((zb5) this.b).w = videoFrame.getRotatedWidth();
                ((zb5) this.b).x = videoFrame.getRotatedHeight();
                apc apcVar = ((zb5) this.b).c;
                if (apcVar != null) {
                    apcVar.d.onFrame(videoFrame);
                    break;
                }
                break;
        }
    }
}
