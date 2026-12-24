// default package

import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class b2 extends ii0 implements vz0 {
    public ii0 d;
    public final String e;

    public b2(String str) {
        this.a = null;
        this.b = new ArrayList();
        this.e = str;
    }

    public final ByteBuffer e() {
        ByteBuffer wrap;
        long size = getSize();
        String str = this.e;
        if (size >= 4294967296L) {
            byte[] bArr = new byte[16];
            bArr[3] = 1;
            bArr[4] = str.getBytes()[0];
            bArr[5] = str.getBytes()[1];
            bArr[6] = str.getBytes()[2];
            bArr[7] = str.getBytes()[3];
            wrap = ByteBuffer.wrap(bArr);
            wrap.position(8);
            wrap.putLong(getSize());
        } else {
            wrap = ByteBuffer.wrap(new byte[]{0, 0, 0, 0, str.getBytes()[0], str.getBytes()[1], str.getBytes()[2], str.getBytes()[3]});
            wrap.putInt((int) getSize());
        }
        wrap.rewind();
        return wrap;
    }

    @Override // vz0
    public void getBox(WritableByteChannel writableByteChannel) {
        writableByteChannel.write(e());
        d(writableByteChannel);
    }

    @Override // vz0
    public final dy2 getParent() {
        return this.d;
    }

    @Override // vz0
    public long getSize() {
        long b = b();
        return b + (8 + b >= 4294967296L ? 16 : 8);
    }

    @Override // vz0
    public final String getType() {
        return this.e;
    }

    @Override // vz0
    public final void setParent(dy2 dy2Var) {
        this.d = (ii0) dy2Var;
    }
}
