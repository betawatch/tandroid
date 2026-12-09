// default package

import java.nio.ByteBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ii0 extends bc3 {
    public long r;
    public int s;
    public byte w;

    @Override // bc3, f21
    public final void clear() {
        super.clear();
        this.s = 0;
    }

    public final boolean d(bc3 bc3Var) {
        ByteBuffer byteBuffer;
        p5f.f(!bc3Var.getFlag(TLObject.FLAG_30));
        p5f.f(!bc3Var.hasSupplementalData());
        p5f.f(!bc3Var.isEndOfStream());
        if (e()) {
            if (this.s >= this.w) {
                return false;
            }
            ByteBuffer byteBuffer2 = bc3Var.c;
            if (byteBuffer2 != null && (byteBuffer = this.c) != null) {
                if (byteBuffer2.remaining() + byteBuffer.position() > 3072000) {
                    return false;
                }
            }
        }
        int i = this.s;
        this.s = i + 1;
        if (i == 0) {
            this.e = bc3Var.e;
            if (bc3Var.isKeyFrame()) {
                setFlags(1);
            }
        }
        ByteBuffer byteBuffer3 = bc3Var.c;
        if (byteBuffer3 != null) {
            b(byteBuffer3.remaining());
            this.c.put(byteBuffer3);
        }
        this.r = bc3Var.e;
        return true;
    }

    public final boolean e() {
        return this.s > 0;
    }
}
