// default package

import android.os.HandlerThread;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class cy implements ilb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ cy(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // ilb
    public final Object get() {
        byte b = this.a;
        int i = this.b;
        switch (b) {
            case 0:
                return new HandlerThread(ey.o(i, "ExoPlayer:MediaCodecAsyncAdapter:"));
            default:
                return new HandlerThread(ey.o(i, "ExoPlayer:MediaCodecQueueingThread:"));
        }
    }
}
