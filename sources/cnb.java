// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
