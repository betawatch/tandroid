// default package

import android.os.SystemClock;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class pw9 implements VideoSink {
    public volatile oj8 a;
    public volatile isc b;
    public volatile int c;
    public volatile int d;
    public volatile long e;
    public final ta9 f = new ta9(this, 26);
    public final /* synthetic */ sw9 h;

    public pw9(sw9 sw9Var) {
        this.h = sw9Var;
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
            ol.d3(this.f);
        }
        oj8 oj8Var = this.a;
        isc iscVar = this.b;
        if (oj8Var != null) {
            oj8Var.onFrame(videoFrame);
        }
        if (iscVar != null) {
            iscVar.onFrame(videoFrame);
        }
    }
}
