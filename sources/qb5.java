// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class qb5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p54 b;
    public final /* synthetic */ int c;

    public /* synthetic */ qb5(p54 p54Var, int i, byte b) {
        this.a = b;
        this.b = p54Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        p54 p54Var = this.b;
        switch (b) {
            case 0:
                e97 e97Var = ((sb5) ((z63) p54Var.f).d).d;
                if (e97Var != null) {
                    e97Var.j(i);
                    break;
                }
                break;
            default:
                e97 e97Var2 = ((sb5) ((z63) p54Var.f).d).d;
                if (e97Var2 != null) {
                    e97Var2.k(i);
                    break;
                }
                break;
        }
    }
}
