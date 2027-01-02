package androidx.media3.decoder;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class SimpleDecoderOutputBuffer extends f93 {
    public final ur3 a;
    public ByteBuffer b;

    public SimpleDecoderOutputBuffer(ur3 ur3Var) {
        this.a = ur3Var;
    }

    @Override // f93, y11
    public final void clear() {
        super.clear();
        ByteBuffer byteBuffer = this.b;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
    }

    @Override // f93
    public final void release() {
        this.a.a(this);
    }
}
