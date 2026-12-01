// default package

import java.io.Serializable;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
