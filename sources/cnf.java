// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class cnf extends hff {
    public final /* synthetic */ qof n;

    public cnf(qof qofVar) {
        this.n = qofVar;
    }

    @Override // hff
    public final String a() {
        qhf qhfVar = (qhf) this.n.a.get();
        return qhfVar == null ? "Completer object has been garbage collected, future will fail soon" : rw6.o("tag=[", String.valueOf(qhfVar.a), "]");
    }
}
