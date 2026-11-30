// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fy7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ az7 b;
    public final /* synthetic */ zr9 c;

    public /* synthetic */ fy7(az7 az7Var, zr9 zr9Var, byte b) {
        this.a = b;
        this.b = az7Var;
        this.c = zr9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zr9 zr9Var = this.c;
        az7 az7Var = this.b;
        switch (b) {
            case 0:
                az7Var.C0(zr9Var, true);
                break;
            default:
                az7Var.B0(zr9Var);
                break;
        }
    }
}
