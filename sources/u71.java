// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
