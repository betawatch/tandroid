package androidx.media3.decoder;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class SimpleDecoderOutputBuffer extends pc3 {
    public final gx3 a;
    public ByteBuffer b;

    public SimpleDecoderOutputBuffer(gx3 gx3Var) {
        this.a = gx3Var;
    }

    @Override // pc3, f21
    public final void clear() {
        super.clear();
        ByteBuffer byteBuffer = this.b;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
    }

    @Override // pc3
    public final void release() {
        this.a.a(this);
    }
}
