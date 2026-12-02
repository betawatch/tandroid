// default package

import android.os.HandlerThread;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class cy implements ilb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ cy(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // ilb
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
