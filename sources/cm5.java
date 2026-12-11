// default package

import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class cm5 extends ai0 {
    public final List d;
    public final long e;

    public cm5(long j, List list) {
        super(0L, list.size() - 1);
        this.e = j;
        this.d = list;
    }

    @Override // bs6
    public final long a() {
        b();
        return this.e + ((pm5) this.d.get((int) this.c)).e;
    }

    @Override // bs6
    public final long c() {
        b();
        pm5 pm5Var = (pm5) this.d.get((int) this.c);
        return this.e + pm5Var.e + pm5Var.c;
    }
}
