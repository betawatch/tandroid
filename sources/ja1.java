// default package

import android.os.SystemClock;
import android.view.ViewGroup;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ja1 implements VideoSink {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ViewGroup b;

    public /* synthetic */ ja1(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.b = viewGroup;
    }

    @Override // org.webrtc.VideoSink
    public final void onFrame(VideoFrame videoFrame) {
        switch (this.a) {
            case 0:
                boolean z = SystemClock.elapsedRealtime() - ((ka1) this.b).r > 1000;
                ((ka1) this.b).r = SystemClock.elapsedRealtime();
                ((ka1) this.b).s = videoFrame.getRotatedWidth();
                ((ka1) this.b).w = videoFrame.getRotatedHeight();
                ((ka1) this.b).b.d.onFrame(videoFrame);
                if (z && !((ka1) this.b).x) {
                    ((ka1) this.b).x = true;
                    pm.h3(((ka1) this.b).y);
                    break;
                }
                break;
            default:
                ((id5) this.b).s = SystemClock.elapsedRealtime();
                ((id5) this.b).w = videoFrame.getRotatedWidth();
                ((id5) this.b).x = videoFrame.getRotatedHeight();
                fvf fvfVar = ((id5) this.b).c;
                if (fvfVar != null) {
                    fvfVar.d.onFrame(videoFrame);
                    break;
                }
                break;
        }
    }
}
