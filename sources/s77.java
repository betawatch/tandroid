// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class s77 {
    public final wk a;
    public final long b;

    public s77(wk wkVar, long j) {
        this.a = wkVar;
        this.b = j;
    }

    public static s77 a() {
        return new s77(wk.h(0L, xk.a), 0L);
    }

    public static s77 b(g1d g1dVar) {
        return g1dVar == null ? a() : new s77(wk.m(g1dVar.price), g1dVar.schedule_date);
    }

    public final g1d c() {
        g1d g1dVar = new g1d();
        wk wkVar = this.a;
        if (wkVar != null && !wkVar.l()) {
            g1dVar.price = wkVar.q();
        }
        long j = this.b;
        if (j > 0) {
            g1dVar.schedule_date = (int) j;
            g1dVar.flags |= 1;
        }
        return g1dVar;
    }
}
