// default package

import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class hnc extends d4 {
    public int f;
    public int h;
    public String n;
    public final long[] r;

    public hnc(String str) {
        super(str);
        this.n = "";
        this.r = new long[3];
    }

    @Override // b2, ry0
    public final void getBox(WritableByteChannel writableByteChannel) {
        writableByteChannel.write(d());
        ByteBuffer allocate = ByteBuffer.allocate(78);
        allocate.position(6);
        uue.d(1, allocate);
        uue.d(0, allocate);
        uue.d(0, allocate);
        long[] jArr = this.r;
        allocate.putInt((int) jArr[0]);
        allocate.putInt((int) jArr[1]);
        allocate.putInt((int) jArr[2]);
        uue.d(this.f, allocate);
        uue.d(this.h, allocate);
        uue.b(allocate, 72.0d);
        uue.b(allocate, 72.0d);
        allocate.putInt(0);
        uue.d(1, allocate);
        allocate.put((byte) (a7f.b(this.n) & lq7.d4));
        allocate.put(a7f.a(this.n));
        int b = a7f.b(this.n);
        while (b < 31) {
            b++;
            allocate.put((byte) 0);
        }
        uue.d(24, allocate);
        uue.d(65535, allocate);
        writableByteChannel.write((ByteBuffer) allocate.rewind());
        c(writableByteChannel);
    }

    @Override // b2, ry0
    public final long getSize() {
        long b = b();
        return 78 + b + (b + 86 >= 4294967296L ? 16 : 8);
    }
}
