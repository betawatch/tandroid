// default package

import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class loc extends d4 {
    public int f;
    public int h;
    public String n;
    public final long[] r;

    public loc(String str) {
        super(str);
        this.n = "";
        this.r = new long[3];
    }

    @Override // b2, cz0
    public final void getBox(WritableByteChannel writableByteChannel) {
        writableByteChannel.write(d());
        ByteBuffer allocate = ByteBuffer.allocate(78);
        allocate.position(6);
        yve.d(1, allocate);
        yve.d(0, allocate);
        yve.d(0, allocate);
        long[] jArr = this.r;
        allocate.putInt((int) jArr[0]);
        allocate.putInt((int) jArr[1]);
        allocate.putInt((int) jArr[2]);
        yve.d(this.f, allocate);
        yve.d(this.h, allocate);
        yve.b(allocate, 72.0d);
        yve.b(allocate, 72.0d);
        allocate.putInt(0);
        yve.d(1, allocate);
        allocate.put((byte) (e8f.b(this.n) & nr7.d4));
        allocate.put(e8f.a(this.n));
        int b = e8f.b(this.n);
        while (b < 31) {
            b++;
            allocate.put((byte) 0);
        }
        yve.d(24, allocate);
        yve.d(65535, allocate);
        writableByteChannel.write((ByteBuffer) allocate.rewind());
        c(writableByteChannel);
    }

    @Override // b2, cz0
    public final long getSize() {
        long b = b();
        return 78 + b + (b + 86 >= 4294967296L ? 16 : 8);
    }
}
