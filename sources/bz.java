// default package

import android.os.HandlerThread;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class bz implements ypb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ bz(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // ypb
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
