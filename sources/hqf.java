// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class hqf extends mif {
    public final /* synthetic */ vrf n;

    public hqf(vrf vrfVar) {
        this.n = vrfVar;
    }

    @Override // mif
    public final String a() {
        vkf vkfVar = (vkf) this.n.a.get();
        return vkfVar == null ? "Completer object has been garbage collected, future will fail soon" : ah4.y("tag=[", String.valueOf(vkfVar.a), "]");
    }
}
