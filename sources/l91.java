// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class l91 extends oa {
    public final byte d;
    public final ArrayList e = new ArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    public l91(int i) {
        this.d = i;
    }

    public abstract void F();

    @Override // gn9
    public final int b() {
        return this.e.size();
    }

    @Override // gn9
    public final int d(int i) {
        return ((t91) this.e.get(i)).a;
    }
}
