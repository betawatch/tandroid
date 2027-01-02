// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class hb5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ib5 b;

    public /* synthetic */ hb5(ib5 ib5Var, byte b) {
        this.a = b;
        this.b = ib5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ib5 ib5Var = this.b;
        switch (b) {
            case 0:
                wb wbVar = ib5Var.b;
                if (wbVar != null) {
                    wbVar.setVisibility(0);
                }
                pm.i3(new hb5(ib5Var, (byte) 2), 16L);
                break;
            case 1:
                wb wbVar2 = ib5Var.b;
                if (wbVar2 != null) {
                    wbVar2.setVisibility(4);
                    break;
                }
                break;
            default:
                ib5Var.b();
                break;
        }
    }
}
