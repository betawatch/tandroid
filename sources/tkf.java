// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class tkf extends ycf {
    public final /* synthetic */ hmf n;

    public tkf(hmf hmfVar) {
        this.n = hmfVar;
    }

    @Override // ycf
    public final String a() {
        hff hffVar = (hff) this.n.a.get();
        return hffVar == null ? "Completer object has been garbage collected, future will fail soon" : te4.y("tag=[", String.valueOf(hffVar.a), "]");
    }
}
