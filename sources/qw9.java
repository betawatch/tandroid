// default package

import android.os.SystemClock;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class qw9 implements VideoSink {
    public volatile pj8 a;
    public volatile jsc b;
    public volatile int c;
    public volatile int d;
    public volatile long e;
    public final ua9 f = new ua9(this, 26);
    public final /* synthetic */ tw9 h;

    public qw9(tw9 tw9Var) {
        this.h = tw9Var;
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
            ol.d3(this.f);
        }
        pj8 pj8Var = this.a;
        jsc jscVar = this.b;
        if (pj8Var != null) {
            pj8Var.onFrame(videoFrame);
        }
        if (jscVar != null) {
            jscVar.onFrame(videoFrame);
        }
    }
}
