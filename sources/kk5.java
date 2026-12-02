// default package

import java.util.List;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
