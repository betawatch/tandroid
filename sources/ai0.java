// default package

import java.nio.ByteBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ai0 extends ab3 {
    public long r;
    public int s;
    public byte w;

    @Override // ab3, w11
    public final void clear() {
        super.clear();
        this.s = 0;
    }

    public final boolean e(ab3 ab3Var) {
        ByteBuffer byteBuffer;
        kze.f(!ab3Var.getFlag(TLObject.FLAG_30));
        kze.f(!ab3Var.hasSupplementalData());
        kze.f(!ab3Var.isEndOfStream());
        if (f()) {
            if (this.s >= this.w) {
                return false;
            }
            ByteBuffer byteBuffer2 = ab3Var.c;
            if (byteBuffer2 != null && (byteBuffer = this.c) != null) {
                if (byteBuffer2.remaining() + byteBuffer.position() > 3072000) {
                    return false;
                }
            }
        }
        int i = this.s;
        this.s = i + 1;
        if (i == 0) {
            this.e = ab3Var.e;
            if (ab3Var.isKeyFrame()) {
                setFlags(1);
            }
        }
        ByteBuffer byteBuffer3 = ab3Var.c;
        if (byteBuffer3 != null) {
            c(byteBuffer3.remaining());
            this.c.put(byteBuffer3);
        }
        this.r = ab3Var.e;
        return true;
    }

    public final boolean f() {
        return this.s > 0;
    }
}
