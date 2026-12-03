// default package

import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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

    @Override // b2, oz0
    public final void getBox(WritableByteChannel writableByteChannel) {
        writableByteChannel.write(d());
        ByteBuffer allocate = ByteBuffer.allocate(78);
        allocate.position(6);
        xwe.d(1, allocate);
        xwe.d(0, allocate);
        xwe.d(0, allocate);
        long[] jArr = this.r;
        allocate.putInt((int) jArr[0]);
        allocate.putInt((int) jArr[1]);
        allocate.putInt((int) jArr[2]);
        xwe.d(this.f, allocate);
        xwe.d(this.h, allocate);
        xwe.b(allocate, 72.0d);
        xwe.b(allocate, 72.0d);
        allocate.putInt(0);
        xwe.d(1, allocate);
        allocate.put((byte) (f9f.b(this.n) & es7.d4));
        allocate.put(f9f.a(this.n));
        int b = f9f.b(this.n);
        while (b < 31) {
            b++;
            allocate.put((byte) 0);
        }
        xwe.d(24, allocate);
        xwe.d(65535, allocate);
        writableByteChannel.write((ByteBuffer) allocate.rewind());
        c(writableByteChannel);
    }

    @Override // b2, oz0
    public final long getSize() {
        long b = b();
        return 78 + b + (b + 86 >= 4294967296L ? 16 : 8);
    }
}
