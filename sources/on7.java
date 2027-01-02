// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class on7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eo7 b;
    public final /* synthetic */ ao7 c;

    public /* synthetic */ on7(eo7 eo7Var, ao7 ao7Var, byte b) {
        this.a = b;
        this.b = eo7Var;
        this.c = ao7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ao7 ao7Var = this.c;
        eo7 eo7Var = this.b;
        switch (b) {
            case 0:
                eo7Var.z1(ao7Var);
                break;
            default:
                eo7Var.getClass();
                ao7Var.K = null;
                l6e l6eVar = new l6e();
                l6eVar.max_position = ao7Var.J;
                eo7Var.getConnectionsManager().sendRequest(l6eVar, new hn7(eo7Var, (byte) 1));
                break;
        }
    }
}
