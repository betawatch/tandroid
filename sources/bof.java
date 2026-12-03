// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
