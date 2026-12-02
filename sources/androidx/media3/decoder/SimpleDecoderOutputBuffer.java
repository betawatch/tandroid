package androidx.media3.decoder;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
