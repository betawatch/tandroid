// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nc7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cd7 b;

    public /* synthetic */ nc7(cd7 cd7Var, byte b) {
        this.a = b;
        this.b = cd7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        cd7 cd7Var = this.b;
        switch (b) {
            case 0:
                cd7Var.l();
                break;
            case 1:
                cd7Var.getClass();
                cza.f(false);
                cza czaVar = cd7Var.i0;
                if (czaVar != null) {
                    czaVar.b(cd7Var.F);
                }
                bm.f3(new nc7(cd7Var, b2));
                break;
            case 2:
                cza.f(false);
                cza czaVar2 = cd7Var.i0;
                if (czaVar2 != null) {
                    czaVar2.b(cd7Var.F);
                }
                bm.f3(new nc7(cd7Var, (byte) 3));
                break;
            default:
                cd7Var.k();
                break;
        }
    }
}
