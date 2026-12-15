// default package

import android.os.SystemClock;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class a0a implements VideoSink {
    public volatile bn8 a;
    public volatile hwc b;
    public volatile int c;
    public volatile int d;
    public volatile long e;
    public final fv9 f = new fv9(this, 8);
    public final /* synthetic */ d0a h;

    public a0a(d0a d0aVar) {
        this.h = d0aVar;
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
        bn8 bn8Var = this.a;
        hwc hwcVar = this.b;
        if (bn8Var != null) {
            bn8Var.onFrame(videoFrame);
        }
        if (hwcVar != null) {
            hwcVar.onFrame(videoFrame);
        }
    }
}
