// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public abstract class u81 extends oa {
    public final byte d;
    public final ArrayList e = new ArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    public u81(int i) {
        this.d = i;
    }

    public abstract void F();

    @Override // jg9
    public final int b() {
        return this.e.size();
    }

    @Override // jg9
    public final int d(int i) {
        return ((c91) this.e.get(i)).a;
    }
}
