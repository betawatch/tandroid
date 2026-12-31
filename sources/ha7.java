// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ha7 {
    public final wk a;
    public final long b;

    public ha7(wk wkVar, long j) {
        this.a = wkVar;
        this.b = j;
    }

    public static ha7 a() {
        return new ha7(wk.h(0L, xk.a), 0L);
    }

    public static ha7 b(b1d b1dVar) {
        return b1dVar == null ? a() : new ha7(wk.m(b1dVar.price), b1dVar.schedule_date);
    }

    public final b1d c() {
        b1d b1dVar = new b1d();
        wk wkVar = this.a;
        if (wkVar != null && !wkVar.l()) {
            b1dVar.price = wkVar.q();
        }
        long j = this.b;
        if (j > 0) {
            b1dVar.schedule_date = (int) j;
            b1dVar.flags |= 1;
        }
        return b1dVar;
    }
}
