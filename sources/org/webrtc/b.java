package org.webrtc;

import org.webrtc.Camera1Session;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Camera1Session.2 b;
    public final /* synthetic */ byte[] c;

    public /* synthetic */ b(Camera1Session.2 r1, byte[] bArr, byte b) {
        this.a = b;
        this.b = r1;
        this.c = bArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte[] bArr = this.c;
        Camera1Session.2 r2 = this.b;
        switch (b) {
            case 0:
                r2.lambda$onPreviewFrame$1(bArr);
                break;
            default:
                r2.lambda$onPreviewFrame$0(bArr);
                break;
        }
    }
}
