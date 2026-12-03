// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class bof extends ggf {
    public final /* synthetic */ ppf n;

    public bof(ppf ppfVar) {
        this.n = ppfVar;
    }

    @Override // ggf
    public final String a() {
        pif pifVar = (pif) this.n.a.get();
        return pifVar == null ? "Completer object has been garbage collected, future will fail soon" : en4.x("tag=[", String.valueOf(pifVar.a), "]");
    }
}
