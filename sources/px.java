// default package

import android.os.HandlerThread;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class px implements jjb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ px(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // jjb
    public final Object get() {
        byte b = this.a;
        int i = this.b;
        switch (b) {
            case 0:
                return new HandlerThread(rx.o(i, "ExoPlayer:MediaCodecAsyncAdapter:"));
            default:
                return new HandlerThread(rx.o(i, "ExoPlayer:MediaCodecQueueingThread:"));
        }
    }
}
