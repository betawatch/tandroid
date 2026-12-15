package org.webrtc;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public class LibvpxVp8Decoder extends WrappedNativeVideoDecoder {

    /* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
    interface Natives {
        long createDecoder(long j);
    }

    @Override // org.webrtc.WrappedNativeVideoDecoder, org.webrtc.VideoDecoder
    public long createNative(long j) {
        return LibvpxVp8DecoderJni.get().createDecoder(j);
    }
}
