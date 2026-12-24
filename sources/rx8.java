// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class rx8 extends vx4 {
    public final vcc f;

    public rx8(wcc wccVar) {
        super(wccVar);
        this.f = new vcc();
    }

    @Override // vx4, wcc
    public final tcc f(int i, tcc tccVar, boolean z) {
        wcc wccVar = this.e;
        tcc f = wccVar.f(i, tccVar, z);
        if (!wccVar.m(f.c, this.f, 0L).a()) {
            f.f = true;
            return f;
        }
        Object obj = tccVar.a;
        Object obj2 = tccVar.b;
        int i2 = tccVar.c;
        long j = tccVar.d;
        long j2 = tccVar.e;
        ha haVar = ha.c;
        f.h(obj, obj2, i2, j, j2, true);
        return f;
    }
}
