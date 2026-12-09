// default package

import java.io.Serializable;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class s46 implements dw4, Serializable {
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    public s46(int i) {
        this.a = i;
    }

    @Override // dw4
    public final int getArity() {
        return this.a;
    }

    public final String toString() {
        vg9.a.getClass();
        return wg9.a(this);
    }
}
