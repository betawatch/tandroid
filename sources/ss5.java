// default package

import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ss5 extends jj0 {
    public final List d;
    public final long e;

    public ss5(long j, List list) {
        super(0L, list.size() - 1);
        this.e = j;
        this.d = list;
    }

    @Override // zz6
    public final long j0() {
        a();
        ft5 ft5Var = (ft5) this.d.get((int) this.c);
        return this.e + ft5Var.e + ft5Var.c;
    }

    @Override // zz6
    public final long y() {
        a();
        return this.e + ((ft5) this.d.get((int) this.c)).e;
    }
}
