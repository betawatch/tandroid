// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class cf0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yx4 b;
    public final /* synthetic */ Object c;

    public /* synthetic */ cf0(yx4 yx4Var, Object obj, byte b) {
        this.a = b;
        this.b = yx4Var;
        this.c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        yx4 yx4Var = this.b;
        switch (b) {
            case 0:
                if (yx4Var.a == 0) {
                    yx4Var.t(obj);
                    break;
                }
                break;
            default:
                int i = yx4Var.a - 1;
                yx4Var.a = i;
                if (i == 0) {
                    yx4Var.t(obj);
                    break;
                }
                break;
        }
    }
}
