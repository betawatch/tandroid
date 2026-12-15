// default package

import android.os.SystemClock;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class d0a implements VideoSink {
    public volatile en8 a;
    public volatile pwc b;
    public volatile int c;
    public volatile int d;
    public volatile long e;
    public final iv9 f = new iv9(this, 8);
    public final /* synthetic */ g0a h;

    public d0a(g0a g0aVar) {
        this.h = g0aVar;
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
        en8 en8Var = this.a;
        pwc pwcVar = this.b;
        if (en8Var != null) {
            en8Var.onFrame(videoFrame);
        }
        if (pwcVar != null) {
            pwcVar.onFrame(videoFrame);
        }
    }
}
