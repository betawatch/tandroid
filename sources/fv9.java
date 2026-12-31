// default package

import android.os.SystemClock;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class fv9 implements VideoSink {
    public volatile tj8 a;
    public volatile gvf b;
    public volatile int c;
    public volatile int d;
    public volatile long e;
    public final jj9 f = new jj9(this, 17);
    public final /* synthetic */ iv9 h;

    public fv9(iv9 iv9Var) {
        this.h = iv9Var;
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
            pm.h3(this.f);
        }
        tj8 tj8Var = this.a;
        gvf gvfVar = this.b;
        if (tj8Var != null) {
            tj8Var.onFrame(videoFrame);
        }
        if (gvfVar != null) {
            gvfVar.onFrame(videoFrame);
        }
    }
}
