// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public abstract class j71 extends ka {
    public final byte d;
    public final ArrayList e = new ArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    public j71(int i) {
        this.d = i;
    }

    public abstract void F();

    @Override // r99
    public final int b() {
        return this.e.size();
    }

    @Override // r99
    public final int d(int i) {
        return ((q71) this.e.get(i)).a;
    }
}
