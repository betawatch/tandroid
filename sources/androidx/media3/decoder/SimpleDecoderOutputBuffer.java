package androidx.media3.decoder;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class SimpleDecoderOutputBuffer extends pc3 {
    public final ex3 a;
    public ByteBuffer b;

    public SimpleDecoderOutputBuffer(ex3 ex3Var) {
        this.a = ex3Var;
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
