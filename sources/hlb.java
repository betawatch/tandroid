// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class hlb implements oo4 {
    public final /* synthetic */ zlb a;

    public hlb(zlb zlbVar) {
        this.a = zlbVar;
    }

    @Override // oo4
    public final void setInvert(float f) {
        zlb zlbVar = this.a;
        bm.m3(zlbVar.n, f > 0.5f);
        bm.p3(zlbVar.n, f > 0.5f);
    }

    @Override // oo4
    public final void invalidate() {
    }
}
