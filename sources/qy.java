// default package

import android.os.HandlerThread;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class qy implements mib {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ qy(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // mib
    public final Object get() {
        byte b = this.a;
        int i = this.b;
        switch (b) {
            case 0:
                return new HandlerThread(sy.o(i, "ExoPlayer:MediaCodecAsyncAdapter:"));
            default:
                return new HandlerThread(sy.o(i, "ExoPlayer:MediaCodecQueueingThread:"));
        }
    }
}
