// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
