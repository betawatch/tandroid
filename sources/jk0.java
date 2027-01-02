// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class jk0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sk0 b;

    public /* synthetic */ jk0(sk0 sk0Var, byte b) {
        this.a = b;
        this.b = sk0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sk0 sk0Var = this.b;
        switch (b) {
            case 0:
                cl0 cl0Var = sk0Var.p0;
                b3h b3hVar = cl0Var.c;
                if (b3hVar == null) {
                    b3hVar = new zk0();
                    cl0Var.c = b3hVar;
                }
                b3hVar.b();
                break;
            default:
                sk0Var.p0.u = false;
                break;
        }
    }
}
