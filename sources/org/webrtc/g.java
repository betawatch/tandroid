package org.webrtc;

import org.webrtc.NativeLifecycleLock;
import org.webrtc.VideoDecoderWrapper;
import org.webrtc.VideoEncoderWrapper;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class g implements NativeLifecycleLock.NativeDisposer {
    public final /* synthetic */ byte a;

    public /* synthetic */ g(byte b) {
        this.a = b;
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        switch (this.a) {
            case 0:
                VideoDecoderWrapper.NativeDecoderCallback.lambda$invalidate$1(j);
                break;
            default:
                VideoEncoderWrapper.NativeEncoderCallback.lambda$invalidate$1(j);
                break;
        }
    }
}
