// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mcc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xa7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ String d;

    public /* synthetic */ mcc(xa7 xa7Var, long j, String str, byte b) {
        this.a = b;
        this.b = xa7Var;
        this.c = j;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        long j = this.c;
        xa7 xa7Var = this.b;
        switch (b) {
            case 0:
                ov7 f = ov7.f(xa7Var.K1);
                Long valueOf = Long.valueOf(j);
                Boolean bool = Boolean.TRUE;
                f.k(ov7.C1, xa7Var, valueOf, str, bool, bool);
                break;
            default:
                tcc.h(xa7Var, j, str);
                break;
        }
    }
}
