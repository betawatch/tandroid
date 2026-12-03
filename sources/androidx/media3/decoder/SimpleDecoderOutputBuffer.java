package androidx.media3.decoder;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
