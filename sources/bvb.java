// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class bvb implements mt4 {
    public final /* synthetic */ svb a;

    public bvb(svb svbVar) {
        this.a = svbVar;
    }

    @Override // mt4
    public final void setInvert(float f) {
        svb svbVar = this.a;
        cn.n3(svbVar.n, f > 0.5f);
        cn.q3(svbVar.n, f > 0.5f);
    }

    @Override // mt4
    public final void invalidate() {
    }
}
