// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class dgb implements om4 {
    public final /* synthetic */ vgb a;

    public dgb(vgb vgbVar) {
        this.a = vgbVar;
    }

    @Override // om4
    public final void setInvert(float f) {
        vgb vgbVar = this.a;
        gl.k3(vgbVar.n, f > 0.5f);
        gl.n3(vgbVar.n, f > 0.5f);
    }

    @Override // om4
    public final void invalidate() {
    }
}
