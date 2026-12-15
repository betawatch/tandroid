// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ksf extends okf {
    public final /* synthetic */ ytf n;

    public ksf(ytf ytfVar) {
        this.n = ytfVar;
    }

    @Override // okf
    public final String a() {
        xmf xmfVar = (xmf) this.n.a.get();
        return xmfVar == null ? "Completer object has been garbage collected, future will fail soon" : io4.x("tag=[", String.valueOf(xmfVar.a), "]");
    }
}
