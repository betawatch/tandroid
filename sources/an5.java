// default package

import java.util.List;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class an5 extends ai0 {
    public final List d;
    public final long e;

    public an5(long j, List list) {
        super(0L, list.size() - 1);
        this.e = j;
        this.d = list;
    }

    @Override // zs6
    public final long a() {
        b();
        return this.e + ((nn5) this.d.get((int) this.c)).e;
    }

    @Override // zs6
    public final long d() {
        b();
        nn5 nn5Var = (nn5) this.d.get((int) this.c);
        return this.e + nn5Var.e + nn5Var.c;
    }
}
