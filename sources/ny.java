// default package

import android.os.HandlerThread;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ny implements rpb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ ny(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // rpb
    public final Object get() {
        byte b = this.a;
        int i = this.b;
        switch (b) {
            case 0:
                return new HandlerThread(py.a(i, "ExoPlayer:MediaCodecAsyncAdapter:"));
            default:
                return new HandlerThread(py.a(i, "ExoPlayer:MediaCodecQueueingThread:"));
        }
    }
}
