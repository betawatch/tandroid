// default package

import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class px9 extends b2 {
    public px9() {
        super("stsd");
    }

    @Override // b2, cz0
    public final void getBox(WritableByteChannel writableByteChannel) {
        writableByteChannel.write(d());
        ByteBuffer allocate = ByteBuffer.allocate(8);
        zve.f(0, allocate);
        zve.e(0, allocate);
        allocate.putInt(this.b.size());
        writableByteChannel.write((ByteBuffer) allocate.rewind());
        c(writableByteChannel);
    }

    @Override // b2, cz0
    public final long getSize() {
        long b = b();
        return 8 + b + (b + 16 >= 4294967296L ? 16 : 8);
    }
}
