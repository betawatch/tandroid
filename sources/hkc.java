// default package

import org.telegram.messenger.voip.VideoCapturerDevice;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class hkc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ VideoCapturerDevice b;

    public /* synthetic */ hkc(VideoCapturerDevice videoCapturerDevice, byte b) {
        this.a = b;
        this.b = videoCapturerDevice;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        VideoCapturerDevice videoCapturerDevice = this.b;
        switch (b) {
            case 0:
                videoCapturerDevice.lambda$onDestroy$8();
                break;
            default:
                videoCapturerDevice.lambda$onDestroy$9();
                break;
        }
    }
}
