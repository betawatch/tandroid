// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public abstract class r81 extends oa {
    public final byte d;
    public final ArrayList e = new ArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    public r81(int i) {
        this.d = i;
    }

    public abstract void F();

    @Override // gi9
    public final int b() {
        return this.e.size();
    }

    @Override // gi9
    public final int d(int i) {
        return ((z81) this.e.get(i)).a;
    }
}
