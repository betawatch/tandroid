// default package

import android.os.HandlerThread;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class qz implements hyb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ qz(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // hyb
    public final Object get() {
        byte b = this.a;
        int i = this.b;
        switch (b) {
            case 0:
                return new HandlerThread(sz.a(i, "ExoPlayer:MediaCodecAsyncAdapter:"));
            default:
                return new HandlerThread(sz.a(i, "ExoPlayer:MediaCodecQueueingThread:"));
        }
    }
}
