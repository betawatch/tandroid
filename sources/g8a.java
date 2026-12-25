// default package

import android.os.SystemClock;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class g8a implements VideoSink {
    public volatile ju8 a;
    public volatile d8d b;
    public volatile int c;
    public volatile int d;
    public volatile long e;
    public final ov9 f = new ov9(this, 17);
    public final /* synthetic */ j8a h;

    public g8a(j8a j8aVar) {
        this.h = j8aVar;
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
        ju8 ju8Var = this.a;
        d8d d8dVar = this.b;
        if (ju8Var != null) {
            ju8Var.onFrame(videoFrame);
        }
        if (d8dVar != null) {
            d8dVar.onFrame(videoFrame);
        }
    }
}
