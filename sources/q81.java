// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class q81 extends oa {
    public final byte d;
    public final ArrayList e = new ArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    public q81(int i) {
        this.d = i;
    }

    public abstract void F();

    @Override // vb9
    public final int b() {
        return this.e.size();
    }

    @Override // vb9
    public final int d(int i) {
        return ((x81) this.e.get(i)).a;
    }
}
