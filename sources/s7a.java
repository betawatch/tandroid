// default package

import android.os.SystemClock;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class s7a implements VideoSink {
    public volatile xt8 a;
    public volatile d7d b;
    public volatile int c;
    public volatile int d;
    public volatile long e;
    public final w0a f = new w0a(this, 10);
    public final /* synthetic */ v7a h;

    public s7a(v7a v7aVar) {
        this.h = v7aVar;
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
            cm.f3(this.f);
        }
        xt8 xt8Var = this.a;
        d7d d7dVar = this.b;
        if (xt8Var != null) {
            xt8Var.onFrame(videoFrame);
        }
        if (d7dVar != null) {
            d7dVar.onFrame(videoFrame);
        }
    }
}
