package androidx.media3.decoder;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class SimpleDecoderOutputBuffer extends ab3 {
    public final ov3 a;
    public ByteBuffer b;

    public SimpleDecoderOutputBuffer(ov3 ov3Var) {
        this.a = ov3Var;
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
