package androidx.media3.decoder;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class SimpleDecoderOutputBuffer extends zb3 {
    public final uu3 a;
    public ByteBuffer b;

    public SimpleDecoderOutputBuffer(uu3 uu3Var) {
        this.a = uu3Var;
    }

    @Override // zb3, p21
    public final void clear() {
        super.clear();
        ByteBuffer byteBuffer = this.b;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
    }

    @Override // zb3
    public final void release() {
        this.a.a(this);
    }
}
