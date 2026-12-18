package androidx.media3.decoder;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class SimpleDecoderOutputBuffer extends zd3 {
    public final b04 a;
    public ByteBuffer b;

    public SimpleDecoderOutputBuffer(b04 b04Var) {
        this.a = b04Var;
    }

    @Override // zd3, w21
    public final void clear() {
        super.clear();
        ByteBuffer byteBuffer = this.b;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
    }

    @Override // zd3
    public final void release() {
        this.a.a(this);
    }
}
