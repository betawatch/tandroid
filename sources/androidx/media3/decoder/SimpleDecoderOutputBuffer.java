package androidx.media3.decoder;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class SimpleDecoderOutputBuffer extends bc3 {
    public final lw3 a;
    public ByteBuffer b;

    public SimpleDecoderOutputBuffer(lw3 lw3Var) {
        this.a = lw3Var;
    }

    @Override // bc3, f21
    public final void clear() {
        super.clear();
        ByteBuffer byteBuffer = this.b;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
    }

    @Override // bc3
    public final void release() {
        this.a.a(this);
    }
}
