// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class flb implements oo4 {
    public final /* synthetic */ xlb a;

    public flb(xlb xlbVar) {
        this.a = xlbVar;
    }

    @Override // oo4
    public final void setInvert(float f) {
        xlb xlbVar = this.a;
        bm.m3(xlbVar.n, f > 0.5f);
        bm.p3(xlbVar.n, f > 0.5f);
    }

    @Override // oo4
    public final void invalidate() {
    }
}
