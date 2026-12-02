// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
