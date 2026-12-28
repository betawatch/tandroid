// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class b91 extends ma {
    public final byte d;
    public final ArrayList e = new ArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    public b91(int i) {
        this.d = i;
    }

    public abstract void F();

    @Override // of9
    public final int b() {
        return this.e.size();
    }

    @Override // of9
    public final int d(int i) {
        return ((i91) this.e.get(i)).a;
    }
}
