// default package

import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class tk5 extends ph0 {
    public final List d;
    public final long e;

    public tk5(long j, List list) {
        super(0L, list.size() - 1);
        this.e = j;
        this.d = list;
    }

    @Override // rq6
    public final long a() {
        b();
        return this.e + ((gl5) this.d.get((int) this.c)).e;
    }

    @Override // rq6
    public final long i() {
        b();
        gl5 gl5Var = (gl5) this.d.get((int) this.c);
        return this.e + gl5Var.e + gl5Var.c;
    }
}
