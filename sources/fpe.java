// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class fpe {
    public int a;
    public ByteBuffer b;
    public int c;
    public int d;

    public fpe() {
        if (ojf.b == null) {
            ojf.b = new ojf((byte) 0);
        }
    }

    public final int a(int i) {
        if (i < this.d) {
            return this.b.getShort(this.c + i);
        }
        return 0;
    }
}
