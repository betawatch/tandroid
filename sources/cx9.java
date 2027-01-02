// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class cx9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jx9 b;
    public final /* synthetic */ eub c;

    public /* synthetic */ cx9(jx9 jx9Var, eub eubVar, byte b) {
        this.a = b;
        this.b = jx9Var;
        this.c = eubVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        eub eubVar = this.c;
        jx9 jx9Var = this.b;
        switch (b) {
            case 0:
                jx9Var.getNotificationCenter().k(38, eubVar);
                break;
            case 1:
                jx9Var.getNotificationCenter().k(38, eubVar);
                jx9Var.w(eubVar, null);
                break;
            default:
                jx9Var.getNotificationCenter().k(38, eubVar);
                jx9Var.w(eubVar, null);
                break;
        }
    }
}
