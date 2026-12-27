// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class moh extends sgh {
    public final /* synthetic */ aqh n;

    public moh(aqh aqhVar) {
        this.n = aqhVar;
    }

    @Override // sgh
    public final String a() {
        ajh ajhVar = (ajh) this.n.a.get();
        return ajhVar == null ? "Completer object has been garbage collected, future will fail soon" : qz6.n("tag=[", String.valueOf(ajhVar.a), "]");
    }
}
