// default package

import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class c4d extends d4 {
    public int f;
    public int h;
    public String n;
    public final long[] r;

    public c4d(String str) {
        super(str);
        this.n = "";
        this.r = new long[3];
    }

    @Override // a2, n01
    public final void getBox(WritableByteChannel writableByteChannel) {
        writableByteChannel.write(d());
        ByteBuffer allocate = ByteBuffer.allocate(78);
        allocate.position(6);
        hcf.d(1, allocate);
        hcf.d(0, allocate);
        hcf.d(0, allocate);
        long[] jArr = this.r;
        allocate.putInt((int) jArr[0]);
        allocate.putInt((int) jArr[1]);
        allocate.putInt((int) jArr[2]);
        hcf.d(this.f, allocate);
        hcf.d(this.h, allocate);
        hcf.b(allocate, 72.0d);
        hcf.b(allocate, 72.0d);
        allocate.putInt(0);
        hcf.d(1, allocate);
        allocate.put((byte) (rof.b(this.n) & v18.d4));
        allocate.put(rof.a(this.n));
        int b = rof.b(this.n);
        while (b < 31) {
            b++;
            allocate.put((byte) 0);
        }
        hcf.d(24, allocate);
        hcf.d(65535, allocate);
        writableByteChannel.write((ByteBuffer) allocate.rewind());
        c(writableByteChannel);
    }

    @Override // a2, n01
    public final long getSize() {
        long b = b();
        return 78 + b + (b + 86 >= 4294967296L ? 16 : 8);
    }
}
