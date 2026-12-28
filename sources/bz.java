// default package

import android.os.HandlerThread;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class bz implements qnb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ bz(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // qnb
    public final Object get() {
        byte b = this.a;
        int i = this.b;
        switch (b) {
            case 0:
                return new HandlerThread(dz.a(i, "ExoPlayer:MediaCodecAsyncAdapter:"));
            default:
                return new HandlerThread(dz.a(i, "ExoPlayer:MediaCodecQueueingThread:"));
        }
    }
}
