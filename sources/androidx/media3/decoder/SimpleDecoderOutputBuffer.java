package androidx.media3.decoder;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class SimpleDecoderOutputBuffer extends ve3 {
    public final ux3 a;
    public ByteBuffer b;

    public SimpleDecoderOutputBuffer(ux3 ux3Var) {
        this.a = ux3Var;
    }

    @Override // ve3, q31
    public final void clear() {
        super.clear();
        ByteBuffer byteBuffer = this.b;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
    }

    @Override // ve3
    public final void release() {
        this.a.a(this);
    }
}
