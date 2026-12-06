// default package

import java.nio.ByteBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class di0 extends wb3 {
    public long r;
    public int s;
    public byte w;

    @Override // wb3, a21
    public final void clear() {
        super.clear();
        this.s = 0;
    }

    public final boolean h(wb3 wb3Var) {
        ByteBuffer byteBuffer;
        u4f.f(!wb3Var.getFlag(TLObject.FLAG_30));
        u4f.f(!wb3Var.hasSupplementalData());
        u4f.f(!wb3Var.isEndOfStream());
        if (i()) {
            if (this.s >= this.w) {
                return false;
            }
            ByteBuffer byteBuffer2 = wb3Var.c;
            if (byteBuffer2 != null && (byteBuffer = this.c) != null) {
                if (byteBuffer2.remaining() + byteBuffer.position() > 3072000) {
                    return false;
                }
            }
        }
        int i = this.s;
        this.s = i + 1;
        if (i == 0) {
            this.e = wb3Var.e;
            if (wb3Var.isKeyFrame()) {
                setFlags(1);
            }
        }
        ByteBuffer byteBuffer3 = wb3Var.c;
        if (byteBuffer3 != null) {
            c(byteBuffer3.remaining());
            this.c.put(byteBuffer3);
        }
        this.r = wb3Var.e;
        return true;
    }

    public final boolean i() {
        return this.s > 0;
    }
}
