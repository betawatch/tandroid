// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class ma1 extends oa {
    public final byte d;
    public final ArrayList e = new ArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    public ma1(int i) {
        this.d = i;
    }

    public abstract void F();

    @Override // zo9
    public final int b() {
        return this.e.size();
    }

    @Override // zo9
    public final int d(int i) {
        return ((ta1) this.e.get(i)).a;
    }
}
