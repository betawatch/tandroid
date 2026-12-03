// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class cof extends hgf {
    public final /* synthetic */ qpf n;

    public cof(qpf qpfVar) {
        this.n = qpfVar;
    }

    @Override // hgf
    public final String a() {
        qif qifVar = (qif) this.n.a.get();
        return qifVar == null ? "Completer object has been garbage collected, future will fail soon" : jg4.y("tag=[", String.valueOf(qifVar.a), "]");
    }
}
