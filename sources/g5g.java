// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class g5g extends mxf {
    public final /* synthetic */ u6g n;

    public g5g(u6g u6gVar) {
        this.n = u6gVar;
    }

    @Override // mxf
    public final String a() {
        uzf uzfVar = (uzf) this.n.a.get();
        return uzfVar == null ? "Completer object has been garbage collected, future will fail soon" : yz6.m("tag=[", String.valueOf(uzfVar.a), "]");
    }
}
