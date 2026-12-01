// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
