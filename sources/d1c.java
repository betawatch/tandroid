// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class d1c {
    public int a;
    public ByteBuffer b;
    public int c;
    public int d;

    public d1c() {
        if (ntf.J == null) {
            ntf.J = new ntf((byte) 29);
        }
    }

    public final int a(int i) {
        if (i < this.d) {
            return this.b.getShort(this.c + i);
        }
        return 0;
    }
}
