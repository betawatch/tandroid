// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class fa1 extends oa {
    public final byte d;
    public final ArrayList e = new ArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    public fa1(int i) {
        this.d = i;
    }

    public abstract void F();

    @Override // un9
    public final int b() {
        return this.e.size();
    }

    @Override // un9
    public final int d(int i) {
        return ((ma1) this.e.get(i)).a;
    }
}
