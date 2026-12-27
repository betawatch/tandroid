package org.webrtc;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public class LibvpxVp9Decoder extends WrappedNativeVideoDecoder {

    /* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
    interface Natives {
        long createDecoder();

        boolean isSupported();
    }

    @Override // org.webrtc.WrappedNativeVideoDecoder, org.webrtc.VideoDecoder
    public long createNative(long j) {
        return LibvpxVp9DecoderJni.get().createDecoder();
    }
}
