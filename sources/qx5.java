// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class qx5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ux5 b;
    public final /* synthetic */ yld c;
    public final /* synthetic */ long d;

    public /* synthetic */ qx5(ux5 ux5Var, yld yldVar, long j, byte b) {
        this.a = b;
        this.b = ux5Var;
        this.c = yldVar;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yld yldVar = this.c;
        ux5 ux5Var = this.b;
        switch (b) {
            case 0:
                rd7.w1(ux5Var.a).o4(yldVar.users, false);
                mr0.b(ux5Var.a).c(this.d, yldVar.bot_id, yldVar.query_id, false);
                break;
            default:
                rd7.w1(ux5Var.a).o4(yldVar.users, false);
                mr0.b(ux5Var.a).c(this.d, yldVar.bot_id, yldVar.query_id, false);
                break;
        }
    }
}
