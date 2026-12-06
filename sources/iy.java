// default package

import android.os.HandlerThread;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class iy implements dnb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ iy(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // dnb
    public final Object get() {
        byte b = this.a;
        int i = this.b;
        switch (b) {
            case 0:
                return new HandlerThread(ky.o(i, "ExoPlayer:MediaCodecAsyncAdapter:"));
            default:
                return new HandlerThread(ky.o(i, "ExoPlayer:MediaCodecQueueingThread:"));
        }
    }
}
