package androidx.media3.decoder;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class SimpleDecoderOutputBuffer extends yb3 {
    public final tu3 a;
    public ByteBuffer b;

    public SimpleDecoderOutputBuffer(tu3 tu3Var) {
        this.a = tu3Var;
    }

    @Override // yb3, o21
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
