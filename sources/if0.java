// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class if0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ry4 b;
    public final /* synthetic */ Object c;

    public /* synthetic */ if0(ry4 ry4Var, Object obj, byte b) {
        this.a = b;
        this.b = ry4Var;
        this.c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        ry4 ry4Var = this.b;
        switch (b) {
            case 0:
                if (ry4Var.a == 0) {
                    ry4Var.t(obj);
                    break;
                }
                break;
            default:
                int i = ry4Var.a - 1;
                ry4Var.a = i;
                if (i == 0) {
                    ry4Var.t(obj);
                    break;
                }
                break;
        }
    }
}
