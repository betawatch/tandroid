// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public abstract class u81 extends oa {
    public final byte d;
    public final ArrayList e = new ArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    public u81(int i) {
        this.d = i;
    }

    public abstract void F();

    @Override // fg9
    public final int b() {
        return this.e.size();
    }

    @Override // fg9
    public final int d(int i) {
        return ((c91) this.e.get(i)).a;
    }
}
