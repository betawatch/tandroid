// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class c42 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k42 b;
    public final /* synthetic */ il5 c;

    public /* synthetic */ c42(k42 k42Var, il5 il5Var, byte b) {
        this.a = b;
        this.b = k42Var;
        this.c = il5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        il5 il5Var = this.c;
        k42 k42Var = this.b;
        switch (b) {
            case 0:
                try {
                    ((ll2) il5Var).A();
                } catch (Exception unused) {
                }
                pm.h3(new c42(k42Var, il5Var, (byte) 1));
                break;
            default:
                k42Var.j0(il5Var);
                break;
        }
    }
}
