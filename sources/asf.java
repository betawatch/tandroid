// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class asf extends ekf {
    public final /* synthetic */ otf n;

    public asf(otf otfVar) {
        this.n = otfVar;
    }

    @Override // ekf
    public final String a() {
        nmf nmfVar = (nmf) this.n.a.get();
        return nmfVar == null ? "Completer object has been garbage collected, future will fail soon" : go4.x("tag=[", String.valueOf(nmfVar.a), "]");
    }
}
