// default package

import java.nio.ByteBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class sj0 extends te3 {
    public long r;
    public int s;
    public byte w;

    @Override // te3, q31
    public final void clear() {
        super.clear();
        this.s = 0;
    }

    public final boolean e(te3 te3Var) {
        ByteBuffer byteBuffer;
        i4h.f(!te3Var.getFlag(TLObject.FLAG_30));
        i4h.f(!te3Var.hasSupplementalData());
        i4h.f(!te3Var.isEndOfStream());
        if (f()) {
            if (this.s >= this.w) {
                return false;
            }
            ByteBuffer byteBuffer2 = te3Var.c;
            if (byteBuffer2 != null && (byteBuffer = this.c) != null) {
                if (byteBuffer2.remaining() + byteBuffer.position() > 3072000) {
                    return false;
                }
            }
        }
        int i = this.s;
        this.s = i + 1;
        if (i == 0) {
            this.e = te3Var.e;
            if (te3Var.isKeyFrame()) {
                setFlags(1);
            }
        }
        ByteBuffer byteBuffer3 = te3Var.c;
        if (byteBuffer3 != null) {
            b(byteBuffer3.remaining());
            this.c.put(byteBuffer3);
        }
        this.r = te3Var.e;
        return true;
    }

    public final boolean f() {
        return this.s > 0;
    }
}
