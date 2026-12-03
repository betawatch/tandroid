// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fa7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ua7 b;

    public /* synthetic */ fa7(ua7 ua7Var, byte b) {
        this.a = b;
        this.b = ua7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        ua7 ua7Var = this.b;
        switch (b) {
            case 0:
                ua7Var.l();
                break;
            case 1:
                ua7Var.getClass();
                eva.f(false);
                eva evaVar = ua7Var.i0;
                if (evaVar != null) {
                    evaVar.b(ua7Var.F);
                }
                pl.e3(new fa7(ua7Var, b2));
                break;
            case 2:
                eva.f(false);
                eva evaVar2 = ua7Var.i0;
                if (evaVar2 != null) {
                    evaVar2.b(ua7Var.F);
                }
                pl.e3(new fa7(ua7Var, (byte) 3));
                break;
            default:
                ua7Var.k();
                break;
        }
    }
}
