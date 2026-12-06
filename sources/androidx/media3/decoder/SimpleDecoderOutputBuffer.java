package androidx.media3.decoder;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class SimpleDecoderOutputBuffer extends yb3 {
    public final ow3 a;
    public ByteBuffer b;

    public SimpleDecoderOutputBuffer(ow3 ow3Var) {
        this.a = ow3Var;
    }

    @Override // yb3, a21
    public final void clear() {
        super.clear();
        ByteBuffer byteBuffer = this.b;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
    }

    @Override // yb3
    public final void release() {
        this.a.a(this);
    }
}
