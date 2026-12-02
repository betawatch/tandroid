// default package

import java.io.Serializable;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
