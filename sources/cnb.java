// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public abstract class cnb {
    public int a;
    public ByteBuffer b;
    public int c;
    public int d;

    public cnb() {
        if (xff.F == null) {
            xff.F = new xff((byte) 28);
        }
    }

    public final int a(int i) {
        if (i < this.d) {
            return this.b.getShort(this.c + i);
        }
        return 0;
    }
}
