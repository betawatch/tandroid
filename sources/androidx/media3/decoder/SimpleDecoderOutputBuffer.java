package androidx.media3.decoder;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class SimpleDecoderOutputBuffer extends cb3 {
    public final ks3 a;
    public ByteBuffer b;

    public SimpleDecoderOutputBuffer(ks3 ks3Var) {
        this.a = ks3Var;
    }

    @Override // cb3, w11
    public final void clear() {
        super.clear();
        ByteBuffer byteBuffer = this.b;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
    }

    @Override // cb3
    public final void release() {
        this.a.a(this);
    }
}
