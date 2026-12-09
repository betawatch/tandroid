// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class pqf extends uif {
    public final /* synthetic */ dsf n;

    public pqf(dsf dsfVar) {
        this.n = dsfVar;
    }

    @Override // uif
    public final String a() {
        dlf dlfVar = (dlf) this.n.a.get();
        return dlfVar == null ? "Completer object has been garbage collected, future will fail soon" : bh4.y("tag=[", String.valueOf(dlfVar.a), "]");
    }
}
