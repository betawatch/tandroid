// default package

import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class grc extends d4 {
    public int f;
    public int h;
    public String n;
    public final long[] r;

    public grc(String str) {
        super(str);
        this.n = "";
        this.r = new long[3];
    }

    @Override // b2, uz0
    public final void getBox(WritableByteChannel writableByteChannel) {
        writableByteChannel.write(d());
        ByteBuffer allocate = ByteBuffer.allocate(78);
        allocate.position(6);
        rye.d(1, allocate);
        rye.d(0, allocate);
        rye.d(0, allocate);
        long[] jArr = this.r;
        allocate.putInt((int) jArr[0]);
        allocate.putInt((int) jArr[1]);
        allocate.putInt((int) jArr[2]);
        rye.d(this.f, allocate);
        rye.d(this.h, allocate);
        rye.b(allocate, 72.0d);
        rye.b(allocate, 72.0d);
        allocate.putInt(0);
        rye.d(1, allocate);
        allocate.put((byte) (dbf.b(this.n) & yt7.d4));
        allocate.put(dbf.a(this.n));
        int b = dbf.b(this.n);
        while (b < 31) {
            b++;
            allocate.put((byte) 0);
        }
        rye.d(24, allocate);
        rye.d(65535, allocate);
        writableByteChannel.write((ByteBuffer) allocate.rewind());
        c(writableByteChannel);
    }

    @Override // b2, uz0
    public final long getSize() {
        long b = b();
        return 78 + b + (b + 86 >= 4294967296L ? 16 : 8);
    }
}
