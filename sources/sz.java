// default package

import android.os.HandlerThread;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class sz implements vzb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ sz(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // vzb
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
