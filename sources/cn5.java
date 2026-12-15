// default package

import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class cn5 extends ai0 {
    public final List d;
    public final long e;

    public cn5(long j, List list) {
        super(0L, list.size() - 1);
        this.e = j;
        this.d = list;
    }

    @Override // bt6
    public final long a() {
        b();
        return this.e + ((pn5) this.d.get((int) this.c)).e;
    }

    @Override // bt6
    public final long d() {
        b();
        pn5 pn5Var = (pn5) this.d.get((int) this.c);
        return this.e + pn5Var.e + pn5Var.c;
    }
}
