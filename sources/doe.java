// default package

import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class doe extends d4 {
    public int f;
    public int h;
    public String n;
    public final long[] r;

    public doe(String str) {
        super(str);
        this.n = "";
        this.r = new long[3];
    }

    @Override // a2, h11
    public final void getBox(WritableByteChannel writableByteChannel) {
        writableByteChannel.write(e());
        ByteBuffer allocate = ByteBuffer.allocate(78);
        allocate.position(6);
        swg.d(1, allocate);
        swg.d(0, allocate);
        swg.d(0, allocate);
        long[] jArr = this.r;
        allocate.putInt((int) jArr[0]);
        allocate.putInt((int) jArr[1]);
        allocate.putInt((int) jArr[2]);
        swg.d(this.f, allocate);
        swg.d(this.h, allocate);
        swg.b(allocate, 72.0d);
        swg.b(allocate, 72.0d);
        allocate.putInt(0);
        swg.d(1, allocate);
        allocate.put((byte) (f9h.b(this.n) & q28.d4));
        allocate.put(f9h.a(this.n));
        int b = f9h.b(this.n);
        while (b < 31) {
            b++;
            allocate.put((byte) 0);
        }
        swg.d(24, allocate);
        swg.d(65535, allocate);
        writableByteChannel.write((ByteBuffer) allocate.rewind());
        d(writableByteChannel);
    }

    @Override // a2, h11
    public final long getSize() {
        long b = b();
        return 78 + b + (b + 86 >= 4294967296L ? 16 : 8);
    }
}
