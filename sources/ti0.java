// default package

import java.nio.ByteBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ti0 extends ia3 {
    public long r;
    public int s;
    public byte w;

    @Override // ia3, d21
    public final void clear() {
        super.clear();
        this.s = 0;
    }

    public final boolean d(ia3 ia3Var) {
        ByteBuffer byteBuffer;
        a7i.f(!ia3Var.getFlag(TLObject.FLAG_30));
        a7i.f(!ia3Var.hasSupplementalData());
        a7i.f(!ia3Var.isEndOfStream());
        if (f()) {
            if (this.s >= this.w) {
                return false;
            }
            ByteBuffer byteBuffer2 = ia3Var.c;
            if (byteBuffer2 != null && (byteBuffer = this.c) != null) {
                if (byteBuffer2.remaining() + byteBuffer.position() > 3072000) {
                    return false;
                }
            }
        }
        int i = this.s;
        this.s = i + 1;
        if (i == 0) {
            this.e = ia3Var.e;
            if (ia3Var.isKeyFrame()) {
                setFlags(1);
            }
        }
        ByteBuffer byteBuffer3 = ia3Var.c;
        if (byteBuffer3 != null) {
            b(byteBuffer3.remaining());
            this.c.put(byteBuffer3);
        }
        this.r = ia3Var.e;
        return true;
    }

    public final boolean f() {
        return this.s > 0;
    }
}
