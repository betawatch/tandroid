// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class m81 extends na {
    public final byte d;
    public final ArrayList e = new ArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    public m81(int i) {
        this.d = i;
    }

    public abstract void F();

    @Override // ie9
    public final int b() {
        return this.e.size();
    }

    @Override // ie9
    public final int d(int i) {
        return ((t81) this.e.get(i)).a;
    }
}
