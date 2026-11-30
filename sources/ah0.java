// default package

import java.nio.ByteBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ah0 extends ba3 {
    public long r;
    public int s;
    public byte w;

    @Override // ba3, x01
    public final void clear() {
        super.clear();
        this.s = 0;
    }

    public final boolean e(ba3 ba3Var) {
        ByteBuffer byteBuffer;
        yye.f(!ba3Var.getFlag(TLObject.FLAG_30));
        yye.f(!ba3Var.hasSupplementalData());
        yye.f(!ba3Var.isEndOfStream());
        if (f()) {
            if (this.s >= this.w) {
                return false;
            }
            ByteBuffer byteBuffer2 = ba3Var.c;
            if (byteBuffer2 != null && (byteBuffer = this.c) != null) {
                if (byteBuffer2.remaining() + byteBuffer.position() > 3072000) {
                    return false;
                }
            }
        }
        int i = this.s;
        this.s = i + 1;
        if (i == 0) {
            this.e = ba3Var.e;
            if (ba3Var.isKeyFrame()) {
                setFlags(1);
            }
        }
        ByteBuffer byteBuffer3 = ba3Var.c;
        if (byteBuffer3 != null) {
            c(byteBuffer3.remaining());
            this.c.put(byteBuffer3);
        }
        this.r = ba3Var.e;
        return true;
    }

    public final boolean f() {
        return this.s > 0;
    }
}
