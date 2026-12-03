// default package

import android.os.HandlerThread;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class dy implements ilb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ dy(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // ilb
    public final Object get() {
        byte b = this.a;
        int i = this.b;
        switch (b) {
            case 0:
                return new HandlerThread(fy.o(i, "ExoPlayer:MediaCodecAsyncAdapter:"));
            default:
                return new HandlerThread(fy.o(i, "ExoPlayer:MediaCodecQueueingThread:"));
        }
    }
}
