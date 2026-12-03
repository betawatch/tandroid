package androidx.media3.decoder;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class SimpleDecoderOutputBuffer extends ub3 {
    public final jw3 a;
    public ByteBuffer b;

    public SimpleDecoderOutputBuffer(jw3 jw3Var) {
        this.a = jw3Var;
    }

    @Override // ub3, v11
    public final void clear() {
        super.clear();
        ByteBuffer byteBuffer = this.b;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
    }

    @Override // ub3
    public final void release() {
        this.a.b(this);
    }
}
