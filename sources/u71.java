// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
