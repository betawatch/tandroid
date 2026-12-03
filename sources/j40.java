// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class j40 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ aj2 b;
    public final /* synthetic */ kj5 c;

    public /* synthetic */ j40(aj2 aj2Var, kj5 kj5Var, byte b) {
        this.a = b;
        this.b = aj2Var;
        this.c = kj5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kj5 kj5Var = this.c;
        aj2 aj2Var = this.b;
        switch (b) {
            case 0:
                l40 l40Var = (l40) aj2Var.c;
                String str = hic.a;
                dc3 dc3Var = ((o84) l40Var).a.s;
                bk U = dc3Var.U();
                dc3Var.V(U, 1032, new cc3(U, kj5Var, (byte) 7));
                break;
            default:
                l40 l40Var2 = (l40) aj2Var.c;
                String str2 = hic.a;
                dc3 dc3Var2 = ((o84) l40Var2).a.s;
                bk U2 = dc3Var2.U();
                dc3Var2.V(U2, 1031, new zb3(U2, kj5Var, (byte) 20));
                break;
        }
    }
}
