// default package

import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class kmc extends d4 {
    public int f;
    public int h;
    public String n;
    public final long[] r;

    public kmc(String str) {
        super(str);
        this.n = "";
        this.r = new long[3];
    }

    @Override // b2, qz0
    public final void getBox(WritableByteChannel writableByteChannel) {
        writableByteChannel.write(d());
        ByteBuffer allocate = ByteBuffer.allocate(78);
        allocate.position(6);
        mte.d(1, allocate);
        mte.d(0, allocate);
        mte.d(0, allocate);
        long[] jArr = this.r;
        allocate.putInt((int) jArr[0]);
        allocate.putInt((int) jArr[1]);
        allocate.putInt((int) jArr[2]);
        mte.d(this.f, allocate);
        mte.d(this.h, allocate);
        mte.b(allocate, 72.0d);
        mte.b(allocate, 72.0d);
        allocate.putInt(0);
        mte.d(1, allocate);
        allocate.put((byte) (t5f.b(this.n) & op7.d4));
        allocate.put(t5f.a(this.n));
        int b = t5f.b(this.n);
        while (b < 31) {
            b++;
            allocate.put((byte) 0);
        }
        mte.d(24, allocate);
        mte.d(65535, allocate);
        writableByteChannel.write((ByteBuffer) allocate.rewind());
        c(writableByteChannel);
    }

    @Override // b2, qz0
    public final long getSize() {
        long b = b();
        return 78 + b + (b + 86 >= 4294967296L ? 16 : 8);
    }
}
