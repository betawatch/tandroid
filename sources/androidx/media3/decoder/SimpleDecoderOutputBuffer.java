package androidx.media3.decoder;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class SimpleDecoderOutputBuffer extends df3 {
    public final ay3 a;
    public ByteBuffer b;

    public SimpleDecoderOutputBuffer(ay3 ay3Var) {
        this.a = ay3Var;
    }

    @Override // df3, w31
    public final void clear() {
        super.clear();
        ByteBuffer byteBuffer = this.b;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
    }

    @Override // df3
    public final void release() {
        this.a.a(this);
    }
}
