// default package

import java.nio.ByteBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class si0 extends d93 {
    public long r;
    public int s;
    public byte w;

    @Override // d93, y11
    public final void clear() {
        super.clear();
        this.s = 0;
    }

    public final boolean e(d93 d93Var) {
        ByteBuffer byteBuffer;
        d7i.f(!d93Var.getFlag(TLObject.FLAG_30));
        d7i.f(!d93Var.hasSupplementalData());
        d7i.f(!d93Var.isEndOfStream());
        if (f()) {
            if (this.s >= this.w) {
                return false;
            }
            ByteBuffer byteBuffer2 = d93Var.c;
            if (byteBuffer2 != null && (byteBuffer = this.c) != null) {
                if (byteBuffer2.remaining() + byteBuffer.position() > 3072000) {
                    return false;
                }
            }
        }
        int i = this.s;
        this.s = i + 1;
        if (i == 0) {
            this.e = d93Var.e;
            if (d93Var.isKeyFrame()) {
                setFlags(1);
            }
        }
        ByteBuffer byteBuffer3 = d93Var.c;
        if (byteBuffer3 != null) {
            c(byteBuffer3.remaining());
            this.c.put(byteBuffer3);
        }
        this.r = d93Var.e;
        return true;
    }

    public final boolean f() {
        return this.s > 0;
    }
}
