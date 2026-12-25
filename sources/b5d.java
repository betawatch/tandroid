// default package

import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class b5d extends d4 {
    public int f;
    public int h;
    public String n;
    public final long[] r;

    public b5d(String str) {
        super(str);
        this.n = "";
        this.r = new long[3];
    }

    @Override // a2, m11
    public final void getBox(WritableByteChannel writableByteChannel) {
        writableByteChannel.write(e());
        ByteBuffer allocate = ByteBuffer.allocate(78);
        allocate.position(6);
        odf.d(1, allocate);
        odf.d(0, allocate);
        odf.d(0, allocate);
        long[] jArr = this.r;
        allocate.putInt((int) jArr[0]);
        allocate.putInt((int) jArr[1]);
        allocate.putInt((int) jArr[2]);
        odf.d(this.f, allocate);
        odf.d(this.h, allocate);
        odf.b(allocate, 72.0d);
        odf.b(allocate, 72.0d);
        allocate.putInt(0);
        odf.d(1, allocate);
        allocate.put((byte) (ypf.b(this.n) & v28.d4));
        allocate.put(ypf.a(this.n));
        int b = ypf.b(this.n);
        while (b < 31) {
            b++;
            allocate.put((byte) 0);
        }
        odf.d(24, allocate);
        odf.d(65535, allocate);
        writableByteChannel.write((ByteBuffer) allocate.rewind());
        d(writableByteChannel);
    }

    @Override // a2, m11
    public final long getSize() {
        long b = b();
        return 78 + b + (b + 86 >= 4294967296L ? 16 : 8);
    }
}
