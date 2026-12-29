// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class c91 extends ma {
    public final byte d;
    public final ArrayList e = new ArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    public c91(int i) {
        this.d = i;
    }

    public abstract void F();

    @Override // gh9
    public final int b() {
        return this.e.size();
    }

    @Override // gh9
    public final int d(int i) {
        return ((j91) this.e.get(i)).a;
    }
}
