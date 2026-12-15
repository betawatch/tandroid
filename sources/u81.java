// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public abstract class u81 extends oa {
    public final byte d;
    public final ArrayList e = new ArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    public u81(int i) {
        this.d = i;
    }

    public abstract void F();

    @Override // ig9
    public final int b() {
        return this.e.size();
    }

    @Override // ig9
    public final int d(int i) {
        return ((c91) this.e.get(i)).a;
    }
}
