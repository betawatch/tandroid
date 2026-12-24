package androidx.media3.decoder;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class SimpleDecoderOutputBuffer extends kc3 {
    public final dx3 a;
    public ByteBuffer b;

    public SimpleDecoderOutputBuffer(dx3 dx3Var) {
        this.a = dx3Var;
    }

    @Override // kc3, c21
    public final void clear() {
        super.clear();
        ByteBuffer byteBuffer = this.b;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
    }

    @Override // kc3
    public final void release() {
        this.a.b(this);
    }
}
