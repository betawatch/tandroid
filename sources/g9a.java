// default package

import android.os.SystemClock;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class g9a implements VideoSink {
    public volatile jv8 a;
    public volatile p9d b;
    public volatile int c;
    public volatile int d;
    public volatile long e;
    public final hy9 f = new hy9(this, 15);
    public final /* synthetic */ j9a h;

    public g9a(j9a j9aVar) {
        this.h = j9aVar;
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
            cn.g3(this.f);
        }
        jv8 jv8Var = this.a;
        p9d p9dVar = this.b;
        if (jv8Var != null) {
            jv8Var.onFrame(videoFrame);
        }
        if (p9dVar != null) {
            p9dVar.onFrame(videoFrame);
        }
    }
}
