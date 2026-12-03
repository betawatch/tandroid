// default package

import android.os.HandlerThread;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class cy implements hlb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ cy(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // hlb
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
