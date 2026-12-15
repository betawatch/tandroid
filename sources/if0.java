// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class if0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oy4 b;
    public final /* synthetic */ Object c;

    public /* synthetic */ if0(oy4 oy4Var, Object obj, byte b) {
        this.a = b;
        this.b = oy4Var;
        this.c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        oy4 oy4Var = this.b;
        switch (b) {
            case 0:
                if (oy4Var.a == 0) {
                    oy4Var.t(obj);
                    break;
                }
                break;
            default:
                int i = oy4Var.a - 1;
                oy4Var.a = i;
                if (i == 0) {
                    oy4Var.t(obj);
                    break;
                }
                break;
        }
    }
}
