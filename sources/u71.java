// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public abstract class u71 extends ka {
    public final byte d;
    public final ArrayList e = new ArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    public u71(int i) {
        this.d = i;
    }

    public abstract void F();

    @Override // bc9
    public final int b() {
        return this.e.size();
    }

    @Override // bc9
    public final int d(int i) {
        return ((b81) this.e.get(i)).a;
    }
}
