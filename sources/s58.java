// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s58 implements md {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x58 b;

    public /* synthetic */ s58(x58 x58Var, byte b) {
        this.a = b;
        this.b = x58Var;
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        x58 x58Var = this.b;
        switch (b) {
            case 0:
                x58Var.c(true);
                x58Var.R.N1(null, 0, true);
                break;
            default:
                x58Var.c(true);
                x58Var.R.finishFragment();
                break;
        }
    }
}
