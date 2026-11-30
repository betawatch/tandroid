// default package

import android.os.SystemClock;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class pt9 implements VideoSink {
    public volatile mg8 a;
    public volatile zoc b;
    public volatile int c;
    public volatile int d;
    public volatile long e;
    public final d89 f = new d89(this, 23);
    public final /* synthetic */ st9 h;

    public pt9(st9 st9Var) {
        this.h = st9Var;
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
            gl.d3(this.f);
        }
        mg8 mg8Var = this.a;
        zoc zocVar = this.b;
        if (mg8Var != null) {
            mg8Var.onFrame(videoFrame);
        }
        if (zocVar != null) {
            zocVar.onFrame(videoFrame);
        }
    }
}
