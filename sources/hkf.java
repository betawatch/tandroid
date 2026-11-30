// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class hkf extends mcf {
    public final /* synthetic */ vlf n;

    public hkf(vlf vlfVar) {
        this.n = vlfVar;
    }

    @Override // mcf
    public final String a() {
        vef vefVar = (vef) this.n.a.get();
        return vefVar == null ? "Completer object has been garbage collected, future will fail soon" : me4.y("tag=[", String.valueOf(vefVar.a), "]");
    }
}
