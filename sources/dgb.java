// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
