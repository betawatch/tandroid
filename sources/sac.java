// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
