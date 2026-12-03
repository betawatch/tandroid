// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public abstract class h81 extends la {
    public final byte d;
    public final ArrayList e = new ArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    public h81(int i) {
        this.d = i;
    }

    public abstract void F();

    @Override // sc9
    public final int b() {
        return this.e.size();
    }

    @Override // sc9
    public final int d(int i) {
        return ((o81) this.e.get(i)).a;
    }
}
