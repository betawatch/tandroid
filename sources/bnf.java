// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class bnf extends gff {
    public final /* synthetic */ pof n;

    public bnf(pof pofVar) {
        this.n = pofVar;
    }

    @Override // gff
    public final String a() {
        phf phfVar = (phf) this.n.a.get();
        return phfVar == null ? "Completer object has been garbage collected, future will fail soon" : sw6.o("tag=[", String.valueOf(phfVar.a), "]");
    }
}
