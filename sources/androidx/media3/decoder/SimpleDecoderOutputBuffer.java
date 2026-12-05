package androidx.media3.decoder;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class SimpleDecoderOutputBuffer extends tb3 {
    public final kw3 a;
    public ByteBuffer b;

    public SimpleDecoderOutputBuffer(kw3 kw3Var) {
        this.a = kw3Var;
    }

    @Override // tb3, v11
    public final void clear() {
        super.clear();
        ByteBuffer byteBuffer = this.b;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
    }

    @Override // tb3
    public final void release() {
        this.a.a(this);
    }
}
