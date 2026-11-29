// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class i81 extends la {
    public final byte d;
    public final ArrayList e = new ArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    public i81(int i) {
        this.d = i;
    }

    public abstract void F();

    @Override // aa9
    public final int b() {
        return this.e.size();
    }

    @Override // aa9
    public final int d(int i) {
        return ((q81) this.e.get(i)).a;
    }
}
