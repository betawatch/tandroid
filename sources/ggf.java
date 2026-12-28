// default package

import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ggf extends d4 {
    public int f;
    public int h;
    public String n;
    public final long[] r;

    public ggf(String str) {
        super(str);
        this.n = "";
        this.r = new long[3];
    }

    @Override // a2, g01
    public final void getBox(WritableByteChannel writableByteChannel) {
        writableByteChannel.write(e());
        ByteBuffer allocate = ByteBuffer.allocate(78);
        allocate.position(6);
        mph.d(1, allocate);
        mph.d(0, allocate);
        mph.d(0, allocate);
        long[] jArr = this.r;
        allocate.putInt((int) jArr[0]);
        allocate.putInt((int) jArr[1]);
        allocate.putInt((int) jArr[2]);
        mph.d(this.f, allocate);
        mph.d(this.h, allocate);
        mph.b(allocate, 72.0d);
        mph.b(allocate, 72.0d);
        allocate.putInt(0);
        mph.d(1, allocate);
        allocate.put((byte) (q1i.b(this.n) & yv7.d4));
        allocate.put(q1i.a(this.n));
        int b = q1i.b(this.n);
        while (b < 31) {
            b++;
            allocate.put((byte) 0);
        }
        mph.d(24, allocate);
        mph.d(65535, allocate);
        writableByteChannel.write((ByteBuffer) allocate.rewind());
        d(writableByteChannel);
    }

    @Override // a2, g01
    public final long getSize() {
        long b = b();
        return 78 + b + (b + 86 >= 4294967296L ? 16 : 8);
    }
}
