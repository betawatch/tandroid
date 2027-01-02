// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class nb7 implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rd7 b;

    public /* synthetic */ nb7(rd7 rd7Var, byte b) {
        this.a = b;
        this.b = rd7Var;
    }

    @Override // xjf
    public final void a(Object obj) {
        byte b = this.a;
        rd7 rd7Var = this.b;
        switch (b) {
            case 0:
                gld gldVar = (gld) obj;
                if (rd7Var.f5 != gldVar) {
                    rd7Var.f5 = gldVar;
                    if (gldVar != null) {
                        en.g(rd7Var.currentAccount).f(rd7Var.f5.documents);
                    }
                    rd7Var.getNotificationCenter().k(jq7.A3, new Object[0]);
                }
                rd7Var.e5 = false;
                break;
            case 1:
                pm.h3(new tz6(rd7Var, (mjd) obj, (byte) 15));
                break;
            default:
                pm.h3(new f97(rd7Var, (ufd) obj, (byte) 1));
                break;
        }
    }
}
