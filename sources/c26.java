// default package

import java.io.Serializable;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class c26 implements qu4, Serializable {
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    public c26(int i) {
        this.a = i;
    }

    @Override // qu4
    public final int getArity() {
        return this.a;
    }

    public final String toString() {
        md9.a.getClass();
        return nd9.a(this);
    }
}
