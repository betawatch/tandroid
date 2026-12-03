package androidx.media3.decoder;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class SimpleDecoderOutputBuffer extends tb3 {
    public final iw3 a;
    public ByteBuffer b;

    public SimpleDecoderOutputBuffer(iw3 iw3Var) {
        this.a = iw3Var;
    }

    @Override // tb3, u11
    public final void clear() {
        super.clear();
        ByteBuffer byteBuffer = this.b;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
    }

    @Override // tb3
    public final void release() {
        this.a.b(this);
    }
}
