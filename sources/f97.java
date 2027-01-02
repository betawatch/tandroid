// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class f97 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rd7 b;
    public final /* synthetic */ ufd c;

    public /* synthetic */ f97(rd7 rd7Var, ufd ufdVar, byte b) {
        this.a = b;
        this.b = rd7Var;
        this.c = ufdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ufd ufdVar = this.c;
        rd7 rd7Var = this.b;
        switch (b) {
            case 0:
                if (ufdVar != null) {
                    rd7Var.w5 = ufdVar;
                    rd7Var.getNotificationCenter().k(jq7.a6, new Object[0]);
                    break;
                }
                break;
            default:
                vb7 vb7Var = rd7Var.v5;
                if (ufdVar != null) {
                    rd7Var.w5 = ufdVar;
                    rd7Var.getNotificationCenter().k(jq7.a6, new Object[0]);
                }
                pm.r(vb7Var);
                pm.i3(vb7Var, 3600010L);
                break;
        }
    }
}
