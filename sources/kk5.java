// default package

import java.util.List;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class kk5 extends oh0 {
    public final List d;
    public final long e;

    public kk5(long j, List list) {
        super(0L, list.size() - 1);
        this.e = j;
        this.d = list;
    }

    @Override // fq6
    public final long a() {
        b();
        return this.e + ((yk5) this.d.get((int) this.c)).e;
    }

    @Override // fq6
    public final long i() {
        b();
        yk5 yk5Var = (yk5) this.d.get((int) this.c);
        return this.e + yk5Var.e + yk5Var.c;
    }
}
