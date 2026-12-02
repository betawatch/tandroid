package androidx.media3.decoder;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
