package org.webrtc;

import org.webrtc.Camera1Session;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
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
