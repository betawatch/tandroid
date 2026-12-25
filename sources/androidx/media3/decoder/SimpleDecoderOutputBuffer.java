package androidx.media3.decoder;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class SimpleDecoderOutputBuffer extends bf3 {
    public final yx3 a;
    public ByteBuffer b;

    public SimpleDecoderOutputBuffer(yx3 yx3Var) {
        this.a = yx3Var;
    }

    @Override // bf3, u31
    public final void clear() {
        super.clear();
        ByteBuffer byteBuffer = this.b;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
    }

    @Override // bf3
    public final void release() {
        this.a.a(this);
    }
}
