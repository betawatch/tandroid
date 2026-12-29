// default package

import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class fn5 extends qi0 {
    public final List d;
    public final long e;

    public fn5(long j, List list) {
        super(0L, list.size() - 1);
        this.e = j;
        this.d = list;
    }

    @Override // iu6
    public final long i() {
        a();
        return this.e + ((sn5) this.d.get((int) this.c)).e;
    }

    @Override // iu6
    public final long k() {
        a();
        sn5 sn5Var = (sn5) this.d.get((int) this.c);
        return this.e + sn5Var.e + sn5Var.c;
    }
}
