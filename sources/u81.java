// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public abstract class u81 extends oa {
    public final byte d;
    public final ArrayList e = new ArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    public u81(int i) {
        this.d = i;
    }

    public abstract void F();

    @Override // lg9
    public final int b() {
        return this.e.size();
    }

    @Override // lg9
    public final int d(int i) {
        return ((c91) this.e.get(i)).a;
    }
}
