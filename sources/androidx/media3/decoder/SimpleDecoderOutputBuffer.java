package androidx.media3.decoder;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class SimpleDecoderOutputBuffer extends ga3 {
    public final yu3 a;
    public ByteBuffer b;

    public SimpleDecoderOutputBuffer(yu3 yu3Var) {
        this.a = yu3Var;
    }

    @Override // ga3, x01
    public final void clear() {
        super.clear();
        ByteBuffer byteBuffer = this.b;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
    }

    @Override // ga3
    public final void release() {
        this.a.a(this);
    }
}
