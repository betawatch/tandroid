// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class hu7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xu7 b;
    public final /* synthetic */ tu7 c;

    public /* synthetic */ hu7(xu7 xu7Var, tu7 tu7Var, byte b) {
        this.a = b;
        this.b = xu7Var;
        this.c = tu7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tu7 tu7Var = this.c;
        xu7 xu7Var = this.b;
        switch (b) {
            case 0:
                xu7Var.z1(tu7Var);
                break;
            default:
                xu7Var.getClass();
                tu7Var.K = null;
                exd exdVar = new exd();
                exdVar.max_position = tu7Var.J;
                xu7Var.getConnectionsManager().sendRequest(exdVar, new bu7(xu7Var, (byte) 1));
                break;
        }
    }
}
