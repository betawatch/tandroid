// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public abstract class r81 extends oa {
    public final byte d;
    public final ArrayList e = new ArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    public r81(int i) {
        this.d = i;
    }

    public abstract void F();

    @Override // mf9
    public final int b() {
        return this.e.size();
    }

    @Override // mf9
    public final int d(int i) {
        return ((z81) this.e.get(i)).a;
    }
}
