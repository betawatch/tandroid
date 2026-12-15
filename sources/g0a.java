// default package

import android.os.SystemClock;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class g0a implements VideoSink {
    public volatile hn8 a;
    public volatile uwc b;
    public volatile int c;
    public volatile int d;
    public volatile long e;
    public final du9 f = new du9(this, 9);
    public final /* synthetic */ j0a h;

    public g0a(j0a j0aVar) {
        this.h = j0aVar;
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
        hn8 hn8Var = this.a;
        uwc uwcVar = this.b;
        if (hn8Var != null) {
            hn8Var.onFrame(videoFrame);
        }
        if (uwcVar != null) {
            uwcVar.onFrame(videoFrame);
        }
    }
}
