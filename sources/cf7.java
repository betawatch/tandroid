// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class cf7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hg7 b;
    public final /* synthetic */ rmb c;

    public /* synthetic */ cf7(hg7 hg7Var, rmb rmbVar, byte b) {
        this.a = b;
        this.b = hg7Var;
        this.c = rmbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rmb rmbVar = this.c;
        hg7 hg7Var = this.b;
        switch (b) {
            case 0:
                jq7 notificationCenter = hg7Var.getNotificationCenter();
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(33, rmbVar, 0, bool, bool);
                break;
            default:
                jq7 notificationCenter2 = hg7Var.getNotificationCenter();
                Boolean bool2 = Boolean.FALSE;
                notificationCenter2.k(33, rmbVar, 0, bool2, bool2);
                break;
        }
    }
}
