// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class fkd {
    public int a;
    public ByteBuffer b;
    public int c;
    public int d;

    public fkd() {
        if (nch.J == null) {
            nch.J = new nch((byte) 29);
        }
    }

    public final int a(int i) {
        if (i < this.d) {
            return this.b.getShort(this.c + i);
        }
        return 0;
    }
}
