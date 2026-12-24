// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class fe6 {
    public final ce6 a;
    public final nqc b = new nqc(0.0f);
    public final nqc c = new nqc(0.0f);
    public final nqc d = new nqc(0.0f);
    public final nqc e = new nqc(0.0f);
    public final nqc f = new nqc(0.0f);
    public final nqc g = new nqc(0.0f);

    public fe6(ge6 ge6Var, ce6 ce6Var) {
        this.a = ce6Var;
    }

    public final void a(int i, boolean z) {
        nqc nqcVar = this.c;
        nqc nqcVar2 = this.b;
        if (z) {
            nqcVar2.c = i;
            nqcVar.c = i > 0 ? 1.0f : 0.0f;
        } else {
            nqcVar2.d(i);
            nqcVar.d(i > 0 ? 1.0f : 0.0f);
        }
    }
}
