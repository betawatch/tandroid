// default package

import android.os.HandlerThread;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
