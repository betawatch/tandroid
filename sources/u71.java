// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public abstract class u71 extends ka {
    public final byte d;
    public final ArrayList e = new ArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    public u71(int i) {
        this.d = i;
    }

    public abstract void F();

    @Override // cc9
    public final int b() {
        return this.e.size();
    }

    @Override // cc9
    public final int d(int i) {
        return ((b81) this.e.get(i)).a;
    }
}
