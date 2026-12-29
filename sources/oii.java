// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class oii extends tai {
    public final /* synthetic */ cki n;

    public oii(cki ckiVar) {
        this.n = ckiVar;
    }

    @Override // tai
    public final String a() {
        bdi bdiVar = (bdi) this.n.a.get();
        return bdiVar == null ? "Completer object has been garbage collected, future will fail soon" : zt6.o("tag=[", String.valueOf(bdiVar.a), "]");
    }
}
