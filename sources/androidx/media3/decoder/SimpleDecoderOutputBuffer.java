package androidx.media3.decoder;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class SimpleDecoderOutputBuffer extends ab3 {
    public final pv3 a;
    public ByteBuffer b;

    public SimpleDecoderOutputBuffer(pv3 pv3Var) {
        this.a = pv3Var;
    }

    @Override // ab3, i11
    public final void clear() {
        super.clear();
        ByteBuffer byteBuffer = this.b;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
    }

    @Override // ab3
    public final void release() {
        this.a.a(this);
    }
}
