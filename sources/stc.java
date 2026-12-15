// default package

import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class stc extends d4 {
    public int f;
    public int h;
    public String n;
    public final long[] r;

    public stc(String str) {
        super(str);
        this.n = "";
        this.r = new long[3];
    }

    @Override // b2, zz0
    public final void getBox(WritableByteChannel writableByteChannel) {
        writableByteChannel.write(d());
        ByteBuffer allocate = ByteBuffer.allocate(78);
        allocate.position(6);
        j1f.d(1, allocate);
        j1f.d(0, allocate);
        j1f.d(0, allocate);
        long[] jArr = this.r;
        allocate.putInt((int) jArr[0]);
        allocate.putInt((int) jArr[1]);
        allocate.putInt((int) jArr[2]);
        j1f.d(this.f, allocate);
        j1f.d(this.h, allocate);
        j1f.b(allocate, 72.0d);
        j1f.b(allocate, 72.0d);
        allocate.putInt(0);
        j1f.d(1, allocate);
        allocate.put((byte) (vdf.b(this.n) & sv7.d4));
        allocate.put(vdf.a(this.n));
        int b = vdf.b(this.n);
        while (b < 31) {
            b++;
            allocate.put((byte) 0);
        }
        j1f.d(24, allocate);
        j1f.d(65535, allocate);
        writableByteChannel.write((ByteBuffer) allocate.rewind());
        c(writableByteChannel);
    }

    @Override // b2, zz0
    public final long getSize() {
        long b = b();
        return 78 + b + (b + 86 >= 4294967296L ? 16 : 8);
    }
}
