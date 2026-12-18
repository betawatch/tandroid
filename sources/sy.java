// default package

import android.os.HandlerThread;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class sy implements sxb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ sy(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // sxb
    public final Object get() {
        byte b = this.a;
        int i = this.b;
        switch (b) {
            case 0:
                return new HandlerThread(uy.a(i, "ExoPlayer:MediaCodecAsyncAdapter:"));
            default:
                return new HandlerThread(uy.a(i, "ExoPlayer:MediaCodecQueueingThread:"));
        }
    }
}
