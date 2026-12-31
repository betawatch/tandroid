package androidx.media3.decoder;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class SimpleDecoderOutputBuffer extends ka3 {
    public final et3 a;
    public ByteBuffer b;

    public SimpleDecoderOutputBuffer(et3 et3Var) {
        this.a = et3Var;
    }

    @Override // ka3, d21
    public final void clear() {
        super.clear();
        ByteBuffer byteBuffer = this.b;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
    }

    @Override // ka3
    public final void release() {
        this.a.a(this);
    }
}
