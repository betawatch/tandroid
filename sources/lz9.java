// default package

import android.os.SystemClock;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class lz9 implements VideoSink {
    public volatile vm8 a;
    public volatile ijf b;
    public volatile int c;
    public volatile int d;
    public volatile long e;
    public final vm9 f = new vm9(this, 18);
    public final /* synthetic */ oz9 h;

    public lz9(oz9 oz9Var) {
        this.h = oz9Var;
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
            nm.h3(this.f);
        }
        vm8 vm8Var = this.a;
        ijf ijfVar = this.b;
        if (vm8Var != null) {
            vm8Var.onFrame(videoFrame);
        }
        if (ijfVar != null) {
            ijfVar.onFrame(videoFrame);
        }
    }
}
