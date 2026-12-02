// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
