package androidx.media3.decoder;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class SimpleDecoderOutputBuffer extends ue3 {
    public final tx3 a;
    public ByteBuffer b;

    public SimpleDecoderOutputBuffer(tx3 tx3Var) {
        this.a = tx3Var;
    }

    @Override // ue3, p31
    public final void clear() {
        super.clear();
        ByteBuffer byteBuffer = this.b;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
    }

    @Override // ue3
    public final void release() {
        this.a.a(this);
    }
}
