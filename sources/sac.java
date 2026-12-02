// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class sac implements vra {
    public int a;
    public boolean b;
    public final /* synthetic */ tac c;

    public sac(tac tacVar) {
        this.c = tacVar;
    }

    @Override // vra
    public final void M(int i, boolean z) {
        if (this.a == i && this.b == z) {
            return;
        }
        this.a = i;
        this.b = z;
        if (i > gl.M(20.0f)) {
            tac tacVar = this.c;
            if (tacVar.n0) {
                return;
            }
            tacVar.u0.p0 = false;
            tacVar.n0 = true;
        }
    }
}
