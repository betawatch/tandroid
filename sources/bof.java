// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class bof extends ggf {
    public final /* synthetic */ ppf n;

    public bof(ppf ppfVar) {
        this.n = ppfVar;
    }

    @Override // ggf
    public final String a() {
        pif pifVar = (pif) this.n.a.get();
        return pifVar == null ? "Completer object has been garbage collected, future will fail soon" : ig4.y("tag=[", String.valueOf(pifVar.a), "]");
    }
}
