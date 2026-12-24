// default package

import android.os.HandlerThread;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class ny implements zrb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ ny(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // zrb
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
