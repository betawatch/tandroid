// default package

import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class bk5 extends ki0 {
    public final List d;
    public final long e;

    public bk5(long j, List list) {
        super(0L, list.size() - 1);
        this.e = j;
        this.d = list;
    }

    @Override // lq6
    public final long f() {
        a();
        return this.e + ((ok5) this.d.get((int) this.c)).e;
    }

    @Override // lq6
    public final long z() {
        a();
        ok5 ok5Var = (ok5) this.d.get((int) this.c);
        return this.e + ok5Var.e + ok5Var.c;
    }
}
