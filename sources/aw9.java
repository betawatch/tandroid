// default package

import android.os.SystemClock;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class aw9 implements VideoSink {
    public volatile zi8 a;
    public volatile orc b;
    public volatile int c;
    public volatile int d;
    public volatile long e;
    public final v89 f = new v89(this, 27);
    public final /* synthetic */ dw9 h;

    public aw9(dw9 dw9Var) {
        this.h = dw9Var;
    }

    public final boolean a(long j) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        return this.e < j ? elapsedRealtime - j < 700 : elapsedRealtime - this.e < 5000;
    }

    @Override // org.webrtc.VideoSink
    public final void onFrame(VideoFrame videoFrame) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = elapsedRealtime - this.e > 5000;
        this.e = elapsedRealtime;
        int rotatedWidth = videoFrame.getRotatedWidth();
        int rotatedHeight = videoFrame.getRotatedHeight();
        if (rotatedWidth != this.c || rotatedHeight != this.d || z) {
            this.c = rotatedWidth;
            this.d = rotatedHeight;
            gl.d3(this.f);
        }
        zi8 zi8Var = this.a;
        orc orcVar = this.b;
        if (zi8Var != null) {
            zi8Var.onFrame(videoFrame);
        }
        if (orcVar != null) {
            orcVar.onFrame(videoFrame);
        }
    }
}
