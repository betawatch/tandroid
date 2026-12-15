package androidx.media3.decoder;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class SimpleDecoderOutputBuffer extends pc3 {
    public final hx3 a;
    public ByteBuffer b;

    public SimpleDecoderOutputBuffer(hx3 hx3Var) {
        this.a = hx3Var;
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
