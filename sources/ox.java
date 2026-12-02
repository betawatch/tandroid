// default package

import android.os.HandlerThread;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
