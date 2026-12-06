// default package

import android.os.SystemClock;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class jy9 implements VideoSink {
    public volatile el8 a;
    public volatile fuc b;
    public volatile int c;
    public volatile int d;
    public volatile long e;
    public final lx9 f = new lx9(this, 1);
    public final /* synthetic */ my9 h;

    public jy9(my9 my9Var) {
        this.h = my9Var;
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
            ul.e3(this.f);
        }
        el8 el8Var = this.a;
        fuc fucVar = this.b;
        if (el8Var != null) {
            el8Var.onFrame(videoFrame);
        }
        if (fucVar != null) {
            fucVar.onFrame(videoFrame);
        }
    }
}
