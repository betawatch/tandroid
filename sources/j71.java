// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class j71 extends la {
    public final byte d;
    public final ArrayList e = new ArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    public j71(int i) {
        this.d = i;
    }

    public abstract void F();

    @Override // xa9
    public final int b() {
        return this.e.size();
    }

    @Override // xa9
    public final int d(int i) {
        return ((q71) this.e.get(i)).a;
    }
}
