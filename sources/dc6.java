// default package

import java.io.Serializable;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class dc6 implements a25, Serializable {
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    public dc6(int i) {
        this.a = i;
    }

    @Override // a25
    public final int getArity() {
        return this.a;
    }

    public final String toString() {
        iq9.a.getClass();
        return jq9.a(this);
    }
}
