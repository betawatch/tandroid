// default package

import android.os.HandlerThread;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class dy implements vmb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ dy(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // vmb
    public final Object get() {
        byte b = this.a;
        int i = this.b;
        switch (b) {
            case 0:
                return new HandlerThread(fy.o(i, "ExoPlayer:MediaCodecAsyncAdapter:"));
            default:
                return new HandlerThread(fy.o(i, "ExoPlayer:MediaCodecQueueingThread:"));
        }
    }
}
