// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class ga1 extends oa {
    public final byte d;
    public final ArrayList e = new ArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    public ga1(int i) {
        this.d = i;
    }

    public abstract void F();

    @Override // to9
    public final int b() {
        return this.e.size();
    }

    @Override // to9
    public final int d(int i) {
        return ((na1) this.e.get(i)).a;
    }
}
