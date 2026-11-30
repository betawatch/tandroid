// default package

import java.nio.ByteBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ah0 extends ea3 {
    public long r;
    public int s;
    public byte w;

    @Override // ea3, x01
    public final void clear() {
        super.clear();
        this.s = 0;
    }

    public final boolean e(ea3 ea3Var) {
        ByteBuffer byteBuffer;
        u0f.f(!ea3Var.getFlag(TLObject.FLAG_30));
        u0f.f(!ea3Var.hasSupplementalData());
        u0f.f(!ea3Var.isEndOfStream());
        if (f()) {
            if (this.s >= this.w) {
                return false;
            }
            ByteBuffer byteBuffer2 = ea3Var.c;
            if (byteBuffer2 != null && (byteBuffer = this.c) != null) {
                if (byteBuffer2.remaining() + byteBuffer.position() > 3072000) {
                    return false;
                }
            }
        }
        int i = this.s;
        this.s = i + 1;
        if (i == 0) {
            this.e = ea3Var.e;
            if (ea3Var.isKeyFrame()) {
                setFlags(1);
            }
        }
        ByteBuffer byteBuffer3 = ea3Var.c;
        if (byteBuffer3 != null) {
            c(byteBuffer3.remaining());
            this.c.put(byteBuffer3);
        }
        this.r = ea3Var.e;
        return true;
    }

    public final boolean f() {
        return this.s > 0;
    }
}
