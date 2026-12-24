// default package

import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class m6d extends d4 {
    public int f;
    public int h;
    public String n;
    public final long[] r;

    public m6d(String str) {
        super(str);
        this.n = "";
        this.r = new long[3];
    }

    @Override // a2, n11
    public final void getBox(WritableByteChannel writableByteChannel) {
        writableByteChannel.write(e());
        ByteBuffer allocate = ByteBuffer.allocate(78);
        allocate.position(6);
        uef.d(1, allocate);
        uef.d(0, allocate);
        uef.d(0, allocate);
        long[] jArr = this.r;
        allocate.putInt((int) jArr[0]);
        allocate.putInt((int) jArr[1]);
        allocate.putInt((int) jArr[2]);
        uef.d(this.f, allocate);
        uef.d(this.h, allocate);
        uef.b(allocate, 72.0d);
        uef.b(allocate, 72.0d);
        allocate.putInt(0);
        uef.d(1, allocate);
        allocate.put((byte) (erf.b(this.n) & j38.d4));
        allocate.put(erf.a(this.n));
        int b = erf.b(this.n);
        while (b < 31) {
            b++;
            allocate.put((byte) 0);
        }
        uef.d(24, allocate);
        uef.d(65535, allocate);
        writableByteChannel.write((ByteBuffer) allocate.rewind());
        d(writableByteChannel);
    }

    @Override // a2, n11
    public final long getSize() {
        long b = b();
        return 78 + b + (b + 86 >= 4294967296L ? 16 : 8);
    }
}
