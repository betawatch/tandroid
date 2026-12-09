// default package

import android.os.SystemClock;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ez9 implements VideoSink {
    public volatile lm8 a;
    public volatile xuc b;
    public volatile int c;
    public volatile int d;
    public volatile long e;
    public final ku9 f = new ku9(this, 7);
    public final /* synthetic */ hz9 h;

    public ez9(hz9 hz9Var) {
        this.h = hz9Var;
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
        lm8 lm8Var = this.a;
        xuc xucVar = this.b;
        if (lm8Var != null) {
            lm8Var.onFrame(videoFrame);
        }
        if (xucVar != null) {
            xucVar.onFrame(videoFrame);
        }
    }
}
