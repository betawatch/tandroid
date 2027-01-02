// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class kb7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dt2 b;
    public final /* synthetic */ int c;

    public /* synthetic */ kb7(dt2 dt2Var, int i, byte b) {
        this.a = b;
        this.b = dt2Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        dt2 dt2Var = this.b;
        switch (b) {
            case 0:
                dt2Var.accept(Integer.valueOf(i));
                break;
            default:
                dt2Var.accept(Integer.valueOf(i));
                break;
        }
    }
}
