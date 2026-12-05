// default package

import java.io.Serializable;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class h36 implements tv4, Serializable {
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    public h36(int i) {
        this.a = i;
    }

    @Override // tv4
    public final int getArity() {
        return this.a;
    }

    public final String toString() {
        hf9.a.getClass();
        return if9.a(this);
    }
}
