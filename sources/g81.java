// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public abstract class g81 extends la {
    public final byte d;
    public final ArrayList e = new ArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    public g81(int i) {
        this.d = i;
    }

    public abstract void F();

    @Override // rc9
    public final int b() {
        return this.e.size();
    }

    @Override // rc9
    public final int d(int i) {
        return ((n81) this.e.get(i)).a;
    }
}
