package androidx.media3.decoder;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class SimpleDecoderOutputBuffer extends pc3 {
    public final hx3 a;
    public ByteBuffer b;

    public SimpleDecoderOutputBuffer(hx3 hx3Var) {
        this.a = hx3Var;
    }

    @Override // pc3, f21
    public final void clear() {
        super.clear();
        ByteBuffer byteBuffer = this.b;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
    }

    @Override // pc3
    public final void release() {
        this.a.a(this);
    }
}
