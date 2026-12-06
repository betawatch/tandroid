// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class kn8 extends bs4 {
    public final tzb f;

    public kn8(uzb uzbVar) {
        super(uzbVar);
        this.f = new tzb();
    }

    @Override // bs4, uzb
    public final rzb f(int i, rzb rzbVar, boolean z) {
        uzb uzbVar = this.e;
        rzb f = uzbVar.f(i, rzbVar, z);
        if (!uzbVar.m(f.c, this.f, 0L).a()) {
            f.f = true;
            return f;
        }
        Object obj = rzbVar.a;
        Object obj2 = rzbVar.b;
        int i2 = rzbVar.c;
        long j = rzbVar.d;
        long j2 = rzbVar.e;
        ga gaVar = ga.c;
        f.h(obj, obj2, i2, j, j2, true);
        return f;
    }
}
