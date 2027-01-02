// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class fx9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jx9 b;
    public final /* synthetic */ gub c;

    public /* synthetic */ fx9(jx9 jx9Var, gub gubVar, byte b) {
        this.a = b;
        this.b = jx9Var;
        this.c = gubVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gub gubVar = this.c;
        jx9 jx9Var = this.b;
        switch (b) {
            case 0:
                jx9Var.getMessagesController().k4(gubVar, false);
                jx9Var.getNotificationCenter().k(38, gubVar);
                break;
            default:
                jx9Var.getMessagesController().k4(gubVar, false);
                jx9Var.getMessagesStorage().c2(gubVar);
                jx9Var.getNotificationCenter().k(38, gubVar);
                break;
        }
    }
}
