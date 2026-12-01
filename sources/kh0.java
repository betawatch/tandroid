// default package

import java.nio.ByteBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class kh0 extends ya3 {
    public long r;
    public int s;
    public byte w;

    @Override // ya3, i11
    public final void clear() {
        super.clear();
        this.s = 0;
    }

    public final boolean d(ya3 ya3Var) {
        ByteBuffer byteBuffer;
        x1f.f(!ya3Var.getFlag(TLObject.FLAG_30));
        x1f.f(!ya3Var.hasSupplementalData());
        x1f.f(!ya3Var.isEndOfStream());
        if (e()) {
            if (this.s >= this.w) {
                return false;
            }
            ByteBuffer byteBuffer2 = ya3Var.c;
            if (byteBuffer2 != null && (byteBuffer = this.c) != null) {
                if (byteBuffer2.remaining() + byteBuffer.position() > 3072000) {
                    return false;
                }
            }
        }
        int i = this.s;
        this.s = i + 1;
        if (i == 0) {
            this.e = ya3Var.e;
            if (ya3Var.isKeyFrame()) {
                setFlags(1);
            }
        }
        ByteBuffer byteBuffer3 = ya3Var.c;
        if (byteBuffer3 != null) {
            b(byteBuffer3.remaining());
            this.c.put(byteBuffer3);
        }
        this.r = ya3Var.e;
        return true;
    }

    public final boolean e() {
        return this.s > 0;
    }
}
