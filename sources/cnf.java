// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
