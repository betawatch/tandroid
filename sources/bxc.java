// default package

import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class bxc extends d4 {
    public int f;
    public int h;
    public String n;
    public final long[] r;

    public bxc(String str) {
        super(str);
        this.n = "";
        this.r = new long[3];
    }

    @Override // b2, vz0
    public final void getBox(WritableByteChannel writableByteChannel) {
        writableByteChannel.write(e());
        ByteBuffer allocate = ByteBuffer.allocate(78);
        allocate.position(6);
        r4f.d(1, allocate);
        r4f.d(0, allocate);
        r4f.d(0, allocate);
        long[] jArr = this.r;
        allocate.putInt((int) jArr[0]);
        allocate.putInt((int) jArr[1]);
        allocate.putInt((int) jArr[2]);
        r4f.d(this.f, allocate);
        r4f.d(this.h, allocate);
        r4f.b(allocate, 72.0d);
        r4f.b(allocate, 72.0d);
        allocate.putInt(0);
        r4f.d(1, allocate);
        allocate.put((byte) (chf.b(this.n) & xw7.d4));
        allocate.put(chf.a(this.n));
        int b = chf.b(this.n);
        while (b < 31) {
            b++;
            allocate.put((byte) 0);
        }
        r4f.d(24, allocate);
        r4f.d(65535, allocate);
        writableByteChannel.write((ByteBuffer) allocate.rewind());
        d(writableByteChannel);
    }

    @Override // b2, vz0
    public final long getSize() {
        long b = b();
        return 78 + b + (b + 86 >= 4294967296L ? 16 : 8);
    }
}
