// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class u2g extends zuf {
    public final /* synthetic */ i4g n;

    public u2g(i4g i4gVar) {
        this.n = i4gVar;
    }

    @Override // zuf
    public final String a() {
        hxf hxfVar = (hxf) this.n.a.get();
        return hxfVar == null ? "Completer object has been garbage collected, future will fail soon" : ny6.m("tag=[", String.valueOf(hxfVar.a), "]");
    }
}
