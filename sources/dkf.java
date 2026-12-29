// default package

import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class dkf extends d4 {
    public int f;
    public int h;
    public String n;
    public final long[] r;

    public dkf(String str) {
        super(str);
        this.n = "";
        this.r = new long[3];
    }

    @Override // a2, g01
    public final void getBox(WritableByteChannel writableByteChannel) {
        writableByteChannel.write(e());
        ByteBuffer allocate = ByteBuffer.allocate(78);
        allocate.position(6);
        fth.d(1, allocate);
        fth.d(0, allocate);
        fth.d(0, allocate);
        long[] jArr = this.r;
        allocate.putInt((int) jArr[0]);
        allocate.putInt((int) jArr[1]);
        allocate.putInt((int) jArr[2]);
        fth.d(this.f, allocate);
        fth.d(this.h, allocate);
        fth.b(allocate, 72.0d);
        fth.b(allocate, 72.0d);
        allocate.putInt(0);
        fth.d(1, allocate);
        allocate.put((byte) (i5i.b(this.n) & ex7.d4));
        allocate.put(i5i.a(this.n));
        int b = i5i.b(this.n);
        while (b < 31) {
            b++;
            allocate.put((byte) 0);
        }
        fth.d(24, allocate);
        fth.d(65535, allocate);
        writableByteChannel.write((ByteBuffer) allocate.rewind());
        d(writableByteChannel);
    }

    @Override // a2, g01
    public final long getSize() {
        long b = b();
        return 78 + b + (b + 86 >= 4294967296L ? 16 : 8);
    }
}
