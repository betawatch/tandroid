// default package

import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class fsf extends f4 {
    public int f;
    public int h;
    public String n;
    public final long[] r;

    public fsf(String str) {
        super(str);
        this.n = "";
        this.r = new long[3];
    }

    @Override // a2, qz0
    public final void getBox(WritableByteChannel writableByteChannel) {
        writableByteChannel.write(e());
        ByteBuffer allocate = ByteBuffer.allocate(78);
        allocate.position(6);
        o1i.d(1, allocate);
        o1i.d(0, allocate);
        o1i.d(0, allocate);
        long[] jArr = this.r;
        allocate.putInt((int) jArr[0]);
        allocate.putInt((int) jArr[1]);
        allocate.putInt((int) jArr[2]);
        o1i.d(this.f, allocate);
        o1i.d(this.h, allocate);
        o1i.b(allocate, 72.0d);
        o1i.b(allocate, 72.0d);
        allocate.putInt(0);
        o1i.d(1, allocate);
        allocate.put((byte) (afi.b(this.n) & jq7.d4));
        allocate.put(afi.a(this.n));
        int b = afi.b(this.n);
        while (b < 31) {
            b++;
            allocate.put((byte) 0);
        }
        o1i.d(24, allocate);
        o1i.d(65535, allocate);
        writableByteChannel.write((ByteBuffer) allocate.rewind());
        d(writableByteChannel);
    }

    @Override // a2, qz0
    public final long getSize() {
        long b = b();
        return 78 + b + (b + 86 >= 4294967296L ? 16 : 8);
    }
}
