// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class rdb implements ml4 {
    public final /* synthetic */ jeb a;

    public rdb(jeb jebVar) {
        this.a = jebVar;
    }

    @Override // ml4
    public final void setInvert(float f) {
        jeb jebVar = this.a;
        gl.k3(jebVar.n, f > 0.5f);
        gl.n3(jebVar.n, f > 0.5f);
    }

    @Override // ml4
    public final void invalidate() {
    }
}
