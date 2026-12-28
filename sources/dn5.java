// default package

import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class dn5 extends qi0 {
    public final List d;
    public final long e;

    public dn5(long j, List list) {
        super(0L, list.size() - 1);
        this.e = j;
        this.d = list;
    }

    @Override // bt6
    public final long i() {
        a();
        return this.e + ((qn5) this.d.get((int) this.c)).e;
    }

    @Override // bt6
    public final long k() {
        a();
        qn5 qn5Var = (qn5) this.d.get((int) this.c);
        return this.e + qn5Var.e + qn5Var.c;
    }
}
