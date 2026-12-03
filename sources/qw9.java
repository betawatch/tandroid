// default package

import android.os.SystemClock;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class qw9 implements VideoSink {
    public volatile pj8 a;
    public volatile jsc b;
    public volatile int c;
    public volatile int d;
    public volatile long e;
    public final n99 f = new n99(this, 27);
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
            pl.e3(this.f);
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
