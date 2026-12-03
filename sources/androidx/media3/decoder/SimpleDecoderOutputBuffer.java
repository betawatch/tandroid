package androidx.media3.decoder;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class SimpleDecoderOutputBuffer extends ub3 {
    public final jw3 a;
    public ByteBuffer b;

    public SimpleDecoderOutputBuffer(jw3 jw3Var) {
        this.a = jw3Var;
    }

    @Override // ub3, v11
    public final void clear() {
        super.clear();
        ByteBuffer byteBuffer = this.b;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
    }

    @Override // ub3
    public final void release() {
        this.a.b(this);
    }
}
