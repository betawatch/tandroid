// default package

import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class qs5 extends jj0 {
    public final List d;
    public final long e;

    public qs5(long j, List list) {
        super(0L, list.size() - 1);
        this.e = j;
        this.d = list;
    }

    @Override // lz6
    public final long i0() {
        a();
        dt5 dt5Var = (dt5) this.d.get((int) this.c);
        return this.e + dt5Var.e + dt5Var.c;
    }

    @Override // lz6
    public final long y() {
        a();
        return this.e + ((dt5) this.d.get((int) this.c)).e;
    }
}
