// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class ac0 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lc0 b;

    public /* synthetic */ ac0(lc0 lc0Var, byte b) {
        this.a = b;
        this.b = lc0Var;
    }

    @Override // d6
    public final void b(int i) {
        byte b = this.a;
        lc0 lc0Var = this.b;
        switch (b) {
            case 0:
                if (i == -1) {
                    lc0Var.i0();
                    break;
                }
                break;
            default:
                if (i == -1) {
                    lc0Var.i0();
                }
                if (i == 1) {
                    lc0Var.k0();
                    break;
                }
                break;
        }
    }
}
