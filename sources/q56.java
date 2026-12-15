// default package

import java.io.Serializable;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class q56 implements tw4, Serializable {
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    public q56(int i) {
        this.a = i;
    }

    @Override // tw4
    public final int getArity() {
        return this.a;
    }

    public final String toString() {
        uh9.a.getClass();
        return vh9.a(this);
    }
}
