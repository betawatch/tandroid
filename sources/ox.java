// default package

import android.os.HandlerThread;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final /* synthetic */ class ox implements pkb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ ox(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // pkb
    public final Object get() {
        byte b = this.a;
        int i = this.b;
        switch (b) {
            case 0:
                return new HandlerThread(qx.o(i, "ExoPlayer:MediaCodecAsyncAdapter:"));
            default:
                return new HandlerThread(qx.o(i, "ExoPlayer:MediaCodecQueueingThread:"));
        }
    }
}
