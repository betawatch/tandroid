// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class t40 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vj2 b;
    public final /* synthetic */ kc3 c;

    public /* synthetic */ t40(vj2 vj2Var, kc3 kc3Var, byte b) {
        this.a = b;
        this.b = vj2Var;
        this.c = kc3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                vj2 vj2Var = this.b;
                kc3 kc3Var = this.c;
                synchronized (kc3Var) {
                }
                x40 x40Var = (x40) vj2Var.c;
                String str = gmc.a;
                zc3 zc3Var = ((j94) x40Var).a.s;
                ok R = zc3Var.R((w57) zc3Var.d.e);
                zc3Var.V(R, 1013, new vc3(R, kc3Var, (byte) 15));
                break;
            default:
                vj2 vj2Var2 = this.b;
                kc3 kc3Var2 = this.c;
                x40 x40Var2 = (x40) vj2Var2.c;
                String str2 = gmc.a;
                zc3 zc3Var2 = ((j94) x40Var2).a.s;
                ok U = zc3Var2.U();
                zc3Var2.V(U, 1007, new vc3(U, kc3Var2, (byte) 10));
                break;
        }
    }
}
