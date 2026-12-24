// default package

import java.nio.ByteBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class ji0 extends ic3 {
    public long r;
    public int s;
    public byte w;

    @Override // ic3, c21
    public final void clear() {
        super.clear();
        this.s = 0;
    }

    public final boolean h(ic3 ic3Var) {
        ByteBuffer byteBuffer;
        uaf.f(!ic3Var.getFlag(TLObject.FLAG_30));
        uaf.f(!ic3Var.hasSupplementalData());
        uaf.f(!ic3Var.isEndOfStream());
        if (i()) {
            if (this.s >= this.w) {
                return false;
            }
            ByteBuffer byteBuffer2 = ic3Var.c;
            if (byteBuffer2 != null && (byteBuffer = this.c) != null) {
                if (byteBuffer2.remaining() + byteBuffer.position() > 3072000) {
                    return false;
                }
            }
        }
        int i = this.s;
        this.s = i + 1;
        if (i == 0) {
            this.e = ic3Var.e;
            if (ic3Var.isKeyFrame()) {
                setFlags(1);
            }
        }
        ByteBuffer byteBuffer3 = ic3Var.c;
        if (byteBuffer3 != null) {
            c(byteBuffer3.remaining());
            this.c.put(byteBuffer3);
        }
        this.r = ic3Var.e;
        return true;
    }

    public final boolean i() {
        return this.s > 0;
    }
}
