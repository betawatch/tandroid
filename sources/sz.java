// default package

import android.os.HandlerThread;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class sz implements oyb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ sz(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // oyb
    public final Object get() {
        byte b = this.a;
        int i = this.b;
        switch (b) {
            case 0:
                return new HandlerThread(uz.a(i, "ExoPlayer:MediaCodecAsyncAdapter:"));
            default:
                return new HandlerThread(uz.a(i, "ExoPlayer:MediaCodecQueueingThread:"));
        }
    }
}
