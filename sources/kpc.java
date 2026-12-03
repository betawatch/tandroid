// default package

import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class kpc extends d4 {
    public int f;
    public int h;
    public String n;
    public final long[] r;

    public kpc(String str) {
        super(str);
        this.n = "";
        this.r = new long[3];
    }

    @Override // b2, pz0
    public final void getBox(WritableByteChannel writableByteChannel) {
        writableByteChannel.write(d());
        ByteBuffer allocate = ByteBuffer.allocate(78);
        allocate.position(6);
        wwe.d(1, allocate);
        wwe.d(0, allocate);
        wwe.d(0, allocate);
        long[] jArr = this.r;
        allocate.putInt((int) jArr[0]);
        allocate.putInt((int) jArr[1]);
        allocate.putInt((int) jArr[2]);
        wwe.d(this.f, allocate);
        wwe.d(this.h, allocate);
        wwe.b(allocate, 72.0d);
        wwe.b(allocate, 72.0d);
        allocate.putInt(0);
        wwe.d(1, allocate);
        allocate.put((byte) (e9f.b(this.n) & es7.d4));
        allocate.put(e9f.a(this.n));
        int b = e9f.b(this.n);
        while (b < 31) {
            b++;
            allocate.put((byte) 0);
        }
        wwe.d(24, allocate);
        wwe.d(65535, allocate);
        writableByteChannel.write((ByteBuffer) allocate.rewind());
        c(writableByteChannel);
    }

    @Override // b2, pz0
    public final long getSize() {
        long b = b();
        return 78 + b + (b + 86 >= 4294967296L ? 16 : 8);
    }
}
