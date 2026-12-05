// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class dn8 extends zr4 {
    public final mzb f;

    public dn8(nzb nzbVar) {
        super(nzbVar);
        this.f = new mzb();
    }

    @Override // zr4, nzb
    public final kzb f(int i, kzb kzbVar, boolean z) {
        nzb nzbVar = this.e;
        kzb f = nzbVar.f(i, kzbVar, z);
        if (!nzbVar.m(f.c, this.f, 0L).a()) {
            f.f = true;
            return f;
        }
        Object obj = kzbVar.a;
        Object obj2 = kzbVar.b;
        int i2 = kzbVar.c;
        long j = kzbVar.d;
        long j2 = kzbVar.e;
        ea eaVar = ea.c;
        f.h(obj, obj2, i2, j, j2, true);
        return f;
    }
}
