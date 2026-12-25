// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public abstract class ka1 extends oa {
    public final byte d;
    public final ArrayList e = new ArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    public ka1(int i) {
        this.d = i;
    }

    public abstract void F();

    @Override // zn9
    public final int b() {
        return this.e.size();
    }

    @Override // zn9
    public final int d(int i) {
        return ((ra1) this.e.get(i)).a;
    }
}
