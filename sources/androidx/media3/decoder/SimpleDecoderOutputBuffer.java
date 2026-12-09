package androidx.media3.decoder;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class SimpleDecoderOutputBuffer extends dc3 {
    public final nw3 a;
    public ByteBuffer b;

    public SimpleDecoderOutputBuffer(nw3 nw3Var) {
        this.a = nw3Var;
    }

    @Override // dc3, f21
    public final void clear() {
        super.clear();
        ByteBuffer byteBuffer = this.b;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
    }

    @Override // dc3
    public final void release() {
        this.a.a(this);
    }
}
