package org.webrtc;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public class LibvpxVp8Decoder extends WrappedNativeVideoDecoder {

    /* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
    interface Natives {
        long createDecoder(long j);
    }

    @Override // org.webrtc.WrappedNativeVideoDecoder, org.webrtc.VideoDecoder
    public long createNative(long j) {
        return LibvpxVp8DecoderJni.get().createDecoder(j);
    }
}
