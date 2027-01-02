// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ik0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ CharSequence c;
    public final /* synthetic */ sk0 d;

    public /* synthetic */ ik0(sk0 sk0Var, int i, CharSequence charSequence, byte b) {
        this.a = b;
        this.d = sk0Var;
        this.b = i;
        this.c = charSequence;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        CharSequence charSequence = this.c;
        int i = this.b;
        sk0 sk0Var = this.d;
        switch (b) {
            case 0:
                cl0 cl0Var = sk0Var.p0;
                b3h b3hVar = cl0Var.c;
                if (b3hVar == null) {
                    b3hVar = new zk0();
                    cl0Var.c = b3hVar;
                }
                b3hVar.a(i, charSequence);
                break;
            default:
                sk0Var.U(i, charSequence);
                break;
        }
    }
}
