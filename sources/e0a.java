// default package

import android.os.SystemClock;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class e0a implements VideoSink {
    public volatile fn8 a;
    public volatile swc b;
    public volatile int c;
    public volatile int d;
    public volatile long e;
    public final jv9 f = new jv9(this, 8);
    public final /* synthetic */ h0a h;

    public e0a(h0a h0aVar) {
        this.h = h0aVar;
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
            bm.f3(this.f);
        }
        fn8 fn8Var = this.a;
        swc swcVar = this.b;
        if (fn8Var != null) {
            fn8Var.onFrame(videoFrame);
        }
        if (swcVar != null) {
            swcVar.onFrame(videoFrame);
        }
    }
}
