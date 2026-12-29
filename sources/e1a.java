// default package

import android.os.SystemClock;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class e1a implements VideoSink {
    public volatile no8 a;
    public volatile dnf b;
    public volatile int c;
    public volatile int d;
    public volatile long e;
    public final um9 f = new um9(this, 20);
    public final /* synthetic */ h1a h;

    public e1a(h1a h1aVar) {
        this.h = h1aVar;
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
        no8 no8Var = this.a;
        dnf dnfVar = this.b;
        if (no8Var != null) {
            no8Var.onFrame(videoFrame);
        }
        if (dnfVar != null) {
            dnfVar.onFrame(videoFrame);
        }
    }
}
