// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class kpe {
    public int a;
    public ByteBuffer b;
    public int c;
    public int d;

    public kpe() {
        if (njf.b == null) {
            njf.b = new njf((byte) 0);
        }
    }

    public final int a(int i) {
        if (i < this.d) {
            return this.b.getShort(this.c + i);
        }
        return 0;
    }
}
