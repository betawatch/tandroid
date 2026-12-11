// default package

import android.os.HandlerThread;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class my implements vnb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ my(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // vnb
    public final Object get() {
        byte b = this.a;
        int i = this.b;
        switch (b) {
            case 0:
                return new HandlerThread(oy.o(i, "ExoPlayer:MediaCodecAsyncAdapter:"));
            default:
                return new HandlerThread(oy.o(i, "ExoPlayer:MediaCodecQueueingThread:"));
        }
    }
}
