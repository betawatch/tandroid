// default package

import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ti5 extends qg0 {
    public final List d;
    public final long e;

    public ti5(long j, List list) {
        super(0L, list.size() - 1);
        this.e = j;
        this.d = list;
    }

    @Override // no6
    public final long a() {
        b();
        return this.e + ((gj5) this.d.get((int) this.c)).e;
    }

    @Override // no6
    public final long g() {
        b();
        gj5 gj5Var = (gj5) this.d.get((int) this.c);
        return this.e + gj5Var.e + gj5Var.c;
    }
}
