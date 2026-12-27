// default package

import android.os.SystemClock;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class a8a implements VideoSink {
    public volatile fu8 a;
    public volatile hre b;
    public volatile int c;
    public volatile int d;
    public volatile long e;
    public final bx9 f = new bx9(this, 15);
    public final /* synthetic */ d8a h;

    public a8a(d8a d8aVar) {
        this.h = d8aVar;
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
            an.h3(this.f);
        }
        fu8 fu8Var = this.a;
        hre hreVar = this.b;
        if (fu8Var != null) {
            fu8Var.onFrame(videoFrame);
        }
        if (hreVar != null) {
            hreVar.onFrame(videoFrame);
        }
    }
}
