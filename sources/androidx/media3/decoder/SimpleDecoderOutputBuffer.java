package androidx.media3.decoder;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class SimpleDecoderOutputBuffer extends da3 {
    public final ou3 a;
    public ByteBuffer b;

    public SimpleDecoderOutputBuffer(ou3 ou3Var) {
        this.a = ou3Var;
    }

    @Override // da3, x01
    public final void clear() {
        super.clear();
        ByteBuffer byteBuffer = this.b;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
    }

    @Override // da3
    public final void release() {
        this.a.b(this);
    }
}
