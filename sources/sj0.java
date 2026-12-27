// default package

import java.nio.ByteBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class sj0 extends se3 {
    public long r;
    public int s;
    public byte w;

    @Override // se3, p31
    public final void clear() {
        super.clear();
        this.s = 0;
    }

    public final boolean e(se3 se3Var) {
        ByteBuffer byteBuffer;
        v2h.f(!se3Var.getFlag(TLObject.FLAG_30));
        v2h.f(!se3Var.hasSupplementalData());
        v2h.f(!se3Var.isEndOfStream());
        if (f()) {
            if (this.s >= this.w) {
                return false;
            }
            ByteBuffer byteBuffer2 = se3Var.c;
            if (byteBuffer2 != null && (byteBuffer = this.c) != null) {
                if (byteBuffer2.remaining() + byteBuffer.position() > 3072000) {
                    return false;
                }
            }
        }
        int i = this.s;
        this.s = i + 1;
        if (i == 0) {
            this.e = se3Var.e;
            if (se3Var.isKeyFrame()) {
                setFlags(1);
            }
        }
        ByteBuffer byteBuffer3 = se3Var.c;
        if (byteBuffer3 != null) {
            b(byteBuffer3.remaining());
            this.c.put(byteBuffer3);
        }
        this.r = se3Var.e;
        return true;
    }

    public final boolean f() {
        return this.s > 0;
    }
}
