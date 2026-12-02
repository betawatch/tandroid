package androidx.media3.decoder;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
