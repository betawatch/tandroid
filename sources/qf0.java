// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class qf0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jv4 b;
    public final /* synthetic */ Object c;

    public /* synthetic */ qf0(jv4 jv4Var, Object obj, byte b) {
        this.a = b;
        this.b = jv4Var;
        this.c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        jv4 jv4Var = this.b;
        switch (b) {
            case 0:
                if (jv4Var.a == 0) {
                    jv4Var.t(obj);
                    break;
                }
                break;
            default:
                int i = jv4Var.a - 1;
                jv4Var.a = i;
                if (i == 0) {
                    jv4Var.t(obj);
                    break;
                }
                break;
        }
    }
}
