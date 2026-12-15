// default package

import java.nio.ByteBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ji0 extends nc3 {
    public long r;
    public int s;
    public byte w;

    @Override // nc3, f21
    public final void clear() {
        super.clear();
        this.s = 0;
    }

    public final boolean f(nc3 nc3Var) {
        ByteBuffer byteBuffer;
        a7f.f(!nc3Var.getFlag(TLObject.FLAG_30));
        a7f.f(!nc3Var.hasSupplementalData());
        a7f.f(!nc3Var.isEndOfStream());
        if (i()) {
            if (this.s >= this.w) {
                return false;
            }
            ByteBuffer byteBuffer2 = nc3Var.c;
            if (byteBuffer2 != null && (byteBuffer = this.c) != null) {
                if (byteBuffer2.remaining() + byteBuffer.position() > 3072000) {
                    return false;
                }
            }
        }
        int i = this.s;
        this.s = i + 1;
        if (i == 0) {
            this.e = nc3Var.e;
            if (nc3Var.isKeyFrame()) {
                setFlags(1);
            }
        }
        ByteBuffer byteBuffer3 = nc3Var.c;
        if (byteBuffer3 != null) {
            c(byteBuffer3.remaining());
            this.c.put(byteBuffer3);
        }
        this.r = nc3Var.e;
        return true;
    }

    public final boolean i() {
        return this.s > 0;
    }
}
